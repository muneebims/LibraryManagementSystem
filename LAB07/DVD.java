public class DVD extends LibraryItem{
    public DVD(String title,String itemId){
        super(title,itemId);
    }
    public int getLoanperiodDays(){
        return 7;
    }
}
