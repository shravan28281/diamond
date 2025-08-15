import kareltherobot.*;


public class Main implements Directions{
  public static void main(String[] args) {
    World.setVisible(true);// allows us to see the run
    World.setSize(17,17);
    World.setDelay(2);

    // The line below creates a Robot that we will refer to as r.  
    // Find out what the numbers and direction do!
    Robot r = new Robot(9,1,North,200000);
		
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
      
  r.putBeeper();
  r.turnLeft();
  r.turnLeft();
  r.move();
  r.turnLeft();
  r.move();
  r.putBeeper();

int count2 = 0;

while (count2 < 7){

  r.turnLeft();
  r.turnLeft();
  r.turnLeft();
  r.move();
  r.turnLeft();
  r.move();
  r.putBeeper();

  count2++;
}
 
int count3 = 0;

while (count3 < 8) {

r.turnLeft();
r.turnLeft();
r.move();
r.turnLeft();
r.move();
r.putBeeper();
r.turnLeft();
count3++;
}

r.putBeeper();

int count4 = 0;
while (count4 <4) {


r.turnLeft();
r.move();
r.turnLeft();
r.move();
r.putBeeper();
r.move();
r.turnLeft();
r.turnLeft();
r.turnLeft();
r.move();
r.putBeeper();
r.turnLeft();
r.turnLeft();
r.turnLeft(); 
count4++;
}
    }
  }
