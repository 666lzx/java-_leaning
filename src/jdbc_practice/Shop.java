package jdbc_practice;
import java.util.ArrayList;
public class Shop {
    public static void main(String[] args) {
        Product myphone = new Product(1,"iphone",4999.0);
        Product mymac = new Product(2,"mac",9999.0);
        ArrayList<Product> products = new ArrayList<>();
        double totalPrice = 0;
        myphone.setPrice(200);
        products.add(myphone);
        products.add(mymac);
        for(Product product :products)
           totalPrice += product.getPrice();
        System.out.println("总价为："+totalPrice);
    }
}
