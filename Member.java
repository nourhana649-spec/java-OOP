import java.util.*;

public class Member {
    private String memberId;
    private String name;
    private int maxAllowed;
    private List<LibraryItem> borrowedItems = new ArrayList<>();

    public Member(String memberId,String name,int maxAllowed){
        this.memberId = memberId;
        setName(name);
        setMaxAllowed(maxAllowed);
    }

    public String getMemberId(){ return memberId; }

    public void setName(String name){
        if(name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }

    public void setMaxAllowed(int maxAllowed){
        if(maxAllowed <= 0)
            throw new IllegalArgumentException("Must be positive");
        this.maxAllowed = maxAllowed;
    }

    public boolean canBorrowMore(){
        return borrowedItems.size() < maxAllowed;
    }

    public int getBorrowedCount(){
        return borrowedItems.size();
    }

    public void addBorrowedItem(LibraryItem item){ borrowedItems.add(item); }
    public void removeBorrowedItem(LibraryItem item){ borrowedItems.remove(item); }
    public boolean hasItem(LibraryItem item){ return borrowedItems.contains(item); }
}