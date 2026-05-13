package bst;

import model.Contact;

public class BSTNode {
    public Contact contact;
    public BSTNode left, right;

    public BSTNode(Contact contact) {
        this.contact = contact;
    }
}
