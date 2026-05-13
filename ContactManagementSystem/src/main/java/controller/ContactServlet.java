package controller;

import bst.ContactBST;
import model.Contact;
import service.ExcelService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ContactServlet extends HttpServlet {

    ContactBST bst = new ContactBST();

    public void init() {
        try {
            for (Contact c : ExcelService.loadContacts()) {
                bst.root = bst.insert(bst.root, c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        try {

            // ADD
            if ("add".equals(action)) {
                Contact c = new Contact(
                        req.getParameter("name"),
                        req.getParameter("phone"),
                        req.getParameter("email")
                );

                bst.root = bst.insert(bst.root, c);
                ExcelService.rewrite(bst.getAllContacts());

                req.setAttribute("message", "Contact Added Successfully!");
            }

            // SEARCH
            else if ("search".equals(action)) {
                String name = req.getParameter("name").trim();
                Contact c = bst.search(bst.root, name);

                if (c != null) {
                    req.setAttribute("result",
                            "Name: " + c.name +
                            ", Phone: " + c.phone +
                            ", Email: " + c.email);
                } else {
                    req.setAttribute("result", "Contact Not Found!");
                }
            }

            // DELETE (FIXED)
            else if ("delete".equals(action)) {
                String name = req.getParameter("name").trim();

                Contact c = bst.search(bst.root, name);

                if (c != null) {
                    bst.root = bst.delete(bst.root, name);
                    ExcelService.rewrite(bst.getAllContacts());
                    req.setAttribute("message", "Contact Deleted Successfully!");
                } else {
                    req.setAttribute("message", "Contact Not Found!");
                }
            }

            // UPDATE
            else if ("update".equals(action)) {
                String name = req.getParameter("name").trim();

                boolean updated = bst.update(
                        name,
                        req.getParameter("phone"),
                        req.getParameter("email")
                );

                if (updated) {
                    ExcelService.rewrite(bst.getAllContacts());
                    req.setAttribute("message", "Contact Updated Successfully!");
                } else {
                    req.setAttribute("message", "Contact Not Found!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
        rd.forward(req, res);
    }
}