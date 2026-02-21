import java.util.*;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, AddressBook> addressBookMap = new HashMap<>();

        while (true) {

            System.out.println("\n===== ADDRESS BOOK SYSTEM =====");
            System.out.println("1. Add New Address Book");
            System.out.println("2. Select Address Book");
            System.out.println("3. View All Address Books");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter New Address Book Name: ");
                    String bookName = sc.next();

                    if (addressBookMap.containsKey(bookName)) {
                        System.out.println("Address Book with this name already exists!");
                    } else {
                        addressBookMap.put(bookName, new AddressBook());
                        System.out.println("Address Book created successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Address Book Name to Select: ");
                    String selectedBook = sc.next();

                    AddressBook book = addressBookMap.get(selectedBook);

                    if (book == null) {
                        System.out.println("Address Book not found!");
                        break;
                    }

                    while (true) {

                        System.out.println("\n--- Managing: " + selectedBook + " ---");
                        System.out.println("1. Add Contact");
                        System.out.println("2. Edit Contact");
                        System.out.println("3. Delete Contact");
                        System.out.println("4. View Contacts");
                        System.out.println("5. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int subChoice = sc.nextInt();

                        switch (subChoice) {

                            case 1:
                                System.out.print("Enter First Name: ");
                                String firstName = sc.next();

                                System.out.print("Enter Last Name: ");
                                String lastName = sc.next();

                                System.out.print("Enter Address: ");
                                String address = sc.next();

                                System.out.print("Enter City: ");
                                String city = sc.next();

                                System.out.print("Enter State: ");
                                String state = sc.next();

                                System.out.print("Enter Zip: ");
                                String zip = sc.next();

                                System.out.print("Enter Phone: ");
                                String phone = sc.next();

                                System.out.print("Enter Email: ");
                                String email = sc.next();

                                Contact contact = new Contact(firstName, lastName, address,
                                        city, state, zip, phone, email);

                                book.addContact(contact);
                                break;

                            case 2:
                                System.out.print("Enter First Name to Edit: ");
                                book.editContact(sc.next(), sc);
                                break;

                            case 3:
                                System.out.print("Enter First Name to Delete: ");
                                book.deleteContact(sc.next());
                                break;

                            case 4:
                                book.viewContacts();
                                break;

                            case 5:
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                        if (subChoice == 5) {
                            break;
                        }
                    }
                    break;

                case 3:
                    if (addressBookMap.isEmpty()) {
                        System.out.println("No Address Books available.");
                    } else {
                        System.out.println("Available Address Books:");
                        for (String name : addressBookMap.keySet()) {
                            System.out.println("- " + name);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}