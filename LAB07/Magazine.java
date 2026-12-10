public class Magazine extends LibraryItem{
    public Magazine(String title,String itemId){
        super(title,itemId);
    }
    public int getLoanperiodDays(){
        return 3;
    }
}
