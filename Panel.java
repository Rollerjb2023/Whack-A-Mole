// Brandon Roller 5/21/2020
// Panel file for Whack-a-Mole
import javax.swing.*;
import java.awt.*;
import java.awt.event.*; // Events
import java.awt.image.*;
public class Panel extends JPanel
{
   // Fields
   // Constants
   private static final int FRAME = 500;
   private static final Color BACKGROUND = new Color(3, 200, 5);
   // Objects
   private final BufferedImage myImage;
   private final Graphics myBuffer;
   private final Mole oneOne, oneTwo, oneThree, twoOne, twoTwo, twoThree, threeOne, threeTwo, threeThree;
   private final Timer update, clock;
   // Variables
   private int count = 0;
   private int clicks = 0;
   private int time = 60;
   private int score = 0;
   private int highScore = 0;
   public Panel()
   {
      // Mouse listener
      addMouseListener(new Mouse());
   
      // Buffer
      myImage =  new BufferedImage(FRAME, FRAME, BufferedImage.TYPE_INT_RGB);
      myBuffer = myImage.getGraphics();
      myBuffer.setColor(BACKGROUND);
      myBuffer.fillRect(0, 0, FRAME,FRAME);
      
      // Setting timers
      // These timers are started in StartListener
      update = new Timer(50, new UpdateListener());
      clock = new Timer(1000, new TimeListener());
      
      // Instantiating the moles
      /* They are named by their 
         respective locations on 
         the 3 by 3 grid they form */
      oneOne = new Mole(105, 150);
      oneTwo = new Mole(255, 150);
      oneThree = new Mole(405, 150);
      twoOne = new Mole(105, 300);
      twoTwo = new Mole(255, 300);
      twoThree = new Mole(405, 300);
      threeOne = new Mole(105, 450);
      threeTwo = new Mole(255, 450);
      threeThree = new Mole(405, 450);
      
      //Gray GUI bar at the top of the window
      myBuffer.setColor(Color.GRAY);
      myBuffer.fillRect(0, 0, FRAME, 75);
         
      myBuffer.setFont(new Font("Monospaced", Font.BOLD, 25));
      myBuffer.setColor(Color.BLACK);
      myBuffer.drawString("Time Left: " + time, 10, 25);
         
      myBuffer.setFont(new Font("Monospaced", Font.BOLD, 20));
      myBuffer.drawString("High Score: " + highScore, 10, 60);
      myBuffer.drawString("Your Score: " + score, 250, 60);
      
      myBuffer.setColor(Color.RED);
      myBuffer.setFont(new Font("Impact", 0, 95));
      myBuffer.drawString("Whack", 100, 200);
      myBuffer.drawString("A", 200, 295);
      myBuffer.drawString("Mole", 140, 380);
      
      myBuffer.setColor(Color.BLACK);
      myBuffer.setFont(new Font("Monospaced", Font.BOLD, 18));
      myBuffer.drawString("Created by Brandon Roller, May 21-30, 2020", 20, 400);
      
      // Start button
      setLayout(null);
      JButton start = new JButton("Start");
      start.setBounds(FRAME-250, 7, 150, 32);
      start.addActionListener(new StartListener());
      add(start);
      
      
   }
   public void paintComponent(Graphics g)
   {
      g.drawImage(myImage, 0, 0, getWidth(), getHeight(), null);
   }
   /*Resests all variables nescesary to reset
     and stops the timers. 
     Method is called when the start button is 
     pressed and after the clock runs out.*/
   public void reset()
   {
      update.stop();
      clock.stop();
      time = 60;
      count = 0;
      score = 0;
      clicks = 0;
   }
   // Cleans up the board, ubdates the GUI bar one last time,
   // and displays the iconic red "Game Over" text
   public void gameOver()
   {
      // What draws to the buffer
      myBuffer.setColor(BACKGROUND);
      myBuffer.fillRect(0, 0, FRAME, FRAME);
      
      myBuffer.setColor(Color.GRAY);
      myBuffer.fillRect(0, 0, FRAME, 75);
         
      myBuffer.setFont(new Font("Monospaced", Font.BOLD, 25));
      myBuffer.setColor(Color.BLACK);
      myBuffer.drawString("Time Left:", 10, 25);
      // When the user is runing out of time, the clock turns red
      if(time <= 10)
         myBuffer.setColor(Color.RED);
      myBuffer.drawString("" + time, 175, 25);
      myBuffer.setColor(Color.BLACK);
      
      if(score > highScore)
         highScore = score;   
      
      myBuffer.setFont(new Font("Monospaced", Font.BOLD, 20));
      myBuffer.drawString("High Score: " + highScore, 10, 60);
      myBuffer.drawString("Your Score: " + score, 250, 60);
      
      myBuffer.setColor(Color.RED);
      myBuffer.setFont(new Font("Ink free", Font.BOLD, 60));
      myBuffer.drawString("Game Over", 30, 250);
      
      reset();
      repaint();

   }
   // Standard buffer updates
   private class UpdateListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         // Determines if each mole should show, hide, or idle
         count += (int)(Math.random()*5);
         if(count % oneOne.getFrequency() == 0)
         {
            oneOne.changeStatus();
         }
         if(count % oneTwo.getFrequency()  == 0)
         {
            oneTwo.changeStatus();
         }
         if(count % oneThree.getFrequency() == 0)
         {
            oneThree.changeStatus();
         }
         if(count % twoOne.getFrequency() == 0)
         {
            twoOne.changeStatus();
         }
         if(count % twoTwo.getFrequency() == 0)
         {
            twoTwo.changeStatus();
         }
         if(count % twoThree.getFrequency() == 0)
         {
            twoThree.changeStatus();
         }
         if(count % threeOne.getFrequency() == 0)
         {
            threeOne.changeStatus();
         }
         if(count % threeTwo.getFrequency() == 0)
         {
            threeTwo.changeStatus();
         }
         if(count % threeThree.getFrequency() == 0)
         {
            threeThree.changeStatus();
         }
         
