import java.io.*;
import java.util.*;

class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }
}

public class ContactManager {
    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Contact Management System ===");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contact");
            System.out.println("6. Export to File");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: updateContact(); break;
                case 4: deleteContact(); break;
                case 5: searchContact(); break;
                case 6: exportToFile(); break;
                case 7: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }
    private static void addContact() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone) || c.getEmail().equalsIgnoreCase(email)) {
                System.out.println(" Duplicate contact found! Not added.");
                return;
            }
        }
        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }
    private static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
            return;
        }
        System.out.println("\n--- Contact List ---");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i+1) + ". " + contacts.get(i));
        }
    }
    private static void updateContact() {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter contact number to update: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index < 0 || index >= contacts.size()) {
            System.out.println("Invalid index!");
            return;
        }

        Contact contact = contacts.get(index);

        System.out.print("Enter new name (leave blank to keep same): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) contact.setName(name);

        System.out.print("Enter new phone (leave blank to keep same): ");
        String phone = sc.nextLine();
        if (!phone.isEmpty()) contact.setPhone(phone);

        System.out.print("Enter new email (leave blank to keep same): ");
        String email = sc.nextLine();
        if (!email.isEmpty()) contact.setEmail(email);

        System.out.println("Contact updated successfully!");
    }
    private static void deleteContact() {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter contact number to delete: ");
        int index = sc.nextInt() - 1;

        if (index < 0 || index >= contacts.size()) {
            System.out.println(" Invalid index!");
            return;
        }

        contacts.remove(index);
        System.out.println(" Contact deleted successfully!");
    }
    private static void searchContact() {
        System.out.print("Enter keyword (name/email/phone): ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword) ||
                c.getPhone().contains(keyword) ||
                c.getEmail().toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("No matching contact found.");
    }
    private static void exportToFile() {
        try (PrintWriter writer = new PrintWriter(new File("contacts.txt"))) {
            for (Contact c : contacts) {
                writer.println(c);
            }
            System.out.println("Contacts exported to contacts.txt");
        } catch (IOException e) {
            System.out.println(" Error exporting file: " + e.getMessage());
        }
    }
}

