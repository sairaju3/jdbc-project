package libraryManagementSystem;

import java.util.Scanner;

public class MainApp 
{
	 public static void main(String[] args) 
	 {
		 Scanner sc = new Scanner(System.in);
		 LibraryDAO dao = new LibraryDAO();
		
		 while(true)
		 {
			 System.out.println("Enter Choice");
			 System.out.println("1.AddBook");
			 System.out.println("2.View");
			 System.out.println("3.Search Book");
			 System.out.println("4.Update");
			 System.out.println("5.Delete Book");
			 System.out.println("6.Exit");
			 int choice=sc.nextInt();
			 
			switch (choice) {
			case 1: {
				
				System.out.println("Enter Book id");
				int bookId=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter Book Title");
				String bkTitle=sc.nextLine();
				System.out.println("Enter Book Name");
				String bkName=sc.nextLine();
				System.out.println("Enter Auther Name");
				String author=sc.nextLine();
				System.out.println("Enter Publisher");
				String pub=sc.nextLine();
				System.out.println("Enter Book Number");
				int bkNumber=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter pub date");
				String pubDate=sc.nextLine();
			
				dao.addBook(new Book(bookId,bkTitle,bkName,author,pub,bkNumber,pubDate));
			}break;
			
			case 2: {
				dao.viewBook();
				
			}break;
			
			case 3: {
				
				dao.searchBook(sc.nextInt());
			}break;
			
			case 4: {
				System.out.println("Update Book details");
				
				sc.nextLine();
				System.out.println("Enter Book Title");
				String bkTitle=sc.nextLine();
				System.out.println("Enter Book Name");
				String bkName=sc.nextLine();
				System.out.println("Enter Auther Name");
				String author=sc.nextLine();
				System.out.println("Enter Publisher");
				String pub=sc.nextLine();
				System.out.println("Enter Book Number");
				int bkNumber=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter pub date");
				String pubDate=sc.nextLine();
				System.out.println("Enter Book id");
				int bookId=sc.nextInt();
				dao.updateBook(new Book(bookId,bkTitle,bkName,author,pub,bkNumber,pubDate));
			}break;
			
			case 5: {
				dao.deleteBook(sc.nextInt());
				
			}break;
			
			case 6: {
				System.exit(0);
				
			}break;
			
			default:
				throw new IllegalArgumentException("Enter Valid Choice : ");
			}
		 } 
	}
}
