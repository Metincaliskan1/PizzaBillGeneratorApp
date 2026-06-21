public class Pizza implements Extras {
    private boolean isVeggie;
    private int bill;
    public Pizza(boolean isVeggie){
        this.isVeggie=isVeggie;
        if (getVeggie()){
             this.bill+=300;
        }else{
            this.bill+=400;
        }
    }

    public int getBill() {
        return bill;
    }

    public void setBill(int bill) {
        this.bill = bill;
    }

    public void  addExtraCheese(){
        setBill(getBill()+100);
    }
    public void addExtraToppings(){
        setBill(getBill()+100);
    }
    public void takeAway(){
       setBill(getBill()+20);
    }

    public boolean getVeggie(){
        return this.isVeggie;
    }

}
