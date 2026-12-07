package ui;

import dto.*;
import service.ProductService;

import java.util.ArrayList;
import java.util.Scanner;

public class BookStoreMain {
    Scanner sc = new Scanner(System.in);
    ProductService productService = new ProductService();

    public static void main(String[] args) {
        BookStoreMain bookStoreMain = new BookStoreMain();
        bookStoreMain.run();
    }

    public void run() {
        printMenu();
    }

    public void printMenu() {

        while (true) {
            System.out.println("===== 메 뉴 =====");
            System.out.println("1. 상품 등록");
            System.out.println("2. 상품 조회");
            System.out.println("3. 상품 검색");
            System.out.println("4. 상품 삭제");
            System.out.println("5. 상품 판매");
            System.out.println("0. 메뉴 종료");
            System.out.println("=================");
            System.out.print("선택 : ");
            int selectMenu = Integer.parseInt(sc.nextLine());

            switch (selectMenu) {
                case 1:
                    registerProduct();
                    break;
                case 2:
                    showAllProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    break;
                case 0:
                    return;
            }
        }
    }

    public int readInt() {
        return 0;
    }

    public void registerProduct() {
        System.out.println("===== 등 록 메 뉴 =====");
        System.out.print("1. 등록 타입 [1:BOOK, 2:ALBUM, 3:EBOOK] : ");
        int type = Integer.parseInt(sc.nextLine());
        System.out.print("2. 제목 : ");
        String title = sc.nextLine();
        System.out.print("3. 저자 : ");
        String author = sc.nextLine();
        System.out.print("4. 가격 : ");
        int price = Integer.parseInt(sc.nextLine());

        Product addProductTarget = null;
        switch (type) {
            case 1:
                System.out.print("5. 장 수 : ");
                int num = Integer.parseInt(sc.nextLine());

                addProductTarget = new Book(title, author, price, num);
                break;
            case 2:
                System.out.print("5. 트랙 수 : ");
                int tracks = Integer.parseInt(sc.nextLine());
                System.out.print("6. 플레이 타임 : ");
                int playTime = Integer.parseInt(sc.nextLine());

                addProductTarget = new Album(title, author, price, tracks, playTime);
                break;
            case 3:
                System.out.print("5. 파일 포맷팅 : ");
                String format = sc.nextLine();

                addProductTarget = new EBook(title, author, price, format);
                break;
        }

        assert addProductTarget != null;
        productService.addProduct(addProductTarget);
    }

    public void showAllProducts() {
        printList(productService.getAllProducts());
    }

    public void searchProduct() {
        System.out.println("===== 검 색 메 뉴 =====");
        System.out.print("검색 제목 : ");
        String title = sc.nextLine();
        printList(productService.searchProducts(title));
    }

    public void deleteProduct() {
        System.out.println("===== 삭 제 메 뉴 =====");
        System.out.print("삭제 넘버 : ");
        int target = Integer.parseInt(sc.nextLine());
        productService.deleteProduct(target);
    }

    public void sellProduct() {

    }

    public void registerTestData() {

    }

    public void exit() {

    }

    public void printList(ArrayList<Product> productList) {
        for(Product product : productList) {
            System.out.println(product.getNo() +". "+ product.toString());
        }
    }
}
