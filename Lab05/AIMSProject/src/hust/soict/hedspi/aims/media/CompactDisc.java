package hust.soict.hedspi.aims.media;
import java.util.ArrayList;

import hust.soict.hedspi.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super();
        if (cost < 0) {
            throw new IllegalArgumentException("Gia khong duoc am.");
        }
        this.setTitle(title);
        this.setCategory(category);
        this.artist = artist;
        this.setDirector(director);
        this.setCost(cost);
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
            System.out.println("Da them track: " + track.getTitle());
        } else {
            throw new IllegalArgumentException("Track da co trong danh sach.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Da xoa track: " + track.getTitle());
        } else {
            throw new IllegalArgumentException("Track khong ton tai.");
        }
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Dang phat CD: " + this.getTitle());
            System.out.println("Nghe si CD: " + this.artist);
            for (Track track : tracks) {
                try {
                    track.play();
                } catch (PlayerException e) {
                    System.err.println(e.getMessage());
                    throw e;
                }
            }
        } else {
            throw new PlayerException("Khong the phat CD (Thoi luong bang 0 hoac am).");
        }
    }
}