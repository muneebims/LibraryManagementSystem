public abstract class LibraryItem{
    protected final String title;
    protected final String itemId;

    protected LibraryItem(String title, String itemId){
        this.title=title;
        this.itemId=itemId;
    }

    public abstract int getLoanperiodDays();
    public String toString(){
        return title+" ("+itemId+")";
    }

}

