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
    public void becomeBroken(){
        broken = true;
    }
    public void repair(){
        if (broken == true){
           broken = false;
           price = price/2;
        }
    }
    public void aging(){
        if (age < 10){
            age = age + 1;
        }else if (age >=10) {
            becomeBroken();
        }
    }
    public void reactOnHighDemand(){
        price = price*1.25;
    }
    public void setBroken(boolean isBroken){
        isBroken=broken;
    }
    public void increasePrice(double amount){
        price = price+amount;
    }
    public void changePower(int watt){
        if (watt > 0 ){
           this.watt = this.watt+watt;
            if (watt > 100) {
                price = price*1.05;
            }
        }else if(watt <0){
            this.watt = this.watt-watt;
            price = price/1.1;
        }

    }
    public double getPrice(){

        return price;
    }
    public boolean isInexpensive(){
        if(watt >=500 && price<80){
            return true;
        } else {
            return false;
        }
    }
    public double getPricePerWatt(){
        return price/watt;
    }
    public boolean increasePriceByPercentage(double percentage) {
        if (percentage < 0) {
            return false;
        }
        if (percentage > 0) {
            this.price = this.price * (1 + (percentage / 100));

            if (price > 100) {
                return true;
            }
        }
        return false;
    }
    public boolean repair2(){
        this.broken = false;
        if (this.broken ==false){
            return true;
        }
        return false;
    }
    public String getInfo(){
        int act = 2026-age;
        String m = "diese überzeugende Machine"+name+"wurde in"+act+"gebaut,ihre Leistung ist"+watt+"und kostet"+price;
        return m;
    }
}
