import kareltherobot.*;


public class Main implements Directions{
  public static void main(String[] args) {
    World.setVisible(true);// allows us to see the run
    World.setSize(16,16);
    World.setDelay(0);

    // The line below creates a Robot that we will refer to as r.  
    // Find out what the numbers and direction do!
    Robot r = new Robot(8,1,North,200000);
		
    // examples of commands you can invoke on a Robot

    int count = 0;

    while (count < 4) {
      
  r.putBeeper();
    r.move();
    r.turnLeft();
    r.turnLeft();
    r.turnLeft();
    r.move();
    r.putBeeper();
    r.move();
    r.turnLeft();
    r.move();
      count++;
    }

  // nt count2 = 0;

  //while (count2 < 2) {}     count2++;
      
  r.putBeeper();
  r.turnLeft();
  r.turnLeft();
  r.move();
  r.turnLeft();
  r.move();
  r.putBeeper();

int count2 = 0;

while (count2 < 6){

  r.turnLeft();
  r.turnLeft();
  r.turnLeft();
  r.move();
  r.turnLeft();
  r.move();
  r.putBeeper();

  count2++;

}
 

  

  
  


    

    }
  }