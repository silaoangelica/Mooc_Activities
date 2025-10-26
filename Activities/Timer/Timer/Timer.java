package Timer.Timer;
import java.time.Clock;

public class Timer {

    private Clockhand seconds;
    private Clockhand minutes;
    private Clockhand hours;

    //constructor
    public Timer(){
        this.seconds = new Clockhand(60);
        this.minutes = new Clockhand(60);
        this.hours = new Clockhand(24);
    }

    public void tick(){
        this.seconds.advanced();

       if(this.seconds.value() == 0){
            this.minutes.advanced();
       }

       if(this.minutes.value() == 0){
             this.hours.advanced();
       }
    }
    
     public String toString() {
        return this.hours + ":" + this.minutes + ":" + this.seconds;
    }
    
}
