package practice_progrmas;
public class Main {
    public static void main(String[] args) {

        Car c = new Car();

        c.name = "BMW";
        c.color = "Black";

        System.out.println(c.name);
        System.out.println(c.color);

        c.driving();
    }
}