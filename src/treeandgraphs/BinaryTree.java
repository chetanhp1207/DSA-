package treeandgraphs;

import java.util.LinkedList;
import java.util.Queue;

class Node{
	int data;
	Node left,right;
	Node(int data){
		this.data=data;
	}
}

class Traversal{
	public void preorder(Node root) {
		if(root==null) {
			return ;
		}
		System.out.print(root.data+" ");
		preorder(root.left);
		preorder(root.right);
	}
	
	public void inorder(Node root) {
		if(root==null)
			return ;
		inorder(root.left);
		System.out.print(root.data+" ");
		inorder(root.right);
	}
	
	public void postorder(Node root) {
		if(root==null)
			return ;
		postorder(root.left);
		postorder(root.right);
		System.out.print(root.data+" ");
	}
	
	public void levelorder(Node root) {
		if(root==null)
			return ;
		Queue<Node> q=new LinkedList<Node>();
		q.add(root);
		while(!q.isEmpty()) {
			Node c=q.poll();
			System.out.print(c.data+" ");
			
			if(c.left!=null)
				q.add(c.left);
			if(c.right!=null)
				q.add(c.right);
		}
	}
}
public class BinaryTree {
public static void main(String[] args) {
	Node r=new Node(1);
	r.left=new Node(2);
	r.right=new Node(3);
	r.left.left=new Node(4);
	r.left.right=new Node(5);
	r.right.left=new Node(6);
	r.right.right=new Node(7);
	
	Traversal t=new Traversal();
	System.out.println("pre order traversal");
	t.preorder(r);
	System.out.println("\ninorder traversal");
	t.inorder(r);
	System.out.println("\nPost order traversal");
	t.postorder(r);
	System.out.println("\nLevel order traversal");
	t.levelorder(r);
}
}
