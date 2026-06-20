import java.util.*;

class Document {
    String id, filename, owner, date;

    Document(String id, String filename,
             String owner, String date) {
        this.id = id;
        this.filename = filename;
        this.owner = owner;
        this.date = date;
    }
}

class AVLNode {
    Document doc;
    AVLNode left, right;
    int height;

    AVLNode(Document doc) {
        this.doc = doc;
        height = 1;
    }
}

public class DocuTrackCO1 {

    AVLNode root;

    int height(AVLNode n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(AVLNode n) {
        return (n == null) ? 0 :
                height(n.left) - height(n.right);
    }

    AVLNode rightRotate(AVLNode y) {

        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(
                height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(
                height(x.left),
                height(x.right)) + 1;

        return x;
    }

    AVLNode leftRotate(AVLNode x) {

        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(
                height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(
                height(y.left),
                height(y.right)) + 1;

        return y;
    }

    AVLNode insert(AVLNode node,
                   Document doc) {

        if (node == null)
            return new AVLNode(doc);

        if (doc.id.compareTo(node.doc.id) < 0)
            node.left = insert(node.left, doc);

        else if (doc.id.compareTo(node.doc.id) > 0)
            node.right = insert(node.right, doc);

        else
            return node;

        node.height =
                1 + Math.max(
                        height(node.left),
                        height(node.right));

        int balance = getBalance(node);

        if (balance > 1 &&
                doc.id.compareTo(node.left.doc.id) < 0)
            return rightRotate(node);

        if (balance < -1 &&
                doc.id.compareTo(node.right.doc.id) > 0)
            return leftRotate(node);

        if (balance > 1 &&
                doc.id.compareTo(node.left.doc.id) > 0) {

            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 &&
                doc.id.compareTo(node.right.doc.id) < 0) {

            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    AVLNode minValueNode(AVLNode node) {

        AVLNode current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    AVLNode delete(AVLNode root,
                   String id) {

        if (root == null)
            return root;

        if (id.compareTo(root.doc.id) < 0)
            root.left =
                    delete(root.left, id);

        else if (id.compareTo(root.doc.id) > 0)
            root.right =
                    delete(root.right, id);

        else {

            if ((root.left == null)
                    || (root.right == null)) {

                AVLNode temp =
                        (root.left != null)
                                ? root.left
                                : root.right;

                if (temp == null)
                    root = null;
                else
                    root = temp;
            } else {

                AVLNode temp =
                        minValueNode(root.right);

                root.doc = temp.doc;

                root.right =
                        delete(root.right,
                                temp.doc.id);
            }
        }

        if (root == null)
            return root;

        root.height =
                Math.max(
                        height(root.left),
                        height(root.right)) + 1;

        int balance = getBalance(root);

        if (balance > 1 &&
                getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 &&
                getBalance(root.left) < 0) {

            root.left =
                    leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 &&
                getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 &&
                getBalance(root.right) > 0) {

            root.right =
                    rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    Document search(AVLNode root,
                    String id) {

        if (root == null)
            return null;

        if (root.doc.id.equals(id))
            return root.doc;

        if (id.compareTo(root.doc.id) < 0)
            return search(root.left, id);

        return search(root.right, id);
    }

    void inorder(AVLNode root) {

        if (root != null) {

            inorder(root.left);

            System.out.println(
                    root.doc.id + " | "
                            + root.doc.filename + " | "
                            + root.doc.owner + " | "
                            + root.doc.date);

            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        DocuTrackCO1 tree =
                new DocuTrackCO1();

        tree.root = tree.insert(tree.root,
                new Document("DOC102",
                        "Design.ppt",
                        "Abhi",
                        "2025-01-22"));

        tree.root = tree.insert(tree.root,
                new Document("DOC307",
                        "Project.pdf",
                        "Ishan",
                        "2025-01-12"));

        tree.root = tree.insert(tree.root,
                new Document("DOC512",
                        "Invoice.xlsx",
                        "Rahul",
                        "2025-01-18"));

        tree.root = tree.insert(tree.root,
                new Document("DOC001",
                        "Manual.pdf",
                        "Virat",
                        "2025-01-20"));

        tree.root = tree.insert(tree.root,
                new Document("DOC045",
                        "Report.docx",
                        "Nidhi",
                        "2025-01-14"));

        System.out.println("DOCUMENT CATALOG");
        System.out.println("--------------------------");

        tree.inorder(tree.root);

        System.out.println("\nSEARCH RESULT");

        Document d =
                tree.search(tree.root,
                        "DOC102");

        if (d != null)
            System.out.println(
                    "Document Found: "
                            + d.id + " "
                            + d.filename);

        tree.root =
                tree.delete(tree.root,
                        "DOC307");

        System.out.println(
                "\nCATALOG AFTER DELETION OF DOC307");
        System.out.println(
                "--------------------------------");

        tree.inorder(tree.root);
    }
}