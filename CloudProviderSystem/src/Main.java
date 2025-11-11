public class Main {
    public static void main(String[] args) {
        Amazon amazon = new Amazon();
        Dropbox dropbox = new Dropbox();

        amazon.storeFile("report.pdf");
        System.out.println(amazon.getFile("report.pdf"));
        amazon.createServer("us-east");
        amazon.listServers("us-east");
        System.out.println(amazon.getCDNAddress());

        dropbox.storeFile("image.png");
        System.out.println(dropbox.getFile("image.png"));
    }
}
