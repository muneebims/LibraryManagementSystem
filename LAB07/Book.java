

public class Book extends LibraryItem{
    public Book(String title,String itemId){ 
        super(title,itemId);
    }
    public int getLoanperiodDays(){
        return 14;
    }
}
