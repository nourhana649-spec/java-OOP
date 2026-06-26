import java.util.*;

public class Library {
    private Map<String, LibraryItem> catalog = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private Set<String> borrowedIds = new HashSet<>();

    public void addItem(LibraryItem item){ catalog.put(item.getId(), item); }
    public void addMember(Member m){ members.put(m.getMemberId(), m); }

    public void borrowItem(String memberId,String itemId) throws LibraryException{
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if(member == null) throw new LibraryException("Member not found");
        if(item == null) throw new LibraryException("Item not found");
        if(item.isBorrowed()) throw new LibraryException("Item already out");
        if(!member.canBorrowMore()) throw new LibraryException("Borrowing limit exceeded");

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId,String itemId) throws LibraryException{
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if(member == null || item == null)
            throw new LibraryException("Invalid member or item");

        if(!member.hasItem(item))
            throw new LibraryException("Member did not borrow this item");

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);
    }

    public void listCatalog(){
        for(LibraryItem item : catalog.values())
            item.displayInfo();
    }

    public void printReport(){
        Map<String,Integer> types = new HashMap<>();
        for(LibraryItem item : catalog.values()){
            types.put(item.getType(), types.getOrDefault(item.getType(),0)+1);
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items : " + catalog.size());
        System.out.println("Currently out : " + borrowedIds.size());
        System.out.println("Borrowed ids : " + borrowedIds);
        System.out.println("Items by type : " + types);
        System.out.println("Total created : " + LibraryItem.totalItemsCreated);
        System.out.println("----------------------------");
    }
}