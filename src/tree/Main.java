package tree;

import java.util.Scanner;

public class Main {
	
	
	public static void main(String[] args) {
		
		BST tree = new BST((int)(Math.random()*30)+1);
		//BST tree = new BST(0);
		for (int i = 0; i < 300;i++) {
			tree.insert((int)(Math.random()*50));
		}
		tree.insert(10);
		tree.insert(8);
		tree.insert(42);
		tree.insert(22);
		tree.insert(1);
		tree.insert(7);
		System.out.println(tree.isBSTOrNot());
		System.out.println(tree.search(33));
		tree.printTree();
		tree.remove(21);
		tree.remove(47);
		tree.printTree();
		System.out.println(tree.balance(tree.root));
		//System.out.println(tree.toString());
		}
}
