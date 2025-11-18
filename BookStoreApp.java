package lab.com;

import java.util.Scanner;

class Book{
    private String titleBook;
    private String author;
    private double price;

    public Book(String titleBook, String author, double price){
         setTitleBook(titleBook);
         setAuthor(author);
         setPrice(price);
    }
    public Book(){
        this.titleBook="Unknown Title";
        this.author="Unknown Author";
        this.price=100.0;
    }
    
    public String getTitleBook(){
        return titleBook;
    }

    public void setAuthor(String author){
        if((author.isEmpty())){
            author="Unknown known";
            System.out.println("Invalid Author! Setting author = 'Unknown Author'.\n");
        }
        else 
        this.author=author;
    }
    public void setTitleBook(String titleBook){
        if((titleBook.isEmpty())){
            titleBook="Unknown known";
            System.out.println("Invalid Title! Setting title = 'Unknown Title'.\n");
        }
        else    
        this.titleBook=titleBook;
    }
    public String getAuthor(){
        return author;
    }
    public void setPrice(double price){
        if(price>0)
        this.price=price;
        else
        System.out.println("Invalid Price! Setting price = "+100+".\n");
    }
    public double getPrice(){
        return price;
    }

    public String showBookInfo(){
        System.out.println("--- Book Information ---");
        return "Title  : "+titleBook+"\nAuthor : "+author+"\nPrice  : "+price;
    }
}

 public class BookStoreApp{
    public static void main(String[] args){
        Book book=new Book();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter book title: ");
        book.setTitleBook(sc.nextLine());
        System.out.println("Enter book author: ");
        book.setAuthor(sc.nextLine());
        System.out.println("Enter book price: ");
        book.setPrice(Double.parseDouble(sc.nextLine()));
        System.out.println(book.showBookInfo());
        sc.close();
    }
}
