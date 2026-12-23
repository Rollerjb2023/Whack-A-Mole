// Brandon Roller
// Whack-a-Mole mole class
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
public class Mole {
   // Fields
   /*myX: Where on the X axis the mole shows
     myY: Where on the Y axis the mole shows
     showing: Whether or not the mole will be 
       painted when the screen updates
     myColor: Background color of the mole
     Frequency: A random integer betweeen 25 and 49 that says 
       how often the mole will show up
     Theoretically, the higher the number, the less often it shows*/
   private int myX, myY, frequency;
   private boolean showing;
   private Color myColor = new Color(150, 150, 150); // gray

   //No default constructor
   public Mole(int x, int y) {
      myX = x;
      myY = y;
      showing = false;
      frequency = (int) (Math.random() * 25 + 25);
   }

   // This constructor is used by the programmer to demand a property
   public Mole(int x, int y, boolean show, int f) {
      myX = x;
      myY = y;
      showing = show;
      frequency = f;
   }

   // Accessor methods:
   // Returns getX
   public int getX()
   {
      return myX;
   }
   // Returns myY
   public int getY()      
   { 
      return myY;
   }
   // Returns a boolean describing if
   // the mole should be drawn or not
   public boolean getStatus()
   {  
      return showing;
   }
   // Returns the mole's frequency
   public int getFrequency()
   {
      return frequency;
   }
   // Determines if the click was in the mole's
   // "hitbox" while the mole is showing
   // The hitbox is slightly larger than the mole
   // to prevent unresponsiveness.
   public boolean isPointAwarded(int x, int y)
   {
      return getX()-33 <= x && x <= getX()+33 && getY()-33 <= y && y <= getY()+33 && getStatus();
   }
   // Setter methods:
   // Toggles showing (true->false; false->true)
   public void changeStatus()
   {
      showing = !showing; 
   }
   // Changes the mole's frequency
   public void setFrequency(int f)
   {
      frequency = f;
   }
   // Defines how to show the mole
   public void draw(Graphics myBuffer) 
   {
      // If the mole should be shown right now, draw it, if not, draw a hole
      if(getStatus())
      {
         myBuffer.setColor(myColor);
         // Circle in the center of the specified loation with a diameter of 60 pixels
         myBuffer.fillOval(getX()-30, getY()-30, 60, 60); // The body
         
         //Whiskers
         myBuffer.setColor(Color.WHITE);
         myBuffer.drawLine(getX()-25, getY()-15, getX()+25, getY()+15);
         myBuffer.drawLine(getX()-28, getY()-5, getX()+28, getY()+5);
         myBuffer.drawLine(getX()-28, getY()+5, getX()+28, getY()-5);
         myBuffer.drawLine(getX()-25, getY()+15, getX()+25, getY()-15);
         
         // Nose:
         myBuffer.setColor(Color.PINK);
         myBuffer.fillOval(getX()-17, getY()-10, 20, 20);
         myBuffer.fillOval(getX()-3, getY()-10, 20, 20);
         myBuffer.setColor(Color.BLACK);
         myBuffer.fillOval(getX()-6, getY()-4, 8, 8);
         myBuffer.fillOval(getX()-2, getY()-4, 8, 8);
      }
      // The hole
      else
      {
         myBuffer.setColor(new Color(200,95,20));
         myBuffer.fillOval(getX()-30, getY()-30, 60, 60);
         myBuffer.setColor(new Color(105,53,15));
         myBuffer.fillOval(getX()-25, getY()-25, 50, 50);
         myBuffer.setColor(new Color(53,53,53));
         myBuffer.fillOval(getX()-20, getY()-20, 40, 40);
         myBuffer.setColor(Color.BLACK);
         myBuffer.fillOval(getX()-15, getY()-15, 30, 30);
      }
   }
}