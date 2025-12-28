package Sample1;
import java.util.*;
  class Book{
	int id;
	String title;
	String author;
	boolean Isissued;
	Book(int id,String title,String author){
		this.id=id;
		this.title=title;
		this.author=author;
		this.Isissued=false;
	}
  }
	class Library1{
	ArrayList<Book>books=new ArrayList<>();
	void addbook(int id,String title,String author) {
		books.add(new Book(id,title,author));
		System.out.println("Book is successfully added.\n");
	}
	void displaybooks() {
		if(books.isEmpty()){
			System.out.println("No books available in the library.\n");
			return;
		}
		System.out.println("ID/TITLE/AUTHOR/STATUS");
		for(Book b:books) {
			System.out.println(b.id+" "+b.title+" "+b.author+" "+(b.Isissued?"Issued":"Available"));
		}
		System.out.println();
	}
	void issuebook(int id) {
		for(Book b:books) {
			if(b.id==id) {
			if(!b.Isissued) {
				b.Isissued=true;
				System.out.println("Book Issued Successfully.\n");
			}
			else {
				System.out.println("Book is Already issued.\n");
			}
			return;
		}
	}
		System.out.println("Book not found.\n");
	
	}
	void returnbook(int id) {
		for(Book b:books) {
			if(b.id==id) {
				if(b.Isissued) {
					b.Isissued=false;
					System.out.println("Book returned Successfully.");
				}
				else {
					System.out.println("Book was not issued.\n");
				}
				return;
			}
		}
		System.out.println("Book not found.\n");
	}

	}
public class Library {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Library1 lib = new Library1();
		while(true){
			System.out.println("--------Library Management System-----------");
			System.out.println("1.Add books.");
			System.out.println("2.Display Books.");
			System.out.println("3.Issue Book.");
			System.out.println("4.Return book.");
			System.out.println("5.Exit.");
			System.out.println("Enter your choice:");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter Book id:");
				int id=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter title name:");
				String title=sc.nextLine();
				System.out.println("Enter author name:");
				String author=sc.nextLine();
				lib.addbook(id,title,author);
				break;
			case 2:
				lib.displaybooks();
				break;
			case 3:
				System.out.println("Enter Book id to issued:");
				int issueId=sc.nextInt();
				lib.issuebook(issueId);
			    break;
			case 4:
				System.out.println("Enter Book id to return.");
				int returnId=sc.nextInt();
				lib.returnbook(returnId);
				break;
			case 5:
				System.out.println("Thanks for using  our Library Management System!");
				break;
				default:
					System.out.println("Invalid Choice.Please try Again later.\n");
				
			}
			
		}
	}
	
	}
  
