package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super();
        this.setTitle(title);
        this.setCategory(category);
        this.setDirector(director);
        this.setLength(length);
        this.setCost(cost);
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Dang phat DVD: " + this.getTitle());
            System.out.println("Thoi luong DVD: " + this.getLength());
        } else {
            System.err.println("LOI: DVD [" + this.getTitle() + "] khong the phat (thoi luong bang 0 hoac am).");
            throw new PlayerException("LOI: DVD [" + this.getTitle() + "] khong the phat (thoi luong bang 0 hoac am).");
        }
    }
}