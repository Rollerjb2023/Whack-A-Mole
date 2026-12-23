// Brandon Roller 5/21/2020
// Whack-a-Mole driver file
import javax.swing.JFrame;
public class Driver
{
   public static void main(String[] args)
   {
      JFrame frame = new JFrame("Whack-A-Mole");
      frame.setSize(500, 500); // 500 by 500 pixel screen
      frame.setLocation(0, 0); // Shows up in the top left corner of the computer
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setContentPane(new Panel()); // Uses Panel.java to paint the screen
      frame.setVisible(true);
   }
}