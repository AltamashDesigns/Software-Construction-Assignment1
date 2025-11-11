public class Amazon implements CloudStorageProvider, CloudHostingProvider, CDNProvider {

    @Override
    public void storeFile(String name) {
        System.out.println("Amazon: Storing file " + name);
    }

    @Override
    public String getFile(String name) {
        return "Amazon: Retrieving file " + name;
    }

    @Override
    public void createServer(String region) {
        System.out.println("Amazon: Creating server in region " + region);
    }

    @Override
    public void listServers(String region) {
        System.out.println("Amazon: Listing servers in region " + region);
    }

    @Override
    public String getCDNAddress() {
        return "Amazon CDN Address: cdn.amazon.com";
    }
}
