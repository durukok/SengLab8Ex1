public class MainDish extends Food{
    private boolean spicy;
    public MainDish(String name, int price, boolean spicy) {
        super(name,price);
        this.spicy = spicy;
    }
    @Override
    public void describe(){
        System.out.println("This is a food:"+getInfo());
        if(spicy){
            System.out.println("(spicy)");
        }else{
            System.out.println("(not spicy)");
        }
    }

}
