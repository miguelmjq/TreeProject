package tree;

import java.util.*;

class BST {

	public Node root = new Node(0);

	public BST(int n) {
		root.setkey(n);
	}

	// inserts a node into the tree. very simple
	// precon: valid int
	// poscon: nothing returned, but there will now be a new node in the spot where
	// its supposed to go
	public void insert(int key) {
		int curr = root.getkey();
		Node now = root;
		if (now.left() == null && key < curr) {
			now.setleft(new Node(key));
		}

		else if (now.right() == null && key > curr) {
			now.setright(new Node(key));
		}

		else {
			for (int i = 1; i == 1;) {
				if (key == curr) {

					return;
				}
				if (key < curr) {
					if (now.left() == null) {
						now.setleft(new Node(key));

						return;
					} else {
						now = now.left();
						curr = now.getkey();
					}

				} else if (key > curr) {
					if (now.right() == null) {
						now.setright(new Node(key));

						return;
					} else {
						now = now.right();
						curr = now.getkey();
					}
				}
			}
		}
	}

	// only provides a true or false on whether the key exists in the tree
	// precon: valid int
	// poscon: false if key doesnt exist in the tree, true if it does
	public boolean search(int key) {
		int curr = root.getkey();
		Node now = root;
		for (int i = 1; i == 1;) {
			if (key == curr) {
				return true;
			} else if (key < curr) {
				if (now.left() == null) {
					return false;
				}
				now = now.left();
				curr = now.getkey();
			} else if (key > curr) {
				if (now.right() == null) {
					return false;
				}
				now = now.right();
				curr = now.getkey();
			}
		}
		return false;
	}

	// basically the same as search but returns the parent node of the one found
	// precon: a valid int
	// poscon: the parent node of the node with the key that was provided, does not
	// return whether it is to the left or right of the parent
	private Node rSearch(int key) {
		int curr = root.getkey();
		Node before = root;
		Node now = before;
		if (key == curr) {
			return before;
		} else if (key < curr) {
			if (before.left() == null) {
				return null;
			}
			now = before.left();
			curr = now.getkey();
		} else if (key > curr) {
			if (before.right() == null) {
				return null;
			}
			now = before.right();
			curr = now.getkey();
		}
		for (int i = 1; i == 1;) {
			if (key == curr) {
				return before;
			} else if (key < curr) {
				if (now.left() == null) {
					return null;
				}
				before = now;
				now = now.left();
				curr = now.getkey();
			} else if (key > curr) {
				if (now.right() == null) {
					return null;
				}
				before = now;
				now = now.right();
				curr = now.getkey();
			}
		}
		return null;
	}

	// is leaf?
	private boolean isleaf(Node n) {
		if (n.left() == null && n.right() == null) {
			return true;
		} else {
			return false;
		}
	}

	// removes a node and attaches its children to the parent of the removed node
	// precon: valid int
	// poscon: node is removed and (if there are) children are attached to the
	// parent
	public void remove(int key) {

		if (!search(key)) {
			System.out.println("not found, couldnt remove " + key);
			return;
		}
		if (key == root.getkey()) {
			return;
		}

		Node parent = rSearch(key);

		Boolean ischildleft = false;
		if (key < parent.getkey()) {
			ischildleft = true;
		}
		Node child = (ischildleft) ? parent.left() : parent.right();
		// remove leaf
		if (isleaf(child)) {
			if (ischildleft) {
				parent.setleft(null);
			} else {
				parent.setright(null);
			}
			System.out.println("removed leaf " + key);
			return;
		}

		// remove with 2 children
		else if (child.left() != null && child.right() != null) {
			Node childchildleft = child.left();
			Node childchildright = child.right();

			// case 1: childrenchildren are leaves

			if (isleaf(childchildleft) && isleaf(childchildright)) {
				System.out.println("case 1 ran with: " + key);
				// case 1.1: child is left
				if (ischildleft) {
					int temp = childchildright.getkey();
					remove(childchildright.getkey());
					parent.left().setkey(temp);

					return;
				}
				// case 1.2: child is right
				else {
					int temp = childchildright.getkey();
					remove(childchildright.getkey());
					parent.right().setkey(temp);
					return;
				}
			}
			// case 2: aint leaves
			else {
				System.out.println("case 2 ran with: " + key);
				Node tmp = childchildright.left();
				if (tmp == null) {
					tmp = childchildright;
				}
				while (tmp.left() != null) {
					tmp = tmp.left();
				}
				int temp = tmp.getkey();
				remove(tmp.getkey());
				child.setkey(temp);
				return;
			}
		}

		// remove with 1 child, left
		else if ((child.left() != null && child.right() == null)) {
			System.out.println("1 child left: " + key);
			Node childchild = child.left();
			parent.setleft(null);
			parent.setleft(childchild);
		}

		// remove with 1 child, right
		else if ((child.right() != null && child.left() == null)) {
			System.out.println("1 child right: " + key);
			Node childchild = child.right();
			parent.setright(null);
			parent.setright(childchild);
		}
	}

