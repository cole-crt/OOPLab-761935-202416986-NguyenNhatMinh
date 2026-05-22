package hust.soict.hedspi.aims.store;

import java.util.ArrayList;
import hust.soict.hedspi.aims.media.Media;

public class Store {
	private ArrayList<Media> itemsInStore = new ArrayList<>();
	
	public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }

	public void addMedia(Media media) {
	    itemsInStore.add(media);
	    System.out.println("The media has been added to the store");
	}

	public void removeMedia(Media media) {
	    if (itemsInStore.contains(media)) {
	        itemsInStore.remove(media);
	        System.out.println("The media has been removed from the store");
	    } else {
	        System.out.println("The media is not in the store");
	    }
	}
	
	
	public Media searchByTitle(String title) {
	    for (Media media : itemsInStore) {
	        if (media.getTitle().equalsIgnoreCase(title)) {
	            return media;
	        }
	    }
	    return null; // not found
	}
	
	public void printStore() {
	    System.out.println("***********************STORE***********************");

	    int i = 1;
	    for (Media media : itemsInStore) {
	        System.out.println(i + ". " + media.toString());
	        i++;
	    }

	    System.out.println("***************************************************");
	}
}