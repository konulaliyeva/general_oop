public class ShoppingCart {
    CartItem[] items;
    private int count;

    ShoppingCart(int maxQuantity) {
        items = new CartItem[maxQuantity];
        count =0;

    }

    void addItem(Product product, int quantity) {
        if(count <items.length){
            items[count] = new CartItem(product, quantity);
            count++;
        }
        else System.out.println("Cannot be added more items");
    }
    void removeItem(CartItem item) {
        if(count> 0){
            items[count] = null;
            count--;
        }
        else System.out.println("No item found to be removed");
    }
    public int getTotalPrice() {
    int total = 0;
    for(int i=0;i<count;i++){
        total += items[i].getPrice();
    }
    return total;
    }

    void showCart(){
        for(int i=0;i<count;i++){
            System.out.println(items[i].product.name + "with a price of " + items[i].getPrice());
        }
    }
}