	// prints each level of the tree
	// precon: nothing
	// poscon: a string with each level of the tree
	public String toString() {
		ArrayList<ArrayList<Integer>> out = new ArrayList<ArrayList<Integer>>();

		toString(root, 0, out);

		String result = "";

		for (int i = 0; i < out.size(); i++) {
			for (int j = 0; j < out.get(i).size(); j++) {
				result += out.get(i).get(j);

				if (j < out.get(i).size() - 1) {
					result += ", ";
				}
			}

			if (i < out.size() - 1) {
				result += "\n";
			}
		}

		return result;
	}

	public void toString(Node n, int lvl, ArrayList<ArrayList<Integer>> out) {
		if (n == null) {
			return;
		}

		if (out.size() == lvl) {
			out.add(new ArrayList<Integer>());
		}

		out.get(lvl).add(n.getkey());

		toString(n.left(), lvl + 1, out);
		toString(n.right(), lvl + 1, out);
	}

	private void rotateLeft(Node prev, Node subRoot) {

		if (subRoot == null || subRoot.right() == null) {
			return;
		}

		Node newsub = subRoot.right();

		subRoot.setright(newsub.left());

		newsub.setleft(subRoot);

		if (prev == null) {
			root = newsub;
		} else if (prev.left() == subRoot) {
			prev.setleft(newsub);
		} else if (prev.right() == subRoot) {
			prev.setright(newsub);
		}
	}

	private void rotateRight(Node prev, Node subRoot) {

		if (subRoot == null || subRoot.left() == null) {
			return;
		}

		Node newsub = subRoot.left();

		subRoot.setleft(newsub.right());

		newsub.setright(subRoot);

		if (prev == null) {
			root = newsub;
		} else if (prev.left() == subRoot) {
			prev.setleft(newsub);
		} else if (prev.right() == subRoot) {
			prev.setright(newsub);
		}

	}
	// returns the height of the node

	/*
	 * Please note*** We defined height as
	 * "the number of vertices below the input node in the longest path to a leaf"
	 * which is the more mathematical definition. However for figuring out the
	 * balance of our tree it will be a lot easier to define height as
	 * "the number of nodes (including the input node) in the longest path from the node to a leaf"
	 * . I recommend coding this using the latter definition.
	 */
	private int height(Node n) {
		if (n == null) {
			return 0;
		}
		if (isleaf(n)) {
			return 1;
		}
		return 1+ Math.max(height(n.left()), height(n.right()));
		
	}

	// returns the balance at the specified node

	private int balance(Node n) {
		int right = balance2(n.right());
		int left = balance2(n.left());
		return right - left;
	}

	private int balance2(Node n) {
		if (n == null) {
			return 0;
		}
		if (n.right() == null && n.left() == null) {
			return 1;
		} else if (n.right() == null) {
			return balance2(n.left()) + 1;
		} else if (n.left() == null) {
			return balance2(n.right()) + 1;
		} else {
			return balance2(n.right()) + balance2(n.left()) + 1;
		}
	}

	private void avl(Node n) {
		if (n == null){
			return;
		}
		//case 1: left
		if (balance(n)>1) {
			Node nparent = rSearch(n.getkey());
			//case rotate left only
			if (balance(n.right())>0) {
				rotateLeft(nparent,n);
			}
			//case rotate right left
			else {
				rotateRight(n,n.right());
				rotateLeft(nparent,n);
			}
		}
		//case 2: right
		if (balance(n)<-1) {
			Node nparent = rSearch(n.getkey());
			//case rotate left only
			if (balance(n.left())<0) {
				rotateRight(nparent,n);
			}
			//case rotate right left
			else {
				rotateLeft(n,n.left());
				rotateRight(nparent,n);
			}
		}
	}
	
	
	public boolean isBSTOrNot() {

		return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
	}

	private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
		// check for root is not null or not
		if (root == null) {
			return true;
		}
		// check for current node value with left node value and right node value and
		// recursively check for left sub tree and right sub tree
		if (root.getkey() >= minValue && root.getkey() <= maxValue && isBSTOrNot(root.left(), minValue, root.getkey())
				&& isBSTOrNot(root.right(), root.getkey(), maxValue)) {
			return true;
		}
		return false;
	}

	// please use the following pieces of code to display your tree in a more easy
	// to follow style (Note* you'll need to place the Trunk class in it's own file)
	public static void showTrunks(Trunk p) {
		if (p == null) {
			return;
		}

		showTrunks(p.prev);
		System.out.print(p.str);
	}

	public void printTree() {
		printTree(root, null, false);
	}

	private void printTree(Node root, Trunk prev, boolean isLeft) {
		if (root == null) {
			return;
		}

		String prev_str = "    ";
		Trunk trunk = new Trunk(prev, prev_str);

		printTree(root.right(), trunk, true);

		if (prev == null) {
			trunk.str = "———";
		} else if (isLeft) {
			trunk.str = ".———";
			prev_str = "   |";
		} else {
			trunk.str = "`———";
			prev.str = prev_str;
		}

		showTrunks(trunk);
		System.out.println(" " + root.getkey());

		if (prev != null) {
			prev.str = prev_str;
		}
		trunk.str = "   |";

		printTree(root.left(), trunk, false);
	}

}
