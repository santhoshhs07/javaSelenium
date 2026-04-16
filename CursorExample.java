package Nandhu;

import java.awt.Cursor;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class CursorExample {
	    public static void main(String[] args) {
	        Frame frame = new Frame("Cursor Example");
	        frame.addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent we) {
	                System.exit(0);
	            }
	        });

	        // Set the cursor to crosshair
	        frame.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
	        frame.setSize(500, 200);
	        frame.setVisible(true);

	        // Wait for 5 seconds
	        try {
	            Thread.sleep(5000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	        
	         //Set the cursor to default
	        frame.setCursor(Cursor.getDefaultCursor());
	    }
	}

