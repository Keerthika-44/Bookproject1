package book;

public class b2 extends b1 {
	 public static void main(String[] args) {

	        b1 b = new b1();
	        b1 b3=new b1();

	        b.setBookDetails(101, "Java Programming", "James Gosling", 500);

	        b.displayBookDetails();
	        b3.setBookDetails(102, "python", "Guido van Rossum", 200);
	        b3.displayBookDetails();
	}
}


