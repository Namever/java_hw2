public class ch3_p31
{
    public static void main(String[] args) 
    {
    	Car_p31.showSum();

    	Car_p31 car1 = new Car_p31();
    	car1.setCar(1234, 20.5);

    	Car_p31.showSum();

    	Car_p31 car2 = new Car_p31();
    	car2.setCar(4567, 30.5);
    }
}

class Car_p31 {
    public static int sum = 0;   // 類別變數

    private int num;
    private double gas;

    public Car_p31() {
        num = 0;
        gas = 0.0;
        sum++;
        System.out.println("生產了車子");
    }

    public void setCar(int n, double g) {
        num = n;
        gas = g;
        System.out.println("將車號設為" + num + "，汽油量設為" + gas);
    }

    public static void showSum() {    // 類別方法
        System.out.println("車子總共有" + sum + "台");
    }

    public void show() {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
    }
}