public class Main {
    public static void main(String[] args) {
//        Book book = new Book("Nagillar alemi", "Celil Mememmedquluzade", 1973);
//        Book book2 = new Book("Nagillar alemi2", "Celil Mememmedquluzade", 1973);
//        book.borrow();
//        book.returnBook();
//        Library lb = new Library(10);
//        lb.addBook(book);
//        lb.addBook(book2);
//
//        Animal lion = new Lion();
//        Animal monkey = new Monkey();
//        Animal elephant = new Elephant();
//
//        lion.makeSound();
//        monkey.makeSound();
//        elephant.makeSound();
//        Product protein = new Product("Whey Gold Standard", 185);
//        CartItem cartItem = new CartItem(protein, 1);
//        ShoppingCart basket= new ShoppingCart(10);
//        basket.addItem(protein, 1);
//        System.out.println("Total Price: $" + basket.getTotalPrice());
//        basket.showCart();
BankAccount acc1 =new CheckingAccount(500);
BankAccount acc2 =new SavingAccount(500);
acc1.setBalance(500);
acc2.setBalance(1000);
acc1.deposit(500);
acc1.withdraw(500);
acc2.withdraw(500);
BankAccount[] accounts = {acc1, acc2};
for(BankAccount a : accounts){
    System.out.println("Every bank acc info: " + a.getBalance());
}
Student graduate= new GraduateStudent("Ali", 87.5, 5);
Student undergraduate = new UndergraduateStudent("Vali", 90);
        System.out.println(undergraduate.getFinalGrade());
    }

}
