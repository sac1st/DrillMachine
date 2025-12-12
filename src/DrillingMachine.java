public class DrillingMachine {
    private int watt;
    private int age;
    private String name;
    private double price;
    private boolean broken;
    public DrillingMachine(String name) {
        this.watt = (int)(Math.random()*1200+800 );
        this.age = (int)(Math.random()*10 );
        this.name = name;
        this.price = (int)(Math.random()*500 );
        this.broken = false;
    }


}
