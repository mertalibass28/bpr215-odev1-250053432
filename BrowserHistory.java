public class BrowserHistory {
    private final LinkedStack<String> backStack;
    private final LinkedStack<String> forwardStack;
    private String currentPage;

    public BrowserHistory(String homeUrl) {
        validateUrl(homeUrl);
        this.backStack = new LinkedStack<>();
        this.forwardStack = new LinkedStack<>();
        this.currentPage = homeUrl;
    }

    public void visit(String url) {
        validateUrl(url);
        backStack.push(currentPage);
        forwardStack.clear();
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public void printState() {
        System.out.println("Aktif: " + currentPage
                + " | Geri: " + backStack
                + " | İleri: " + forwardStack);
    }

    private void validateUrl(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException("Geçersiz URL (https:// ile başlamalı): " + url);
        }
    }
}
