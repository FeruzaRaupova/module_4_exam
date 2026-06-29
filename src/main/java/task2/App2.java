package task2;

public class App2 {
    public static void main(String[] args) {


        Restaurant restaurant = new Restaurant();
        String[] cookArray = {"Palov","Somsa","Norin", "Shashlik", "Qozon kabob"};
        for (int i = 0; i < cookArray.length ; i++) {
            int index = i;
            new Thread( () -> {
                restaurant.producer(cookArray[index]);
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }
        for (int i = 0; i < cookArray.length ; i++) {
            int index = i;
            new Thread(()->{
                restaurant.consumer();
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }
    }
}
