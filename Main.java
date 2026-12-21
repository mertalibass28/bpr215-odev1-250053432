public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Mert Alibaş | 250053432");
        System.out.println();

        // 1. Tarayici Gecmisi Senaryosu
        System.out.println("=== TARAYICI GEÇMİŞİ ===");
        BrowserHistory browserHistory = new BrowserHistory("https://ana.sayfa");
        browserHistory.printState();

        browserHistory.visit("https://alanya.edu.tr");
        browserHistory.printState();
        browserHistory.visit("https://dersler.edu.tr");
        browserHistory.printState();
        browserHistory.visit("https://odevler.edu.tr");
        browserHistory.printState();
        browserHistory.visit("https://github.com");
        browserHistory.printState();

        System.out.println("-> back() = " + browserHistory.back());
        browserHistory.printState();
        System.out.println("-> back() = " + browserHistory.back());
        browserHistory.printState();
        System.out.println("-> forward() = " + browserHistory.forward());
        browserHistory.printState();

        System.out.println("-> Yeni ziyaret (ileri yığını temizlenir):");
        browserHistory.visit("https://docs.oracle.com");
        browserHistory.printState();

        while (browserHistory.back()) {
            browserHistory.printState();
        }
        System.out.println("-> Geri gidilemiyor, back() = " + browserHistory.back());
        browserHistory.printState();

        try {
            browserHistory.visit("http://guvensiz.site");
        } catch (IllegalArgumentException exception) {
            System.out.println("Hata yakalandı: " + exception.getMessage());
        }
        browserHistory.printState();

        // 2. Indirme Yoneticisi Senaryosu (ilk harfler A..I farkli)
        System.out.println();
        System.out.println("=== İNDİRME YÖNETİCİSİ ===");
        DownloadManager manager = new DownloadManager();
        manager.printState();

        Download[] firstBatch = {
                new Download("Arsiv.zip", 45),
                new Download("Belge.pdf", 12),
                new Download("Cizim.png", 8),
                new Download("Ders.mp4", 120),
                new Download("Egitim.iso", 640),
                new Download("Fatura.xlsx", 4)
        };
        for (Download item : firstBatch) {
            manager.add(item);
            manager.printState();
        }

        for (int step = 0; step < 3; step++) {
            manager.processNext();
            manager.printState();
        }

        Download[] secondBatch = {
                new Download("Grafik.svg", 6),
                new Download("Harita.kml", 15),
                new Download("Imza.docx", 2)
        };
        for (Download item : secondBatch) {
            manager.add(item);
            manager.printState();
        }

        while (manager.getPendingMb() > 0) {
            manager.processNext();
            manager.printState();
        }
        manager.processNext();
        manager.printState();
    }
}
