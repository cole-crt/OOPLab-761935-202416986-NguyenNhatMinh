package hust.soict.hedspi.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import hust.soict.hedspi.aims.store.Store;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class StoreManagerScreen extends JFrame{
	private Store store;
	
	JPanel createNorth() {
		JPanel north = new JPanel();
		north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
		north.add(createMenuBar());
		north.add(createHeader());
		return north;
	}
	
	JMenuBar createMenuBar() {

	    JMenu menu = new JMenu("Options");

	    JMenuItem viewStore = new JMenuItem("View store");
	    menu.add(viewStore);

	    JMenu smUpdateStore = new JMenu("Update Store");

	    JMenuItem addBook = new JMenuItem("Add Book");
	    JMenuItem addCD = new JMenuItem("Add CD");
	    JMenuItem addDVD = new JMenuItem("Add DVD");

	    smUpdateStore.add(addBook);
	    smUpdateStore.add(addCD);
	    smUpdateStore.add(addDVD);

	    menu.add(smUpdateStore);

	    JMenuBar menuBar = new JMenuBar();
	    menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
	    menuBar.add(menu);

	    addBook.addActionListener(e -> {
	        new AddBookToStoreScreen(store);
	    });

	    addCD.addActionListener(e -> {
	        new AddCompactDiscToStoreScreen(store);
	    });

	    addDVD.addActionListener(e -> {
	        new AddDigitalVideoDiscToStoreScreen(store);
	    });

	    viewStore.addActionListener(e -> {
	    });
	    
	    return menuBar;
	}
	
	JPanel createHeader() {
		JPanel header = new JPanel();
		header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
		
		JLabel title = new JLabel("AIMS");
		title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
		title.setForeground(Color.CYAN);
		
		header.add(Box.createRigidArea(new Dimension(10, 10)));
		header.add(title);
		header.add(Box.createHorizontalGlue());
		header.add(Box.createRigidArea(new Dimension(10, 10)));
		
		return header;
	}
	JPanel createCenter() {
	    JPanel center = new JPanel();

	    center.setLayout(new GridLayout(0, 3, 2, 2));
	    
	    ArrayList<Media> mediaInStore = store.getItemsInStore();

	    for (Media media : mediaInStore) {
	        center.add(new MediaStore(media));
	    }

	    return center;
	}
	
	private class MediaStore extends JPanel{
		private Media media;
		public MediaStore(Media media) {
			this.media = media;
			this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
			
			JLabel title = new JLabel(media.getTitle());
			title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
			title.setAlignmentX(CENTER_ALIGNMENT);
			
			JLabel cost = new JLabel(""+media.getCost()+" $");
			cost.setAlignmentX(CENTER_ALIGNMENT);
			
			JPanel container = new JPanel();
			container.setLayout(new FlowLayout(FlowLayout.CENTER));
			
			JButton addToCartButton = new JButton("Add to cart");

			addToCartButton.addActionListener(e -> {
			    System.out.println(media.getTitle() + " added to cart");
			});

			container.add(addToCartButton);
			
			if(media instanceof Playable) {
				JButton playButton = new JButton("Play");
				
				playButton.addActionListener(e -> {
			        ((Playable) media).play();
			    });
				
				container.add(playButton);
			}
			
			this.add(Box.createVerticalGlue());
			this.add(title);
			this.add(cost);
			this.add(Box.createVerticalGlue());
			this.add(container);
			
			this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		}
	}
	
	public StoreManagerScreen(Store store) {
	    this.store = store;

	    Container cp = getContentPane();
	    cp.setLayout(new BorderLayout());

	    cp.add(createNorth(), BorderLayout.NORTH);
	    cp.add(createCenter(), BorderLayout.CENTER);

	    setTitle("Store");
	    setSize(1024, 768);
	    setVisible(true);

	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public static void main(String[] args) {

	    Store store = new Store();

	    store.addMedia(new DigitalVideoDisc(
	            "The Lion King",
	            "Animation",
	            "Roger Allers",
	            87,
	            19.95f));

	    store.addMedia(new DigitalVideoDisc(
	            "Star Wars",
	            "Science Fiction",
	            "George Lucas",
	            124,
	            24.95f));

	    new StoreManagerScreen(store);
	}
}
