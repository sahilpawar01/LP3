import java.util.*;

class Node {
    char ch;
    int freq;
    Node left, right;

    Node(char c, int f) {
        ch = c;
        freq = f;
        left = right = null;
    }
}

public class SimpleHuffman {

    static void printCode(Node root, String code) {
        if (root == null)
            return;
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + code);
            return;
        }

        printCode(root.left, code + "0");
        printCode(root.right, code + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.print("Enter text: ");
    String text = sc.nextLine();
    sc.close();

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Node> q = new PriorityQueue<>(new Comparator<Node>() {
            public int compare(Node a, Node b) {
                return a.freq - b.freq;
            }
        });

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            q.add(new Node(entry.getKey(), entry.getValue()));
        }

        while (q.size() > 1) {
            Node left = q.poll();   // smallest frequency
            Node right = q.poll();  // next smallest

            Node parent = new Node('-', left.freq + right.freq);
            parent.left = left;
            parent.right = right;

            q.add(parent); // add combined node back to queue
        }

        System.out.println("\nHuffman Codes:");
        printCode(q.peek(), "");
    }
}
