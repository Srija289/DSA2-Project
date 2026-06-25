class BSTNode {
    Restaurant data;
    BSTNode left, right;

    BSTNode(Restaurant r) {
        data = r;
    }
}

public class BSTRestaurant {
    BSTNode root;

    BSTNode insert(BSTNode root, Restaurant r) {
        if (root == null)
            return new BSTNode(r);

        if (r.id < root.data.id)
            root.left = insert(root.left, r);
        else
            root.right = insert(root.right, r);

        return root;
    }

    void inorder(BSTNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.data);
            inorder(root.right);
        }
    }
}