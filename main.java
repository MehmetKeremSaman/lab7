import java.util.Scanner;
public class main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("How many kind of product ?");
        Product [] product=new Product[sc.nextInt()];
        for(int i=0;i< product.length;i++){
            System.out.println("Enter the " + (i+1) + ". product.");
            System.out.println("Name: ");
            String name=sc.next();
            System.out.println("Stock: ");
            int stock=sc.nextInt();
            product[i]=new Product(name,stock);


        }
        System.out.println("Your products are saved in system.");

        while (true)  {
            System.out.println("Enter the product name you want to buy: ");
            System.out.println("İf you want exit enter Q");
            String answer=sc.next();
            if(answer.equalsIgnoreCase("Q")) {
                System.out.println("Exit...");
                break;
            }boolean  finding=false;
            for(int i=0;i<product.length;i++){
                if(product[i].getName().equalsIgnoreCase(answer)){
                    product[i].buyone();
                    finding=true;
                    break;

                }

            } if(finding==false){
                System.out.println("System can't find the " + answer);
            }

        }
        System.out.println("Last product sititution:");
        for(int i=0;i< product.length;i++){
            System.out.println("Product name: " + product[i].getName() + "Stock: " + product[i].getStock());
        }
    }
}
