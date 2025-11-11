public class Dropbox implements CloudStorageProvider {

    @Override
    public void storeFile(String name) {
        System.out.println("Dropbox: Storing file " + name);
    }

    @Override
    public String getFile(String name) {
        return "Dropbox: Retrieving file " + name;
    }
}
