
class Treetraversal {
    public static void main(String[] args) {
        tree tre = new tree();
        tnode root = null;
        root = tre.insert(root, 100);
        tre.insert(root, 50);
        tre.insert(root, 150);
        tre.insert(root, 25);
        tre.insert(root, 75);
        tre.insert(root, 125);
        tre.insert(root, 175);
        tre.inorder(root,0);
        System.out.println();
        tre.preorder(root,0);
        System.out.println();
        tre.postorder(root,0);
        System.out.println();
        System.out.println(tre.searchnode(root, 25));

    }
}

class tnode {

    int data;
    tnode right, left;

    tnode(int data) {
        this.data = data;
        right = null;
        left = null;
    }
}

class tree {

    tnode insert(tnode root, int data) {

        if (root == null) {
            tnode newnode = new tnode(data);
            return newnode;
        } else if (data < root.data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    void inorder(tnode root, int data) {
        if (root == null) {
            return;
        }
        inorder(root.left, data);
        System.out.print(root.data + "-->");
        inorder(root.right, data);
    }

    void preorder(tnode root, int data) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + "-->");
        preorder(root.left, data);
        preorder(root.right, data);
    }

    void postorder(tnode root, int data) {
        if (root == null) {
            return;
        }
        postorder(root.left, data);
        postorder(root.right, data);
        System.out.print(root.data + "-->");
    }

    boolean searchnode(tnode root, int find) {
        if (root == null) {
            return false;
        } else if (root.data == find) {
            return true;
        } else if (find > root.data) {
            return searchnode(root.left, find);
        } else {
            return searchnode(root.right, find);
        }
    }
}
