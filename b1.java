package book;

public class b1 {
	    
	    int bookId;
	    String bookName;
	    String authorName;
	    double price;

	   
	    void setBookDetails(int id, String name, String author, double p) {
	        bookId = id;
	        bookName = name;
	        authorName = author;
	        price = p;
	    }

	   
	    void displayBookDetails() {
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Book Name: " + bookName);
	        System.out.println("Author Name: " + authorName);
	        System.out.println("Price: " + price);
	    }
	}


