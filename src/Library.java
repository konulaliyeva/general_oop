public class Library {
    private Book[] books;
    private int count;

    public Library(int libCapacity){
       books = new Book[libCapacity];
        count = 0;
    }

    public void addBook(Book book){
       if(count<books.length){
           books[count] = book;
           count++;
       }
    }
    public void showAvailableBooks(){
      for(int i=0; i<count; i++){
          if(books[i].getAvailableBooks()){
              System.out.println(books[i].title);
          }
      }
    }

}
