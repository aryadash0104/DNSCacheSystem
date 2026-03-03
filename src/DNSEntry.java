public class DNSEntry {

    private String ipAddress;
    private long expiryTime;

    public DNSEntry(String ipAddress, long ttlSeconds) {
        this.ipAddress = ipAddress;
        this.expiryTime = System.currentTimeMillis() + (ttlSeconds * 1000);
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }
}