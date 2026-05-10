package com.rasedi.sdk;

public class TestSign {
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
