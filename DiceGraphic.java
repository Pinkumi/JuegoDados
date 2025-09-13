
/**
 * Write a description of class DiceGraphic here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DiceGraphic
{
    private Circle circle1;
    private Circle circle2;
    private Circle circle3;
    private Circle circle4;
    private Circle circle5;
    private Circle circle6;
    private Circle circle7;
    private Square diceFace;
    private Square diceBackground;
    private int faceSize;
    private int circleSize;
    private int xPosition, yPosition;
    public DiceGraphic(){
        circle1 = new Circle();
        circle2 = new Circle();
        circle3 = new Circle();
        circle4 = new Circle();
        circle5 = new Circle();
        circle6 = new Circle();
        circle7 = new Circle();
        faceSize = 100;
        circleSize = 20;
        circle1.changeColor("black");
        circle2.changeColor("black");
        circle3.changeColor("black");
        circle4.changeColor("black");
        circle5.changeColor("black");
        circle6.changeColor("black");
        circle7.changeColor("black");
        circle1.changeSize(circleSize);
        circle2.changeSize(circleSize);
        circle3.changeSize(circleSize);
        circle4.changeSize(circleSize);
        circle5.changeSize(circleSize);
        circle6.changeSize(circleSize);
        circle7.changeSize(circleSize);
        diceFace = new Square();
        diceBackground = new Square();
        diceFace.changeColor("white");
        diceBackground.changeColor("black");
        xPosition = 100;
        yPosition = 100;
        
    }
    public void moveTo(int xPos, int yPos){
        hide();
        xPosition = xPos;
        yPosition = yPos;
        drawFace();
    }
    public void drawFace(){
        diceFace.changeSize(faceSize);
        diceBackground.changeSize(faceSize+10);
        diceFace.moveTo(xPosition,yPosition);
        diceBackground.moveTo(xPosition-5,yPosition-5);
        int delta = (faceSize/4);
        
        circle1.moveTo(delta+xPosition-circleSize/2 , delta+yPosition-circleSize/2);
        circle2.moveTo(delta+xPosition-circleSize/2 , 2*delta+yPosition-circleSize/2);
        circle3.moveTo(delta+xPosition-circleSize/2 , 3*delta+yPosition-circleSize/2);
        circle4.moveTo(2*delta+xPosition-circleSize/2 , 2*delta+yPosition-circleSize/2);
        circle5.moveTo(3*delta+xPosition-circleSize/2 , delta+yPosition-circleSize/2);
        circle6.moveTo(3*delta+xPosition-circleSize/2 , 2*delta+yPosition-circleSize/2);
        circle7.moveTo(3*delta+xPosition-circleSize/2 , 3*delta+yPosition-circleSize/2);
        makeVisible();
    }
    public void makeVisible(){
        diceBackground.makeVisible();
        diceFace.makeVisible();
        circle1.makeVisible();
        circle2.makeVisible();
        circle3.makeVisible();
        circle4.makeVisible();
        circle5.makeVisible();
        circle7.makeVisible();
        circle6.makeVisible();

    }
    public void hide(){
        diceBackground.makeInvisible();
        diceFace.makeInvisible();
        circle1.makeInvisible();
        circle2.makeInvisible();
        circle3.makeInvisible();
        circle4.makeInvisible();
        circle5.makeInvisible();
        circle7.makeInvisible();
        circle6.makeInvisible();
    }
    public void setNumber(int n){
        hide();
        diceBackground.makeVisible();
        diceFace.makeVisible();
        switch(n){
            case 1:
                circle4.makeVisible();
                break;

            case 2:
                circle1.makeVisible();
                circle7.makeVisible();
                break;
            case 3:
                circle1.makeVisible();
                circle4.makeVisible();
                circle7.makeVisible();
                break;
            case 4:
                circle1.makeVisible();
                circle3.makeVisible();
                circle5.makeVisible();
                circle7.makeVisible();
                break;
            case 5:
                circle1.makeVisible();
                circle3.makeVisible();
                circle4.makeVisible();
                circle5.makeVisible();
                circle7.makeVisible();
                break;
            case 6:
                circle1.makeVisible();
                circle2.makeVisible();
                circle3.makeVisible();
                circle5.makeVisible();
                circle7.makeVisible();
                circle6.makeVisible();
                break;
            default:
                
        }
    }

}