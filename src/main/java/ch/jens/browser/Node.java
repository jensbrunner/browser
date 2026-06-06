package ch.jens.browser;

public class Node {
    private final String url;
    private Node previous;
    private Node next;

    public Node(String url) {
        this.url = url;
    }

    public String url() {
        return this.url;
    }

    public Node previous() {
        return previous;
    }

    public void setPrevious(Node previous) {
        this.previous = previous;
    }

    public Node next() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
