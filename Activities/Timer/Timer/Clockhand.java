package Timer.Timer;
public class Clockhand {

    //variables
    private int value;
    private int limit;

    //store the variables
    public Clockhand(int limit){
        this.limit = limit; //stores the max value
        this.value = 0; //current value
    }
    
    public void advanced(){
        this.value++; //increases value by 1

        //if too big, reset to 0
        //Example with limit = 60:
        //value = 58 → advance → 59
        //value = 59 → advance → 0 (wraps around)
        //limit will be declared on another file since its a parameter

        if(this.value >= this.limit){
            this.value = 0;
        }
    }
        //why do we need this? because of encapsulation
        //value is marked private -    private int value;
        //This means only the ClockHand class itself can access it. Other classes (like ClockProgram or ClockTimer) can’t directly do hand.value.
        //getter / encapsulation
        public int value(){
            return this.value;
        }
   
        public String toString() {
        if (this.value < 10) {
            return "0" + this.value; // add leading zero
              //Makes output look like a real clock:
            // value = 3 → "03"
        }
        return "" + this.value; // normal number
    }

}
