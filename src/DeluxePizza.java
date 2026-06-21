public class DeluxePizza extends Pizza implements Extras{

    public DeluxePizza(boolean isVeggie){
        super(isVeggie);
        super.addExtraCheese();
        super.addExtraToppings();
    }
    public void  addExtraCheese(){
        setBill(getBill());
    }
    public void addExtraToppings(){
         setBill(getBill());
    }



}
