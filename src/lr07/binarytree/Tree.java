package lr07.binarytree;

public class Tree {
 private Node root;
 public Node find(int key){Node n=root;while(n!=null&&n.iData!=key)n=key<n.iData?n.leftChild:n.rightChild;return n;}
 public void insert(int id,double dd){Node n=new Node(id,dd);if(root==null){root=n;return;}Node cur=root;while(true){if(id==cur.iData){cur.dData=dd;return;}if(id<cur.iData){if(cur.leftChild==null){cur.leftChild=n;return;}cur=cur.leftChild;}else{if(cur.rightChild==null){cur.rightChild=n;return;}cur=cur.rightChild;}}}
 public boolean delete(int key){if(find(key)==null)return false;root=deleteNode(root,key);return true;}
 private Node deleteNode(Node n,int key){if(n==null)return null;if(key<n.iData)n.leftChild=deleteNode(n.leftChild,key);else if(key>n.iData)n.rightChild=deleteNode(n.rightChild,key);else{if(n.leftChild==null)return n.rightChild;if(n.rightChild==null)return n.leftChild;Node successor=n.rightChild;while(successor.leftChild!=null)successor=successor.leftChild;n.iData=successor.iData;n.dData=successor.dData;n.rightChild=deleteNode(n.rightChild,successor.iData);}return n;}
 public Node minimum(){Node n=root;if(n!=null)while(n.leftChild!=null)n=n.leftChild;return n;}public Node maximum(){Node n=root;if(n!=null)while(n.rightChild!=null)n=n.rightChild;return n;}
 public void traverse(int type){walk(root,type);System.out.println();}private void walk(Node n,int type){if(n==null)return;if(type==1)n.displayNode();walk(n.leftChild,type);if(type==2)n.displayNode();walk(n.rightChild,type);if(type==3)n.displayNode();}
 public void displayTree(){if(root==null){System.out.println("Дерево порожнє");return;}draw(root,"", "Корінь: ");}private void draw(Node n,String indent,String branch){if(n==null)return;System.out.println(indent+branch+n.iData);draw(n.leftChild,indent+"    ","L: ");draw(n.rightChild,indent+"    ","R: ");}
}
