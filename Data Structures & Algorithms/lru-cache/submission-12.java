class LRUCache {

    private final int capacity;
    private final Map<Integer, Node> nodes;

    // real nodes sit between dummy nodes
    private Node head; // points to most recently used node
    private Node tail; // points to least recently used node

    private static class Node {
        private int key;
        private int value;
        private Node prev;
        private Node next;

        Node (int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.nodes = new HashMap<>();
        head = new Node(0, 0);
        tail = new Node(0, 0);

        // start with an empty list
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = nodes.get(key);
        if (node == null) return -1;
        remove(node);
        insertFront(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        Node node = nodes.get(key);
        if (node != null) {
            remove(node);
            insertFront(node);
            node.value = value;
            return;
        }
        
        if (nodes.size() == capacity) {
            Node lru = tail.prev;
            remove(lru);
            nodes.remove(lru.key);
        }

        node = new Node(key, value);
        nodes.put(key, node);
        insertFront(node);
    }

    // unlink a node from wherever it is in the list
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert a node right after head (the most recent position).
    // Order matters: set node's postion first, then the neighbors'
    private void insertFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
