package service;

import dto.Product;

import java.util.ArrayList;

public class ProductService {
    public static String FILE_NAME;
    public ArrayList<Product> productList = new ArrayList<>();
    private int nextNo = 0;

    public String loadFromFile(){
        return null;
    }

    public boolean saveToFile(){
        return false;
    }

    public int addProduct(Product product){
        nextNo++;
        product.setNo(nextNo);
        productList.add(product);
        return product.getNo();
    }

    public ArrayList<Product> getAllProducts(){
        return productList;
    }

    public ArrayList<Product> searchProducts(String name){
        ArrayList<Product> findProduct = new ArrayList<>();
        for (Product product : productList) {
            if(product.getTitle().contains(name)){
                findProduct.add(product);
            }
        }
        return findProduct;
    }

    public boolean deleteProduct(int id){
        boolean deleteProduct = false;
        Product targetProduct = null;

        for (Product product : productList) {
            if(product.getNo() == id){
                targetProduct =  product;
            }
        }

        if(targetProduct != null){
            productList.remove(targetProduct);
            deleteProduct = true;
        }

        return deleteProduct;
    }

    public Product sell(int id, int quantity){
        return null;
    }

    public void addTestData(){};

}
