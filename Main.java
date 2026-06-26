import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while(true){
            try{
                System.out.println("\n===== Library Lending System =====");
                System.out.println("1. Add Item");
                System.out.println("2. Add Member");
                System.out.println("3. Borrow Item");
                System.out.println("4. Return Item");
                System.out.println("5. List Catalog");
                System.out.println("6. Report");
                System.out.println("7. Exit");

                int choice = Integer.parseInt(sc.nextLine());

                switch(choice){
                    case 1:
                        System.out.println("1.Book 2.Magazine 3.DVD");
                        int type = Integer.parseInt(sc.nextLine());
                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        if(type==1){
                            System.out.print("Author: ");
                            String author=sc.nextLine();
                            System.out.print("Pages: ");
                            int pages=Integer.parseInt(sc.nextLine());
                            library.addItem(new Book(title,author,pages));
                        }else if(type==2){
                            System.out.print("Issue Number: ");
                            int issue=Integer.parseInt(sc.nextLine());
                            library.addItem(new Magazine(title,issue));
                        }else if(type==3){
                            System.out.print("Runtime Minutes: ");
                            int runtime=Integer.parseInt(sc.nextLine());
                            library.addItem(new DVD(title,runtime));
                        }
                        break;

                    case 2:
                        System.out.print("Member ID: ");
                        String id=sc.nextLine();
                        System.out.print("Name: ");
                        String name=sc.nextLine();
                        System.out.print("Max Allowed: ");
                        int max=Integer.parseInt(sc.nextLine());
                        library.addMember(new Member(id,name,max));
                        break;

                    case 3:
                        System.out.print("Member ID: ");
                        String m=sc.nextLine();
                        System.out.print("Item ID: ");
                        String i=sc.nextLine();
                        library.borrowItem(m,i);
                        System.out.println("Borrowed successfully.");
                        break;

                    case 4:
                        System.out.print("Member ID: ");
                        m=sc.nextLine();
                        System.out.print("Item ID: ");
                        i=sc.nextLine();
                        library.returnItem(m,i);
                        System.out.println("Returned successfully.");
                        break;

                    case 5:
                        library.listCatalog();
                        break;

                    case 6:
                        library.printReport();
                        break;

                    case 7:
                        System.out.println("Goodbye!");
                        return;
                }
            }catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}