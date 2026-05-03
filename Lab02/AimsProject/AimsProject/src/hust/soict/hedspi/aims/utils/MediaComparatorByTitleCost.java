package hust.soict.hedspi.aims.utils;
import java.util.Comparator;
import hust.soict.hedspi.aims.media.Media;

public class MediaComparatorByTitleCost implements Comparator<Media> {

	@Override
	public int compare(Media m1, Media m2) {
	    return Comparator
	            .comparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER)
	            .thenComparing(Comparator.comparing(Media::getCost).reversed())
	            .compare(m1, m2);
	}
}