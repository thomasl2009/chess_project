import java.util.Scanner;

public class InputHandler
{
    public int[] createMove()
    {
        int[] moveData = new int[4];
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Which row is your piece: ");
        moveData[0] = keyboard.nextInt();
        keyboard.nextLine();
        System.out.print("Which column is your piece: ");
        moveData[1] = keyboard.nextInt();
        keyboard.nextLine();
        System.out.print("Move to which row: ");
        moveData[2] = keyboard.nextInt();
        keyboard.nextLine();
        System.out.print("Move to which column: ");
        moveData[3] = keyboard.nextInt();
        keyboard.nextLine();
        return moveData;
    }
}

//THE PLAN FOR WHEN I WILL IMPLEMENT MOUSE CLICKING IS TO CREATE A JFRAME THAT IMPLEMENTS
//A MOUSE LISTENER WHICH CAN SELECT TWO SQUARES. THE FIRST WILL BE THE
//STARTING SQUARE, THE SECOND THE FINAL SQUARE. 
//THERE WILL BE A SUBMIT BUTTON THAT SUBMITS THE MOVE
//WHICH THEN CAN GET SENT, JUST AS THIS ONE RETURNS moveDATA the OTHER
//CAN RECIEVE THE 2 CORRDINATES THROUGH CLICKING LIKE THAT.