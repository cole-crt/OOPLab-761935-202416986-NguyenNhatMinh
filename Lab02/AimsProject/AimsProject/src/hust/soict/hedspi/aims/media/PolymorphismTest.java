package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import hust.soict.hedspi.aims.media.*;

public class PolymorphismTest {
    public static void main(String[] args) {

        ArrayList<Media> mediae = new ArrayList<>();
        DigitalVideoDisc dvd =
                new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);

            Book book =
                new Book("Java Programming", "Education", 29.99f);

            CompactDisc cd =
                new CompactDisc("Best Hits", "Music", "Various Artists", 15.50f);

            cd.addTrack(new Track("Song 1", 3));
            cd.addTrack(new Track("Song 2", 4));

            mediae.add(dvd);
            mediae.add(book);
            mediae.add(cd);
            for (Media media : mediae) {
                System.out.println(media.toString());
            	}
    	}
}
