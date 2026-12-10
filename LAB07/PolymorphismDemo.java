import java.util.List;

public class PolymorphismDemo {
        public static void main(String[] args) {
        List<LibraryItem> Catalogue = List.of(
            new Book("Lord of the Mysteries","B-001"),
            new DVD("ARK","D-001"),
            new Magazine("NewYork Times","N-001")
        );

        for (LibraryItem item : Catalogue){
            System.out.println(item+": loan Period = "+item.getLoanperiodDays()+" days");
            // System.out.println(item);
        }


        // LibraryItem newCataglogue= new LibraryItem("untypred item","X00") ;


        }



    }
