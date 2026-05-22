package hust.soict.hedspi.aims.media;

public class Track implements Playable{
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || !(obj instanceof Track)) return false;

        Track other = (Track) obj;

        // compare title
        if (this.title == null) {
            if (other.title != null) return false;
        } else if (!this.title.equals(other.title)) {
            return false;
        }

        // compare length
        return this.length == other.length;
    }
    
    @Override
    public void play() {
        if (length <= 0) {
            System.out.println("ERROR: Track length is non-positive!");
            return;
        }

        System.out.println("Playing Track: " + title);
        System.out.println("Track length: " + length);
    }
}