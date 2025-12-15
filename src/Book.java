public class Book {
    public String title;
    public String author;
    public int year;
    private boolean available;
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }
    public boolean getAvailableBooks(){
       return available;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }
    public void borrow(){
    if(available){
      available = false;
        System.out.println("Book has been borrowed");
    };
    }
    public void returnBook(){
        if(!available){
            available = true;
            System.out.println("Book has been returned");
        }


    }
}
