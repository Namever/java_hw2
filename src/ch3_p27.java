public class ch3_p27
{
    public static void main(String[] args) 
    {
    	Car_p27 car1 = new Car_p27();
    	car1.show();

    	Car_p27 car2 = new Car_p27(1234, 25.0);
    	car2.show();
    }
}

class Car_p27 {
    private int num;
    private double gas;

    public Car_p27() {
        num = 0;
        gas = 0.0;
        System.out.println("生產了車子");
    }

    public Car_p27(int n, double g) {
        num = n;
        gas = g;
        System.out.println("生產了車號為" + num + "，汽油量為" + gas + "的車子");
    }

    public void show() {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
    }
}