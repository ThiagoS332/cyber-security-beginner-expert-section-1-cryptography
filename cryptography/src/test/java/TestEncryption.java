
import org.junit.jupiter.api.Test;

import com.udemy.decrypt.Decrypter;
import com.udemy.encrypt.Encrypter;
import com.udemy.keygenerator.KeyGenerator;

public class TestEncryption {

    @Test
    public void testEncryptionWithPreDefinedKeys() {
        String secretMessage = "This is a confidential sentence that needs to be encrypted";

        String base64PublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCnOsXIeUcqghCOB3EP/RFIU+bFO00KWBIj5O3WgYJOOFy/p4fBf3/PqgdSo6+N8btVTyBSlrvkJK6O7VWAPP1zxCyCUJBaKEb59B/I/2Gqjr/ZBKHDHtEWcMGMbSYhE1sn+viXmVhGnBjpP1lzwMb7TdsUGh+xhTzEXCtLzLRXaQIDAQAB";
        String base64PrivateKey = "MIICeAIBADANBgkqhkiG9w0BAQEFAASCAmIwggJeAgEAAoGBAKc6xch5RyqCEI4HcQ/9EUhT5sU7TQpYEiPk7daBgk44XL+nh8F/f8+qB1Kjr43xu1VPIFKWu+Qkro7tVYA8/XPELIJQkFooRvn0H8j/YaqOv9kEocMe0RZwwYxtJiETWyf6+JeZWEacGOk/WXPAxvtN2xQaH7GFPMRcK0vMtFdpAgMBAAECgYEAnVy63OjyxNdbiKsMA4WaC7uX/qTM3B0ABPLZs+5ulfiHnnmhT74QoXNYLLWG70U3iRFKUy0wZYD3GdvPhzrdK9tSk4TbMBk544xd0NVowzb8IFJOI5snTBjeM0iG0LSBF8RTQqOGiM+kugN1Hs5hxJcldXNWXykrmT+4WqaDQQECQQDRNQWfM9kvImDVG1PFfCw3j5leSHMkk26x0duUUT/ORtXNUD+i0zZ8D21NVlWGjBfktjkTFQJXbAYQl9WAb2QRAkEAzKIpTI1szimI5cJok6U/gpqLlra88HDAHL4CbiOOKKc+r+QKhksYYpkfdR3d6XacVvH6FTskeaDhDSDMUoE12QJAP0T1ykv35tVSy6BUGWmQRc1b6LOofutHkueQrK5VyaCKkGkwlaGi3KoduEHf460CnNyvLiIwbxfwTZxdqVYGwQJBALh9oxpfjy84BzKOWdZzb5UCXMNesW1dWfcP4AUIjUxdrIjL4ik9XxjV0KS4bq/jvgQtWTj2/2WhBAXgAhaIY9ECQQDCr++IHnZSgZX3PRsQGoEv9Cl4Xk1xJNnS4EMQ2W5c2v79eZNszXMOoYUPUqfA6Syl05AWfL5G0sBDdTi4WFPE";

        KeyGenerator keyGenerator = new KeyGenerator(
            base64PublicKey,
            base64PrivateKey, 
            1024);

        Encrypter encrypter = new Encrypter(keyGenerator.getPublicKey());
        byte[] encryptedMessage = encrypter.encryptMessage(secretMessage);

        Decrypter decrypter = new Decrypter(keyGenerator.getPrivateKey());
        String decryptedMessage = decrypter.decryptMessage(encryptedMessage);

        assert secretMessage.equals(decryptedMessage);
    }
}
