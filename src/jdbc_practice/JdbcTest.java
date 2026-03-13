package jdbc_practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shop_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String user = "root";
        String password ="Zxcvbnm";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("呼叫MySQL仓库");
             Connection conn =DriverManager.getConnection(url,user,password);
            System.out.println("连接成功！");
            Product testProduct = new Product(6, "外星人电脑", 15000.0);

            System.out.println("准备执行进货");
            saveToDatabase(testProduct,conn);
            getAllProducts(conn);
            updateProduct(conn,6,10000.0);
            getAllProducts(conn);
            deleteProduct(conn,6);
            getAllProducts(conn);
            conn.close();
        }catch(Exception e){
            e.printStackTrace();
        }
     


           

           
       
    }
    public static void saveToDatabase(Product p,Connection conn){
        try{
            String sql ="insert into product VALUES(?,?,?)";
            java.sql.PreparedStatement  pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1,p.getId());
            pstmt.setString(2,p.getName());
            pstmt.setDouble(3,p.getPrice());

            System.out.println("执行SQL语句");

            pstmt.executeUpdate();
            System.out.println("成功上架"+p.getName());

        }catch(SQLException e ){
            if(e.getErrorCode() == 1062){
                System.out.println(p.getId()+"商品已存在！");
            }else{
                System.out.println("上架失败！");
               
            }
        }

    }
    
    public static void getAllProducts(Connection conn){
        try{
            String sql = "select * from product ";
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
            java.sql.ResultSet rs = pstmt.executeQuery();
            java.util.ArrayList<Product> products = new java.util.ArrayList<>();

            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                products.add(new Product(id,name,price));
            }
            System.out.println("获取所有商品");
            for(Product product : products){
                System.out.println(product.getId()+" "+product.getName()+" "+product.getPrice());
            }
          rs.close();
          pstmt.close();

        }catch(SQLException e){
            System.out.println("查询失败");
            e.printStackTrace();
        }
       
        
    }
    public static void updateProduct(Connection conn,int targetId,double newPrice){
        try{
            String sql = "update product set price = ? where id = ?";
            java.sql.PreparedStatement pstpmt = conn.prepareStatement(sql);
            pstpmt.setDouble(1,newPrice);
            pstpmt.setInt(2,targetId);
            System.out.println("执行SQL语句");
            int row=pstpmt.executeUpdate();
            if(row>0){
                System.out.println("更新成功");
            }else{
                System.out.println("更新失败");
            }
            pstpmt.close();
        }catch(SQLException e){
            System.out.println("更新失败");
            e.printStackTrace();
        }
    }
    public static void deleteProduct(Connection conn,int targetId){
        try{
            String sql = "delete from product where id = ?";
            java.sql.PreparedStatement pstpmt = conn.prepareStatement(sql);
            pstpmt.setInt(1,targetId);
            System.out.println("执行SQL语句");
           int row = pstpmt.executeUpdate();    
           if(row>0){
            System.out.println("删除成功");
           }else{
            System.out.println("删除失败");
           }
           pstpmt.close();
        }catch(SQLException e){
            System.out.println("删除失败");
            e.printStackTrace();
        }
    }
}
