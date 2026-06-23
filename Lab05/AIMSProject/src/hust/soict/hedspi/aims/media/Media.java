package hust.soict.hedspi.aims.media;

import java.util.Comparator;

public abstract class Media implements Comparable<Media> {
    private int id;
    private String title;
    private String category;
    private float cost;

    private static int nbMedia = 0;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    public Media() {
        this.id = ++nbMedia; 
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public float getCost() { return cost; }
    public void setCost(float cost) { this.cost = cost; }
 
    public boolean isMatch(String title) {
        return this.getTitle() != null && this.getTitle().toLowerCase().contains(title.toLowerCase());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Media)) return false;
        
        Media other = (Media) obj;
        boolean titleEquals = (this.title == null && other.getTitle() == null) ||
                              (this.title != null && this.title.equals(other.getTitle()));
        boolean costEquals = Float.compare(this.cost, other.getCost()) == 0;
        
        return titleEquals && costEquals;
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) throw new NullPointerException("Khong the so sanh voi null");

        int titleDiff = (this.title == null) ? 
                        (other.getTitle() == null ? 0 : -1) : 
                        (other.getTitle() == null ? 1 : this.title.compareTo(other.getTitle()));
        if (titleDiff != 0) return titleDiff;
        
        return Float.compare(this.cost, other.getCost());
    }
}

class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        int titleDiff = m1.getTitle().compareTo(m2.getTitle());
        if (titleDiff != 0) return titleDiff;
        return Float.compare(m2.getCost(), m1.getCost());
    }
}

class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        int costDiff = Float.compare(m2.getCost(), m1.getCost());
        if (costDiff != 0) return costDiff;
        return m1.getTitle().compareTo(m2.getTitle());
    }
}