public class ch3_p26
{
    public static void main(String[] args) 
    {
    	Car_p26 car1 = new Car_p26();
    	car1.show();
    }
}

class Car_p26 {
    private int num;
    private double gas;

    public Car_p26() {
        num = 0;
        gas = 0.0;
        System.out.println("生產了車子");
    }

    public void show() {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
    }
}