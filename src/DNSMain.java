public class DNSMain {

    public static void main(String[] args) throws InterruptedException {

        DNSCache dnsCache = new DNSCache();

        System.out.println("Resolving google.com:");
        System.out.println("IP: " + dnsCache.resolve("google.com"));

        Thread.sleep(1000);

        System.out.println("\nResolving google.com again:");
        System.out.println("IP: " + dnsCache.resolve("google.com"));

        Thread.sleep(6000);

        System.out.println("\nResolving google.com after TTL expiry:");
        System.out.println("IP: " + dnsCache.resolve("google.com"));

        dnsCache.getStats();
    }
}