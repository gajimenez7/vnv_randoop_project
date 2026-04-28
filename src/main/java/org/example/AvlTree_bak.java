package org.example;


public class AvlTree_bak {

	public  AvlNode root;

	public int size;

	public AvlTree_bak() {
	}




	public int find(final int x) {
		AvlNode n = root;
		while (n != null) {
			if (x < n.element) {
				n = n.left;
			} else {
				if (x > n.element) {
					n = n.right;
				} else {
					return n.element;
				}
			}
		}
		return -1;
	}


	public int findMin() {
		AvlNode n = root;
		if (n == null) {
			return -1;
		}
		while (n.left != null) {
			n = n.left;
		}
		return n.element;
	}




	public int findMax() {
		AvlNode n = root;
		if (n == null) {
			return -1;
		}
		//@ decreasing n.height;
		while (n.right != null) {
			n = n.right;
		}
		return n.element;
	}

	// -------------------- insert -------------------//



	public void insert(int x) {
		AvlNode n = new AvlNode();
		n.element = x;
		if (root == null){
			root = n;
		} else {
			root = privateInsert(root, n);
		}
		size++;
	}




	private AvlNode privateInsert(/*@nullable@*/AvlNode n, AvlNode aux) {
		if (n == null){
			return aux;
		} else {
			if (aux.element < n.element) {
				n.left = privateInsert(n.left, aux);
				if (AvlTree_bak.height(n.left) - AvlTree_bak.height(n.right) == 2) {
					if (aux.element < n.left.element) {
						n = AvlTree_bak.rotateWithLeftChild(n);
					} else {
						n = AvlTree_bak.doubleWithLeftChild(n);
					}
				}
			} else {
				if (aux.element > n.element) {
					n.right = privateInsert(n.right, aux);
					if (AvlTree_bak.height(n.right) - AvlTree_bak.height(n.left) == 2) {
						if (aux.element > n.right.element) {
							n = AvlTree_bak.rotateWithRightChild(n);
						} else {
							n = AvlTree_bak.doubleWithRightChild(n);
						}
					}
				}
			}
		}

		n.height = AvlTree_bak.max(AvlTree_bak.height(n.left), AvlTree_bak.height(n.right)) + 1;
		return n;
	}

	private static AvlNode doubleWithLeftChild( AvlNode k3) {
		k3.left = AvlTree_bak.rotateWithRightChild(k3.left);
		return AvlTree_bak.rotateWithLeftChild(k3);
	}

	private static AvlNode doubleWithRightChild( AvlNode k1) {
		k1.right = AvlTree_bak.rotateWithLeftChild(k1.right);
		return AvlTree_bak.rotateWithRightChild(k1);
	}

	//@ assignable \nothing;
	private static int height( AvlNode t) {
		return t == null ? -1 : t.height;
	}

	//@ assignable \nothing;
	private static int max( int lhs,  int rhs) {
		return lhs > rhs ? lhs : rhs;
	}

	private static AvlNode rotateWithLeftChild( AvlNode y) {
		AvlNode k1 = y.left;
		y.left = k1.right;
		k1.right = y;
		y.height = AvlTree_bak.max(AvlTree_bak.height(y.left),
				AvlTree_bak.height(y.right)) + 1;
		k1.height = AvlTree_bak.max(AvlTree_bak.height(k1.left), y.height) + 1;
		return k1;
	}

	private static AvlNode rotateWithRightChild( AvlNode k1) {
		AvlNode k2 = k1.right;
		k1.right = k2.left;
		k2.left = k1;
		k1.height = AvlTree_bak.max(AvlTree_bak.height(k1.left),
				AvlTree_bak.height(k1.right)) + 1;
		k2.height = AvlTree_bak.max(AvlTree_bak.height(k2.right), k1.height) + 1;
		return k2;
	}


	/*@
	 @ requires true;
	 @ ensures \result == false; 
	 @*/
	public boolean generateTreeInstance() {
		if (size == 20)
			return true;
		else
			return false;
	}






}