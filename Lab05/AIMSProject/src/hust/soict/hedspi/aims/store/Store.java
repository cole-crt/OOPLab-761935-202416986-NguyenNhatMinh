package hust.soict.hedspi.aims.store;

import java.util.ArrayList;
import hust.soict.hedspi.aims.media.Media;


public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("Da them san pham vao cua hang.");
        } else {
            throw new IllegalArgumentException("San pham da co trong cua hang.");
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("Da xoa san pham khoi cua hang.");
        } else {
            throw new IllegalArgumentException("San pham khong ton tai trong cua hang.");
        }
    }

    public void print() {
        System.out.println("***********************CUA HANG***********************");
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i).toString());
        }
        System.out.println("***************************************************");
    }
    public ArrayList<Media> getItemsInStore() {
        return itemsInStore; 
    }
}