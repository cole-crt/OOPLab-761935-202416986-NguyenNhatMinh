package hust.soict.hedspi.aims.cart;

import hust.soict.hedspi.aims.disc.DigitalVideoDisc;
import java.util.Collections;
import java.util.ArrayList;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.utils.MediaComparatorByCostTitle;
import hust.soict.hedspi.aims.utils.MediaComparatorByTitleCost;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private ArrayList<Media> itemsOrdered = new ArrayList<>();
    
    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
    
    public void addMedia(Media media) {
        if (itemsOrdered.size() >= 20) {
            System.out.println("The cart is almost full");
            return;
        }

        itemsOrdered.add(media);
        System.out.println("The media has been added");
    }
    
    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("The media has been removed");
        } else {
            System.out.println("The media is not in the cart");
        }
    }
  
    public float totalCost() {
        float total = 0;

        for (Media media : itemsOrdered) {
            total += media.getCost();
        }

        return total;
    }
    
    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");

        int i = 1;
        for (Media media : itemsOrdered) {
            System.out.println(i + ". " + media.toString());
            i++;
        }

        System.out.println("Total cost: " + totalCost());
        System.out.println("***************************************************");
    }
    
    public void searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println("Found: " + media);
                return;
            }
        }
        System.out.println("No media found with ID: " + id);
    }
    
    public void searchByTitle(String title) {
        boolean found = false;

        for (Media media : itemsOrdered) {
            if (media.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println("Found: " + media);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No media found with title: " + title);
        }
    }
    
    public Media searchByTitleReturn(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }
    
    public void removeByTitle(String title) {
        Media toRemove = null;

        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                toRemove = media;
                break;
            }
        }

        if (toRemove != null) {
            itemsOrdered.remove(toRemove);
            System.out.println("Media removed from cart.");
        } else {
            System.out.println("Media not found in cart.");
        }
    }
    
    public void sortByTitleCost() {
    	Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCostTitle() {
    	Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }
}
