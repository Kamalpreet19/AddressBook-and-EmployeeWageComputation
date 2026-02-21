
    import java.util.*;

    public class AddressBook {

        private ArrayList<Contact> contactList = new ArrayList<>();

        public void addContact(Contact contact) {
            contactList.add(contact);
            System.out.println("Contact added successfully!");
        }

        public void editContact(String firstName, Scanner sc) {

            boolean found = false;

            for (Contact c : contactList) {

                if (c.getFirstName().equalsIgnoreCase(firstName)) {

                    System.out.print("Enter new Address: ");
                    c.setAddress(sc.next());

                    System.out.print("Enter new City: ");
                    c.setCity(sc.next());

                    System.out.print("Enter new State: ");
                    c.setState(sc.next());

                    System.out.print("Enter new Zip: ");
                    c.setZip(sc.next());

                    System.out.print("Enter new Phone: ");
                    c.setPhoneNumber(sc.next());

                    System.out.print("Enter new Email: ");
                    c.setEmail(sc.next());

                    System.out.println("Contact updated successfully!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Contact not found!");
            }
        }

        public void deleteContact(String firstName) {

            Iterator<Contact> iterator = contactList.iterator();
            boolean found = false;

            while (iterator.hasNext()) {

                Contact c = iterator.next();

                if (c.getFirstName().equalsIgnoreCase(firstName)) {
                    iterator.remove();
                    System.out.println("Contact deleted successfully!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Contact not found!");
            }
        }

        public void viewContacts() {

            if (contactList.isEmpty()) {
                System.out.println("No contacts available.");
                return;
            }

            for (Contact c : contactList) {

                System.out.println("\n----------------------");
                System.out.println("Name: " + c.getFirstName() + " " + c.getLastName());
                System.out.println("Address: " + c.getAddress());
                System.out.println("City: " + c.getCity());
                System.out.println("State: " + c.getState());
                System.out.println("Zip: " + c.getZip());
                System.out.println("Phone: " + c.getPhoneNumber());
                System.out.println("Email: " + c.getEmail());
            }
        }
    }

