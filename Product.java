public class Product{
     private String name;
    private int stock;
    public Product(String n,int s ){
        name=n;
        stock=s;
    }
    public String getName(){
        return name;
    }
    public int getStock(){
        return stock;
    }
    public String setName(String n){
        name=n;
        return name;

    }public int setStock(int s){

        stock=s;
        return stock;
    }
    public void buyone(){
        if(stock>0){
            stock-=1;
        }else{
            System.out.println("Out of stock!");

        }
    }public void printInfo(){
        System.out.println("Name of product: " + name);
        System.out.println("Stock of product: " + stock);
    }

}