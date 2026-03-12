import java.util.*;

class Destination {
    String name;
    int price;

    Destination(String name, int price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println(name + " - ₹" + price);
    }
}

public class travelPlanner {

    static ArrayList<Destination> destinations = new ArrayList<Destination>();
    static ArrayList<String> favorites = new ArrayList<String>();
    static ArrayList<String> bookings = new ArrayList<String>();
    static HashMap<String, ArrayList<String>> itinerary = new HashMap<String, ArrayList<String>>();
    static HashMap<String, String> users = new HashMap<String, String>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        destinations.add(new Destination("Goa", 5000));
        destinations.add(new Destination("Kerala", 3500));
        destinations.add(new Destination("Ooty", 3000));

        int choice = -1;

        while (choice != 0) {

            System.out.println("\n=== Travel Planner ===");
            System.out.println("1. Show Destinations");
            System.out.println("2. Add Favorite");
            System.out.println("3. Show Favorites");
            System.out.println("4. Book Destination");
            System.out.println("5. Booking History");
            System.out.println("6. Add Day Planner Task");
            System.out.println("7. Show Planner");
            System.out.println("8. Generate Packing List");
            System.out.println("9. Register User");
            System.out.println("10. Login");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    showDestinations();
                    break;

                case 2:
                    addFavorite();
                    break;

                case 3:
                    showFavorites();
                    break;

                case 4:
                    bookDestination();
                    break;

                case 5:
                    showBookings();
                    break;

                case 6:
                    addTask();
                    break;

                case 7:
                    showPlanner();
                    break;

                case 8:
                    packingList();
                    break;

                case 9:
                    register();
                    break;

                case 10:
                    login();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void showDestinations() {
        System.out.println("\nPopular Destinations:");
        for (Destination d : destinations) {
            d.display();
        }
    }

    static void addFavorite() {
        System.out.print("Enter destination name: ");
        String name = sc.nextLine();
        favorites.add(name);
        System.out.println("Added to favorites.");
    }

    static void showFavorites() {
        System.out.println("\nFavorite Destinations:");
        for (String f : favorites) {
            System.out.println(f);
        }
    }

    static void bookDestination() {
        System.out.print("Enter place to book: ");
        String place = sc.nextLine();
        bookings.add(place);
        System.out.println("Booking successful!");
    }

    static void showBookings() {
        System.out.println("\nBooking History:");
        for (String b : bookings) {
            System.out.println(b);
        }
    }

    static void addTask() {
        System.out.print("Enter day: ");
        String day = sc.nextLine();

        System.out.print("Enter task: ");
        String task = sc.nextLine();

        if (!itinerary.containsKey(day)) {
            itinerary.put(day, new ArrayList<String>());
        }

        itinerary.get(day).add(task);
        System.out.println("Task added.");
    }

    static void showPlanner() {
        System.out.println("\nDay Wise Planner:");

        for (String day : itinerary.keySet()) {
            System.out.println(day);

            for (String task : itinerary.get(day)) {
                System.out.println(" - " + task);
            }
        }
    }

    static void packingList() {
        ArrayList<String> items = new ArrayList<String>();

        items.add("Passport");
        items.add("Tickets");
        items.add("Phone Charger");
        items.add("Camera");
        items.add("Clothes");
        items.add("Medicine");

        System.out.println("\nPacking List:");

        for (String item : items) {
            System.out.println("- " + item);
        }
    }

    static void register() {
        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        users.put(u, p);
        System.out.println("Registered successfully.");
    }

    static void login() {
        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        if (users.containsKey(u) && users.get(u).equals(p)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Wrong credentials");
        }
    }
}