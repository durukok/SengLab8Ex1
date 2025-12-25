public class Main {
    public static void main(String[] args) {
        MainDish maindish=new MainDish("Çökertme",400,true);
        Dessert dessert=new Dessert("Ekler",250,true);
        Drink drink=new Drink("Ayran",50,true);
        maindish.describe();
        dessert.describe();
        drink.describe();

    }
}