public class Book{
    String Title;
    int Page;
  public  Book (String t, int p){
      Title=t;
     Page=p;
  }  public void  AddPage(int number){
      Page+=number;

    }public void PrintBook(){
      System.out.println("Tittle: " + Title +" Page: " + Page );

    }

}
