package tree;

public class Main {
	
	
	public static void main(String[] args) {
		
		BST tree = new BST((int)(Math.random()*100)+1);
		//BST tree = new BST(0);
		for (int i = 0; i < 201;i++) {
			tree.insert((int)(Math.random()*200));
		}
		tree.insert(101);
		tree.insert(60);
		System.out.println(tree.isBSTOrNot());
		System.out.println(tree.search(33));
		tree.remove(60);
		tree.remove(101);
		tree.printTree();
		tree.rotate(43,"left");
		tree.printTree();
		//System.out.println(tree.toString());
		}
}