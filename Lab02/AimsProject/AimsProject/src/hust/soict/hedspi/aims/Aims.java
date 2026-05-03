package hust.soict.hedspi.aims;

import java.util.Scanner;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.store.Store;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.Playable;

public class Aims {
    public static void main(String[] args) {
        Store store = new Store();
        Cart cart = new Cart();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    viewStore(store, cart, scanner);
                    break;
                case 2:
                    updateStore(store, scanner);
                    break;
                case 3:
                    seeCart(cart, scanner);
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    public static void viewStore(Store store, Cart cart, Scanner scanner) {
        while (true) {
            store.printStore();
            storeMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();

                    Media media = store.searchByTitle(title);

                    if (media != null) {
                        System.out.println(media);

                        mediaDetailsMenu();
                        int opt = scanner.nextInt();
                        scanner.nextLine();

                        if (opt == 1) {
                            cart.addMedia(media);
                            System.out.println("Items in cart: " + cart.getItemsOrdered().size());
                        } else if (opt == 2 && media instanceof Playable) {
                            ((Playable) media).play();
                        }
                    } else {
                        System.out.println("Not found!");
                    }
                    break;

                case 2:
                    System.out.print("Enter title to add: ");
                    String addTitle = scanner.nextLine();
                    Media m = store.searchByTitle(addTitle);
                    if (m != null) cart.addMedia(m);
                    break;

                case 3:
                    System.out.print("Enter title to play: ");
                    String playTitle = scanner.nextLine();
                    Media p = store.searchByTitle(playTitle);
                    if (p == null) {
                        System.out.println("Media not found!");
                    } else if (p instanceof Playable) {
                        ((Playable) p).play();
                    } else {
                        System.out.println("This media cannot be played.");
                    }
                    break;

                case 4:
                    seeCart(cart, scanner);
                    break;

                case 0:
                    return;
            }
        }
    }
    
    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }
    
    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media’s details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }
    
    public static void mediaDetailsMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }
    
    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }
    
    public static void updateStore(Store store, Scanner scanner) {
        System.out.println("1. Add media");
        System.out.println("2. Remove media");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();

            System.out.print("Enter category: ");
            String category = scanner.nextLine();

            System.out.print("Enter cost: ");
            float cost = scanner.nextFloat();
            scanner.nextLine();

            Media media = new DigitalVideoDisc(title, category, cost);
            
            store.addMedia(media);

        } else if (choice == 2) {
            System.out.print("Enter title to remove: ");
            String title = scanner.nextLine();

            Media media = store.searchByTitle(title);
            if (media != null) {
                store.removeMedia(media);
            }
        }
    }
    
    public static void seeCart(Cart cart, Scanner scanner) {
        while (true) {
            cart.print();
            cartMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    cart.searchByTitle(title);
                    break;

                case 2:
                    System.out.println("1. Sort by title");
                    System.out.println("2. Sort by cost");

                    int opt = scanner.nextInt();
                    scanner.nextLine();

                    if (opt == 1) cart.sortByTitleCost();
                    else cart.sortByCostTitle();
                    break;

                case 3:
                    System.out.print("Enter title to remove: ");
                    String remove = scanner.nextLine();
                    cart.removeByTitle(remove);
                    break;

                case 4:
                    System.out.print("Enter title to play: ");
                    String play = scanner.nextLine();
                    Media m = cart.searchByTitleReturn(play);
                    if (m instanceof Playable) {
                        ((Playable) m).play();
                    }
                    break;

                case 5:
                    System.out.println("Order placed!");
                    return;

                case 0:
                    return;
            }
        }
    }
}