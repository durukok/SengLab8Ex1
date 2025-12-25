public class Drink extends Food{
    private boolean cold;
    public Drink(String name,double price,boolean cold){
        super(name,price);
        this.cold = cold;
    }
    @Override
    public void describe(){
        System.out.println("This is a food: "+getInfo());
        if(cold){
            System.out.println("This is a cold drink");
        }else{
            System.out.println("This is not a cold drink");
        }
    }

}
