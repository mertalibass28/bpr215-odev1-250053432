public class DownloadManager {
    private final CircularArrayQueue<Download> downloadQueue;
    private int pendingMb;

    public DownloadManager() {
        this.downloadQueue = new CircularArrayQueue<>();
        this.pendingMb = 0;
    }

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("İndirme nesnesi null olamaz.");
        }
        downloadQueue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (downloadQueue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        Download finished = downloadQueue.dequeue();
        pendingMb -= finished.getSizeMb();
        System.out.println(finished.getFileName() + " indirildi (" + finished.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("Kuyruk: " + downloadQueue
                + " | size=" + downloadQueue.size()
                + ", capacity=" + downloadQueue.capacity()
                + ", bekleyen=" + pendingMb + " MB");
    }
}
