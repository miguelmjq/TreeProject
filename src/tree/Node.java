package tree;
public class Node{
    private int key;
    private Node left, right;

    public Node(int item)
    {
        key = item;
        left = right = null;
    }
    
    public int getkey() {
    	return key;
    }
    
    public void setkey(int n) {
    	key = n;
    }
    
    public Node left() {
    	return left;
    }
    
    public void setleft(Node n) {
    	left = n;
    }
    
    public Node right() {
    	return right;
    }
    
    public void setright(Node n) {
    	right = n;
    }
}