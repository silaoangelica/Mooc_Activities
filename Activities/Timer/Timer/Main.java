package Timer.Timer;
public class Main {
    public static void main(String[] args) throws Exception {
     
        Timer timer = new Timer();

        while (true) {
            System.out.println(timer);
            Thread.sleep(100); // wait 100ms
            timer.tick();      // advance time
        }
    }
}
