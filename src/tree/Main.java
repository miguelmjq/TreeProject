package tree;

import java.util.Scanner;

public class Main {
	
	
	public static void main(String[] args) {
		
		BST tree = new BST((int)(Math.random()*30)+1);
		//BST tree = new BST(30);
		tree.insert(290);
		tree.insert(200);
		tree.insert(150);
		tree.insert(110);
		tree.insert(170);
		tree.insert(180);
		tree.insert(70);
		tree.insert(130);
		tree.insert(160);
		tree.insert(165);
		tree.insert(155);
		tree.insert(185);
		tree.insert(175);
	//	for (int i = 0; i < 300;i++) {
	//		tree.insert((int)(Math.random()*50));
	//	}
		System.out.println(tree.isBSTOrNot());
		System.out.println(tree.search(33));
		tree.printTree();
		tree.remove(150);
		tree.printTree();
		System.out.println(tree.isBSTOrNot());
		//System.out.println(tree.toString());
		}
}