         // What draws to the buffer
         
         myBuffer.setColor(BACKGROUND);
         myBuffer.fillRect(0, 0, FRAME, FRAME);         
   
         // Mole.draw(myBuffer)
         // Puts the moles on the screen
         oneOne.draw(myBuffer);
         oneTwo.draw(myBuffer);
         oneThree.draw(myBuffer);
         twoOne.draw(myBuffer);
         twoTwo.draw(myBuffer);
         twoThree.draw(myBuffer);
         threeOne.draw(myBuffer);
         threeTwo.draw(myBuffer);
         threeThree.draw(myBuffer);
         
         //Updating the GUI bar
         myBuffer.setColor(Color.GRAY);
         myBuffer.fillRect(0, 0, FRAME, 75);
         
         myBuffer.setFont(new Font("Monospaced", Font.BOLD, 25));
         myBuffer.setColor(Color.BLACK);
         myBuffer.drawString("Time Left:", 10, 25);
         // When the user is runing out of time, the clock turns red
         if(time <= 10)
            myBuffer.setColor(Color.RED);
         myBuffer.drawString("" + time, 175, 25);
         myBuffer.setColor(Color.BLACK);
         
         myBuffer.setFont(new Font("Monospaced", Font.BOLD, 20));
         myBuffer.drawString("High Score: " + highScore, 10, 60);
         myBuffer.drawString("Your Score: " + score, 250, 60);
          
         repaint();
      }
   }
   // Increments the clock each second and calls 
   // gameOver() when at 0 seconds left.
   private class TimeListener implements ActionListener
   { 
      public void actionPerformed(ActionEvent e)
      {
         if(time > 0)
            time -= 1;
         else
         {
            gameOver();
         }   
      }
   }
   // Essentally starts the game when the start button is pressed
   // Calls reset() and restarts the timers
   // Structured to allow restarting mid-game 
   private class StartListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         reset();
         
         clock.start();
         update.start();
      }
   }
   // Awards a point if mouse is clicked.
   /* I hope to have it only award a point 
      if the mouse clickes inside the hit-box
      of a shown circle*/
   private class Mouse extends MouseAdapter
   {
      public void mousePressed(MouseEvent e)
      {
         //score++; Increments the score
         if(oneOne.isPointAwarded(e.getX(), e.getY()))
         {   
            score++;
            oneOne.changeStatus();
         }
         else if(oneTwo.isPointAwarded(e.getX(), e.getY()))
         {
            score++;
            oneTwo.changeStatus();
         }
         else if(oneThree.isPointAwarded(e.getX(), e.getY()))
         {
            score++;
            oneThree.changeStatus();
         }
         else if(twoOne.isPointAwarded(e.getX(), e.getY()))
         {   
            score++;
            twoOne.changeStatus();
         }
         else if(twoTwo.isPointAwarded(e.getX(), e.getY()))
         {
            score++;
            twoTwo.changeStatus();
         }
         else if(twoThree.isPointAwarded(e.getX(), e.getY()))
         {
            score++;
            twoThree.changeStatus();
         }
         else if(threeOne.isPointAwarded(e.getX(), e.getY()))
         {   
            score++;
            threeOne.changeStatus();
         }
         else if(threeTwo.isPointAwarded(e.getX(), e.getY()))
         {
            score++;
            threeTwo.changeStatus();
         }
         else if(threeThree.isPointAwarded(e.getX(), e.getY()))
         {
            score++;
            threeThree.changeStatus();
         }
      }
   }
}