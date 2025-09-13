
/**
 * Write a description of class DiceGame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DiceGame
{
    private Dice dice1;
    private Dice dice2;
    private Dice dice3;
    private DiceGraphic diceGraph1;
    private DiceGraphic diceGraph2;
    private DiceGraphic diceGraph3;
    public DiceGame(){
        dice1 = new Dice();
        dice2 = new Dice();
        dice3 = new Dice();
        diceGraph1 = new DiceGraphic();
        diceGraph2 = new DiceGraphic();
        diceGraph3 = new DiceGraphic();
        diceGraph1.moveTo(100, 100);
        diceGraph2.moveTo(250, 100);
        diceGraph3.moveTo(400, 100);
        throwAllDice();
    }
    public void throwAllDice(){
        diceGraph1.setNumber(dice1.throwDice());
        diceGraph2.setNumber(dice2.throwDice());
        diceGraph3.setNumber(dice3.throwDice());
        hasWon();
    }
    
    public boolean areEquals(){
        return (dice2.getValue() == dice1.getValue())&&(dice1.getValue() == dice3.getValue());
    }
    public int getTotal(){
        return dice1.getValue() + dice2.getValue() +dice3.getValue();
    }
    public boolean hasWon(){
        if(getTotal() > 4 && areEquals()){
            System.out.println("El jugador ha ganado con las siguientes caras: ");
            System.out.println(dice1);
            System.out.println(dice2);
            System.out.println(dice3);
            return true;
        }
        System.out.println("El jugador no ha ganado :c");
        System.out.println(dice1);
        System.out.println(dice2);
        System.out.println(dice3);
        return false;
        
    }
}
