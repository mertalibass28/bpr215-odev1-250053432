public class Download {
    private final String fileName;
    private final int sizeMb;

    public Download(String fileName, int sizeMb) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Dosya adı boş olamaz.");
        }
        if (sizeMb <= 0) {
            throw new IllegalArgumentException("Dosya boyutu sıfırdan büyük olmalıdır: " + sizeMb);
        }
        this.fileName = fileName;
        this.sizeMb = sizeMb;
    }

    public String getFileName() {
        return fileName;
    }

    public int getSizeMb() {
        return sizeMb;
    }

    @Override
    public String toString() {
        return fileName + " (" + sizeMb + " MB)";
    }
}
