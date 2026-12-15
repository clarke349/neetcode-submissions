class LRUCache {

    private static class Node {
        int key;
        int val;
        Node next;
        Node prev;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    int capacity;
    private final Map<Integer, Node> nodes = new HashMap<>();
    Node head; // points to most recently used
    Node tail; // points to least recently used

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = nodes.get(key);
        if (node == null) return -1;
        remove(node);
        insertFront(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        Node node = nodes.get(key);
        if (node != null) {
            remove(node);
            insertFront(node);
            node.val = value;
            return;
        } 
        
        Node newNode = new Node(key, value);
        if (nodes.size() == capacity) {
            Node lruNode = tail.prev;
            remove(lruNode);
            nodes.remove(lruNode.key);
        }
        nodes.put(key, newNode);
        insertFront(newNode);
    }

    private void insertFront(Node node) {
        head.next.prev = node;
        node.next = head.next;
        node.prev = head;
        head.next = node;
    }

    private void remove(Node node) {
        node.next.prev = node.prev;
        node.prev.next = node.next;
        node.next = null;
        node.prev = null;
    }
}
