import java.util.LinkedList;
import java.util.Queue;

class LL{
    static class Node{
        int val;
        Node next;
        Node prev;
        public Node(int val) {
            this.val = val;
            next = null;
            prev = null;
        } 
    }
    public static void preorder(Node node) {
        if(node == null) {
            return;
        }
        System.out.println(node.val);
        preorder(node.prev);
        preorder(node.next);



    }
    public static void inorder(Node node) {
        if(node == null) {
            return;
        }
        inorder(node.prev);
        System.out.println(node.val);
        inorder(node.next);



    }
    public static void postorder(Node node) {
        if(node == null) {
            return;
        }
        postorder(node.prev);
        postorder(node.next);
        System.out.println(node.val);

    }
    public static int Sum(Node node) {
        if(node == null) {
            return 0;
        }
        int ltTree = Sum(node.prev);
        int rtTree = Sum(node.next);


        return ltTree + rtTree + node.val;
    }

    public static int Height(Node node) {
        if(node == null) {
                return 0;

        }
        int left = Height(node.prev);
        int right = Height(node.next);

        return Math.max(left,right)+1;


    }

    public static boolean isElementPresent(Node node,int val) {
        if(node == null) {
            return false;
        }
        if(node.val == val) {
            return true;
        }
        if(node.val < val) {
            return isElementPresent(node.prev,val);
        }else{
            return isElementPresent(node.next,val);
        }
        


    }
    public static void levelOrderTraversal(Node node) {
        Queue<Node> q = new LinkedList<>();
        q.add(node);

        while(!q.isEmpty()) {
            Node temp = q.poll();

            System.out.print(temp.val +" ");

            if(temp.prev != null) {
                q.add(temp.prev);
            }

            if(temp.next !=null) {
                q.add(temp.next);
            }
        }
    }

    public static void main(String[] args) {
        Node root = new Node(5);
        Node left = new Node(3);
        Node right = new Node(7);
        Node left1 = new Node(2);
        Node left2 = new Node(4);
        Node right1 = new Node(6);
        Node right2 = new Node(8);

        root.prev = left;
        root.next = right;

        left.prev = left1;
        left.next = left2;

        right.prev = right1;
        right.next = right2;

        // inorder(root);
        // preorder(root);
        // postorder(root);
        levelOrderTraversal(root);

    }
}