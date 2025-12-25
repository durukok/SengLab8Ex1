public class Dessert extends Food{
    private boolean containSugar;
    public Dessert(String name,double price,boolean containSugar){
        super(name,price);
        this.containSugar=containSugar;
    }
    @Override
    public void describe(){
        System.out.println("This is a food:"+getInfo());
        if(containSugar){
            System.out.println("(contain sugar)");
        }else{
            System.out.println("(not contain sugar)");
        }
    }
}
