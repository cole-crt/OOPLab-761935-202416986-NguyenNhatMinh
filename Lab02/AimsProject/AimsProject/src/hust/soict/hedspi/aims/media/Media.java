package hust.soict.hedspi.aims.media;

import java.util.Comparator;
import hust.soict.hedspi.aims.utils.MediaComparatorByTitleCost;
import hust.soict.hedspi.aims.utils.MediaComparatorByCostTitle;

public class Media {
    private int id;
    private String title;
    private String category;
    private float cost;

    // Constructors
    public Media() {}

    public Media(String title) {
        this.title = title;
    }

    public Media(String title, String category, float cost) {
        this.title = title;
        this.category = category;
        this.cost = cost;
    }
    
    public static final Comparator<Media> COMPARE_BY_TITLE_COST =
            new MediaComparatorByTitleCost();

    public static final Comparator<Media> COMPARE_BY_COST_TITLE =
            new MediaComparatorByCostTitle();

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }
    @Override
    public boolean equals(Object obj) {
        // same object
        if (this == obj) return true;

        // null or different class
        if (obj == null || !(obj instanceof Media)) return false;

        // cast
        Media other = (Media) obj;

        // compare title (handle null safely)
        if (this.getTitle() == null) {
            return other.getTitle() == null;
        }

        return this.getTitle().equals(other.getTitle());
    }
    
}