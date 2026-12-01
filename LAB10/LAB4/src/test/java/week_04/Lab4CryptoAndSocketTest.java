package week_04;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.net.ServerSocket;
import java.net.Socket;
import java.security.KeyPair;
import java.security.PublicKey;
import java.sql.Connection;
import java.util.concurrent.CompletableFuture;
import javax.swing.table.DefaultTableModel;

public class Lab4CryptoAndSocketTest {

    @BeforeAll
    public static void setupDatabase() {
        DbConfig.set("127.0.0.1", 1433, "LAB4_DHSocket", "lab4_user", "LabUser@2026".toCharArray());
    }

    @Test
    public void testDiffieHellmanAliceBobAndDESCS() throws Exception {
        // Alice generates DH key pair
        KeyPair aliceKp = CryptoUtil.generateDhKeyPair();
        LocalExchange.savePublicKey("A.pub", aliceKp.getPublic());

        // Bob loads A.pub and generates DH key pair with same p, g
        PublicKey aPub = LocalExchange.loadPublicKey("A.pub");
        KeyPair bobKp = CryptoUtil.generateDhKeyPair(aPub);
        LocalExchange.savePublicKey("B.pub", bobKp.getPublic());

        // Alice loads B.pub
        PublicKey bPub = LocalExchange.loadPublicKey("B.pub");

        byte[] secretAlice = CryptoUtil.sharedSecret(aliceKp.getPrivate(), bPub);
        byte[] secretBob = CryptoUtil.sharedSecret(bobKp.getPrivate(), aPub);

        assertArrayEquals(secretAlice, secretBob);
        assertEquals(CryptoUtil.fingerprint(secretAlice), CryptoUtil.fingerprint(secretBob));

        String desAlice = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secretAlice));
        String desBob = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secretBob));
        assertEquals(desAlice, desBob);
        assertEquals(16, desAlice.length());

        LocalExchange.saveText("A.txt", desAlice);
        LocalExchange.saveText("B.txt", desBob);

        // DESCS encrypt with Alice's key, decrypt with Bob's key
        String plain = "Thông điệp bí mật của Alice gửi Bob - Lab 4";
        String cipher = CryptoUtil.encryptDes(plain, LocalExchange.loadText("A.txt"));
        String decrypted = CryptoUtil.decryptDes(cipher, LocalExchange.loadText("B.txt"));
        assertEquals(plain, decrypted);
    }

    @Test
    public void testAesGcmAndTamperDetection() throws Exception {
        byte[] key = CryptoUtil.deriveAesKey("shared-secret-sample".getBytes());
        String plain = "Xin chao Lab 4 - TCP Socket AES-GCM!";
        String cipher = CryptoUtil.encryptAesGcm(plain, key);
        assertEquals(plain, CryptoUtil.decryptAesGcm(cipher, key));

        // Wrong key should fail
        byte[] wrongKey = CryptoUtil.deriveAesKey("other-secret".getBytes());
        assertThrows(Exception.class, () -> CryptoUtil.decryptAesGcm(cipher, wrongKey));
    }

    @Test
    public void testTcpSocketProtocolHandshakeAndMessaging() throws Exception {
        try (ServerSocket ss = new ServerSocket(0)) {
            int port = ss.getLocalPort();

            CompletableFuture<String> serverFuture = CompletableFuture.supplyAsync(() -> {
                try (Socket s = ss.accept();
                     SocketProtocol.Channel ch = SocketProtocol.server(s)) {
                    String msg1 = ch.receive();
                    String msg2 = ch.receive();
                    return ch.keyFingerprint() + "|" + msg1 + "|" + msg2;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

            try (Socket clientSock = new Socket("127.0.0.1", port);
                 SocketProtocol.Channel clientCh = SocketProtocol.client(clientSock)) {
                String fpClient = clientCh.keyFingerprint();
                clientCh.send("Hello Server");
                clientCh.send("Xin chào Lab 4");

                String serverRes = serverFuture.get();
                assertEquals(fpClient + "|Hello Server|Xin chào Lab 4", serverRes);
            }
        }
    }

    @Test
    public void testDatabaseEventHistory() throws Exception {
        try (Connection conn = DbConfig.open()) {
            assertNotNull(conn);
            String res = HistoryDao.tryInsert("TestRunner", "JUNIT_VERIFY", "SUCCESS");
            assertTrue(res.contains("Đã lưu"));

            DefaultTableModel model = HistoryDao.loadLatest(10);
            assertTrue(model.getRowCount() > 0);
        }
    }
}
