package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() { return title; }
    public int getLength() { return length; }

    @Override
    public void play() throws PlayerException {
        if (this.length > 0) {
            System.out.println("Dang phat track: " + this.title);
            System.out.println("Thoi luong track: " + this.length);
        } else {
            System.err.println("LOI: Track [" + this.title + "] khong the phat (thoi luong bang 0 hoac am).");
            throw new PlayerException("LOI: Track [" + this.title + "] khong the phat (thoi luong bang 0 hoac am).");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Track)) return false;
        Track other = (Track) obj;
        return this.length == other.getLength() && 
               this.title != null && this.title.equals(other.getTitle());
    }
}