package ch.jens.browser;

public class BrowserHistory {

    private Node current;

    public BrowserHistory(String homepage) {
        validateUrl(homepage);

        current = new Node(homepage);
    }

    public void visit(String url) {
        validateUrl(url);

        Node newNode = new Node(url);
        current.setNext(newNode);
        newNode.setPrevious(current);
        current = newNode;
    }

    public String back(int steps) {
        validateSteps(steps);

        while (steps > 0 && current.previous() != null) {
            current = current.previous();
            steps--;
        }

        return current();
    }

    public String forward(int steps) {
        validateSteps(steps);

        while (steps > 0 && current.next() != null) {
            current = current.next();
            steps--;
        }

        return current();
    }

    public String current() {
        return current.url();
    }

    private void validateUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL may not be null or blank.");
        }
    }

    private void validateSteps(int steps) {
        if (steps < 0) {
            throw new IllegalArgumentException("Steps may not be negative.");
        }
    }
}
