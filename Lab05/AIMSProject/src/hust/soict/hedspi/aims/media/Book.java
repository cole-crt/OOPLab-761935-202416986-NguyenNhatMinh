package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private List<String> authors = new ArrayList<String>();

    public Book() {
        super();
    }

    public Book(int id, String title, String category, float cost) {
        super();
        if (cost < 0) {
            throw new IllegalArgumentException("Gia khong duoc am.");
        }
        this.setId(id);
        this.setTitle(title);
        this.setCategory(category);
        this.setCost(cost);
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
            System.out.println("Da them tac gia: " + authorName);
        } else {
            throw new IllegalArgumentException("Tac gia " + authorName + " da co trong danh sach.");
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
            System.out.println("Da xoa tac gia: " + authorName);
        } else {
            throw new IllegalArgumentException("Tac gia " + authorName + " khong ton tai.");
        }
    }

    @Override
    public String toString() {
        return "Sach - " + this.getId() + " - " + this.getTitle() + " - " + this.getCategory() + " - Tac gia: " + authors.toString() + ": " + this.getCost() + " $";
    }
}