public class Food {
    protected String name;
    protected double price;
    public Food(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getInfo(){
        return "Name: " + name + ", Price: " + price;
    }
    public void describe(){
        System.out.println("This is a food:"+getInfo());
    }




}
