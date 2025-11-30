import javax.swing.plaf.synth.SynthOptionPaneUI;
import javax.xml.transform.SourceLocator;
import java.nio.file.FileSystemNotFoundException;
import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] arg){

        Book book1=new Book("Harry Potter",1000);

        Book book2=book1;

        book2.AddPage(50);

        System.out.print("book1 :"  );
        book1.PrintBook();
        System.out.print("book2 (copy) ");
        book2.PrintBook();


        Book book3=new Book("Harry Potter" , 1050);
        book3.PrintBook();
        if(book1==book3){
            System.out.println("book1 and book3 same object. ");
        }else {
            System.out.println("book 1 and book3 different object.  ");}
        if(book1.Page==book3.Page){
            System.out.println("Book 1 and Book 3 equals page numbers.");

        }else{
            System.out.println("Book1 and Book3 not equals page numbers. ");

        }// they page numbers are equal because its about page numbers but these books ıs not same because ın my opınıon they are not saved in same place
    }
}
