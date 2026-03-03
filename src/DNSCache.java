import java.util.LinkedHashMap;
import java.util.Map;

public class DNSCache {

    private final int MAX_CACHE_SIZE = 5;

    private LinkedHashMap<String, DNSEntry> cache;

    private int hits = 0;
    private int misses = 0;

    public DNSCache() {

        cache = new LinkedHashMap<>(16, 0.75f, true) {

            protected boolean removeEldestEntry(Map.Entry<String, DNSEntry> eldest) {
                return size() > MAX_CACHE_SIZE;
            }
        };
    }

    // Resolve domain
    public String resolve(String domain) {

        if (cache.containsKey(domain)) {

            DNSEntry entry = cache.get(domain);

            if (!entry.isExpired()) {
                hits++;
                System.out.println("Cache HIT for " + domain);
                return entry.getIpAddress();
            } else {
                cache.remove(domain);
                System.out.println("Cache EXPIRED for " + domain);
            }
        }

        misses++;
        System.out.println("Cache MISS for " + domain);

        // Simulate upstream DNS query
        String newIp = queryUpstreamDNS(domain);

        cache.put(domain, new DNSEntry(newIp, 5)); // TTL = 5 seconds

        return newIp;
    }

    // Fake upstream DNS call
    private String queryUpstreamDNS(String domain) {

        return "192.168." + (int)(Math.random() * 255) + "." + (int)(Math.random() * 255);
    }

    // Print stats
    public void getStats() {

        int total = hits + misses;
        double hitRate = total == 0 ? 0 : (hits * 100.0 / total);

        System.out.println("\n--- Cache Statistics ---");
        System.out.println("Hits: " + hits);
        System.out.println("Misses: " + misses);
        System.out.println("Hit Rate: " + String.format("%.2f", hitRate) + "%");
        System.out.println("Current Cache Size: " + cache.size());
    }
}