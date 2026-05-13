package bst;

import model.Contact;
import java.util.*;

public class ContactBST {
    public BSTNode root;

    // INSERT
    public BSTNode insert(BSTNode root, Contact contact) {
        if (root == null) return new BSTNode(contact);

        int cmp = contact.name.trim().compareToIgnoreCase(root.contact.name.trim());

        if (cmp < 0)
            root.left = insert(root.left, contact);
        else if (cmp > 0)
            root.right = insert(root.right, contact);
        else
            root.contact = contact; // update if same name

        return root;
    }

    // SEARCH
    public Contact search(BSTNode root, String name) {
        if (root == null) return null;

        int cmp = name.trim().compareToIgnoreCase(root.contact.name.trim());

        if (cmp == 0) return root.contact;
        if (cmp < 0) return search(root.left, name);
        return search(root.right, name);
    }

    // DELETE
    public BSTNode delete(BSTNode root, String name) {
        if (root == null) return null;

        int cmp = name.trim().compareToIgnoreCase(root.contact.name.trim());

        if (cmp < 0)
            root.left = delete(root.left, name);
        else if (cmp > 0)
            root.right = delete(root.right, name);
        else {
            // found node
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            BSTNode min = findMin(root.right);
            root.contact = min.contact;
            root.right = delete(root.right, min.contact.name);
        }
        return root;
    }

    private BSTNode findMin(BSTNode root) {
        while (root.left != null) root = root.left;
        return root;
    }

    // UPDATE
    public boolean update(String name, String phone, String email) {
        Contact c = search(root, name);
        if (c != null) {
            c.phone = phone.trim();
            c.email = email.trim();
            return true;
        }
        return false;
    }

    // GET ALL
    public List<Contact> getAllContacts() {
        List<Contact> list = new ArrayList<>();
        inorder(root, list);
        return list;
    }

    private void inorder(BSTNode root, List<Contact> list) {
        if (root != null) {
            inorder(root.left, list);
            list.add(root.contact);
            inorder(root.right, list);
        }
    }
}
