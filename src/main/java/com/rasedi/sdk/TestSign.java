package com.rasedi.sdk;

/**
 * Example class to test the signature generation logic.
 */
public class TestSign {
    /**
     * Main method to execute the TestSign example.
     * @param args command line arguments
     * @throws Exception if signature generation fails
     */
    public static void main(String[] args) throws Exception {
        String privateKey = "-----BEGIN PRIVATE KEY-----\n" +
            "MC4CAQAwBQYDK2VwBCIEIHDIh1JGYTYGVyYn05GgKycVchI/lCU3GjelOVw4f6GX\n" +
            "-----END PRIVATE KEY-----";
        String secretKey = "test_ipstL5F_aIv8UTU6WUO-T1oQIF--iVPbL95ejIgplGE1eA";
        
        Auth auth = new Auth(privateKey, secretKey);
        String relativeUrl = "/v1/payment/rest/test/create";
        String method = "POST";
        String sig = auth.makeSignature(method, relativeUrl);
        System.out.println("Java Signature: " + sig);
    }
}
