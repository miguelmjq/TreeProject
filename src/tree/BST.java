package tree;

import java.util.*;

class BST {

	private Node root = new Node(0);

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
	public Node rSearch(int key) {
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
			root = null;
			System.out.println("tree deleted");
			return;
		}

		Node parent = rSearch(key);

		Boolean isleft = false;
		if (key < parent.getkey()) {
			isleft = true;
		}
		Node child = (isleft) ? parent.left() : parent.right();
		System.out.println(" child set to" + child.getkey() + " parent set to" + parent.getkey());
		if (child.left() == null && child.right() == null) {
			if (isleft) {
				parent.setleft(null);
			} else {
				parent.setright(null);
			}
			System.out.println("removed leaf " + key);
			return;
		}

		else if (child.left() != null && child.right() != null) {
			Node childchildleft = child.left();
			Node childchildright = child.right();
			parent.setleft(null);
			parent.setleft(childchildleft);

			parent.setright(null);
			parent.setright(childchildright);

			System.out.println("removed node " + key + " and set childleft " + childchildleft.getkey()
					+ " and set childright " + childchildright.getkey() + " to " + parent.getkey());

			System.out.println("removed " + key);
			return;
		} else if (child.left() != null && child.left().getkey() < child.getkey()) {

			Node childchild = child.left();

			parent.setleft(null);
			parent.setleft(childchild);
			System.out.println(
					"removed node left " + key + " and set child " + childchild.getkey() + "to " + parent.getkey());
			return;
		} else if (child.right() != null) {
			Node childchild = child.right();
			parent.setright(null);
			parent.setright(childchild);
			System.out.println(
					"removed node right " + key + " and set child " + childchild.getkey() + "to " + parent.getkey());
			return;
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

	public void rotate(int key, String s) {
		Node parent = rSearch(key);
		
		if (parent == null) {
			System.out.println("not found");
			return;
		}
		
		if (!"left".equals(s) && !"right".equals(s)) {
			System.out.println("bad rotation");
			return;
		}
		
		Node rotate;
		Boolean isleft = false;
		
		
		if (key < parent.getkey()) {
			isleft = true;
			 rotate = parent.left();
		} else {
			 rotate = parent.right();
		}

		switch (s) {

		case "left": {
			Node rotatechild = rotate.right();
			if (isleft) {
				
			}
			else {
				parent.setright(rotatechild);
				if (rotatechild.left()==null) {
					rotatechild.setleft(rotate);
					return;
				}
				else {
					while(rotatechild.left()!=null) {
						rotatechild = rotatechild.left();
					}
					rotatechild.setleft(rotate);
					return;
				}
			}
		}

		case "right": {
			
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