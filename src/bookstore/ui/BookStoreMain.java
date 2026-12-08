package bookstore.ui;

import java.util.ArrayList;
import java.util.Scanner;

import bookstore.dto.Album;
import bookstore.dto.Book;
import bookstore.dto.EBook;
import bookstore.dto.Product;
import bookstore.dto.ProductType;
import bookstore.service.ProductService;

/**
 * 온라인 서점 관리 화면(UI) 클래스 겸 프로그램 시작점
 * - main() 메소드와 텍스트 모드 사용자 메뉴를 담당한다.
 * - 실제 데이터 처리는 ProductService에게 맡긴다.
 */
public class BookStoreMain {

    private Scanner sc = new Scanner(System.in);
    private ProductService service = new ProductService();

    public static void main(String[] args) {
        BookStoreMain app = new BookStoreMain();
        app.run();
    }

    // 메인 메뉴 반복 실행
    public void run() {
        System.out.println(service.loadFromFile());   // 시작할 때 파일에서 불러오기

        while (true) {
            printMenu();
            System.out.print("메뉴 선택 > ");
            int menu = readInt();

            switch (menu) {
                case 1:
                    showBestSellers();
                    break;
                case 2:
                    registerProduct(false, 0);
                    break;
                case 3:
                    showAllProducts();
                    break;
                case 4:
                    searchProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    sellProduct();
                    break;
                case 7:
                    registerFavoriteProduct();
                    break;
                case 8:
                    getFavoriteProduct();
                    break;
                case 9:
                    updateProduct();
                    break;
                case 10:
                    registerTestData();
                    break;
                case 11:
                    showProductDetail();
                    break;
                case 12:
                    showProductsByType();
                    break;
                case 0:
                    exit();
                    return;
                default:
                    System.out.println("잘못된 메뉴 번호입니다. 다시 선택하세요.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("======= 온라인 서점 관리 =======");
        System.out.println(" 1. 베스트 3");
        System.out.println(" 2. 새 상품 등록");
        System.out.println(" 3. 전체 보기");
        System.out.println(" 4. 검색");
        System.out.println(" 5. 삭제");
        System.out.println(" 6. 판매");
        System.out.println(" 7. 즐겨찾기 추가");
        System.out.println(" 8. 즐겨찾기 조회");
        System.out.println(" 9. 제품 수정");
        System.out.println("10. 테스트 데이터 등록");
        System.out.println("11. 번호로 조회");
        System.out.println("12. 종류별 조회");
        System.out.println(" 0. 종료");
        System.out.println("================================");
    }

    // 숫자 입력 : 숫자가 아닌 값을 입력하면 예외를 잡아 안내하고 다시 입력받는다.
    // (안내 문구는 호출하는 쪽에서 먼저 출력한다.)
    private int readInt() {
        while (true) {
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("숫자를 입력하세요. 다시 입력 > ");
            }
        }
    }

    // 1. 베스트 3 : 판매량 상위 3개 상품을 한 줄에 하나씩 출력한다.
    // 출력 형식 예) no.1 자바의 정석 30000원 판매량 3
    private void showBestSellers() {
        System.out.println();
        System.out.println("--- 베스트 3 ---");

        ArrayList<Product> best = service.getBestSellers(3);
        if (best.isEmpty()) {
            System.out.println("판매된 상품이 없습니다.");
            return;
        }
        for (Product p : best) {
            System.out.println("no." + p.getNo() + " " + p.getTitle() + " "
                    + p.getPrice() + "원 판매량 " + p.getSalesCount());
        }
    }

    // 2. 새 상품 등록 : 종류 선택 → 공통 항목 입력 → 종류별 항목 입력
    private void registerProduct(boolean isUpdate, int selectNo) {
        System.out.println();
        System.out.println(isUpdate ? "--- 상품 수정 ---"  : "--- 새 상품 등록 ---");

        // enum의 values()로 종류 목록을 출력한다.
        ProductType[] types = ProductType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println(" " + (i + 1) + ". " + types[i].getLabel());
        }
        System.out.print("선택 > ");
        int typeNum = readInt();
        if (typeNum < 1 || typeNum > types.length) {
            System.out.println("잘못된 종류 번호입니다.");
            return;
        }
        ProductType type = types[typeNum - 1];

        // 공통 항목 입력
        System.out.print("제목 : ");
        String title = sc.nextLine();
        System.out.print(type == ProductType.ALBUM ? "아티스트 : " : "저자 : ");
        String author = sc.nextLine();
        System.out.print("가격 : ");
        int price = readInt();

        Product product;   // 부모 타입 변수로 자식 객체를 참조

        switch (type) {
            case BOOK:
                System.out.print("페이지 수 : ");
                int pages = readInt();
                product = new Book(title, author, price, pages);
                break;
            case ALBUM:
                System.out.print("트랙 수 : ");
                int tracks = readInt();
                System.out.print("재생시간(분) : ");
                int playTime = readInt();
                product = new Album(title, author, price, tracks, playTime);
                break;
            default:   // EBOOK
                System.out.print("파일 포맷 : ");
                String fileFormat = sc.nextLine();
                product = new EBook(title, author, price, fileFormat);
        }

        if(isUpdate) {
            // BookStoreMain
            if (service.updateProduct(selectNo, product)) {
                System.out.println("제품 수정 되었습니다. (상품번호: " + selectNo + ")");
                System.out.println(product);
            } else {
                System.out.println("해당 번호의 상품이 없습니다.");
            }
        } else {
            int no = service.addProduct(product);
            System.out.println("등록되었습니다. (상품번호: " + no + ")");
        }
    }

    // 3. 전체 보기
    private void showAllProducts() {
        System.out.println();
        System.out.println("--- 전체 상품 ---");
        printList(service.getAllProducts());
    }

    // 4. 제목 검색
    private void searchProduct() {
        System.out.println();
        System.out.print("검색할 제목 : ");
        String keyword = sc.nextLine();
        printList(service.searchByTitle(keyword));
    }

    // 5. 번호로 삭제
    private void deleteProduct() {
        System.out.println();
        System.out.print("삭제할 상품번호 : ");
        int no = readInt();

        if (service.deleteByNo(no)) {
            System.out.println("삭제되었습니다.");
        } else {
            System.out.println("해당 번호의 상품이 없습니다.");
        }
    }

    // 6. 판매 : 상품번호와 판매 수량을 입력받아 누적한다.
    private void sellProduct() {
        System.out.println();
        System.out.print("판매할 상품번호 : ");
        int no = readInt();
        System.out.print("판매 수량 : ");
        int quantity = readInt();
        if (quantity <= 0) {
            System.out.println("판매 수량은 1 이상이어야 합니다.");
            return;
        }

        Product p = service.sell(no, quantity);
        if (p == null) {
            System.out.println("해당 번호의 상품이 없습니다.");
        } else {
            System.out.println("판매되었습니다. " + p.getTitle() + " " + quantity + "개, "
                    + (p.getPrice() * quantity) + "원 (누적 판매수량: " + p.getSalesCount() + ")");
        }
    }

    // 10. 테스트 데이터 등록 (개발용 임시 기능)
    private void registerTestData() {
        service.addTestData();
        System.out.println("테스트 데이터가 등록되었습니다.");
    }

    // 11. 번호로 조회 : 상품번호를 입력받아 해당 상품 하나의 정보를 출력한다.
    private void showProductDetail() {
        System.out.println();
        System.out.print("조회할 상품번호 : ");
        int no = readInt();

        Product p = service.findByNo(no);
        if (p == null) {   // 단건 조회는 결과가 없을 수 있으므로 null 확인
            System.out.println("해당 번호의 상품이 없습니다.");
            return;
        }
        // 실제 객체(Book/Album/EBook)의 toString()이 호출되어 종류별 항목까지 출력된다. (동적 바인딩)
        System.out.println(p);
        System.out.println("즐겨찾기 : " + (p.getIsFavorite() ? "등록됨" : "미등록"));
    }

    // 12. 종류별 조회 : 종류(책/음반/전자책)를 선택받아 해당 종류의 상품만 출력한다.
    private void showProductsByType() {
        System.out.println();
        System.out.println("--- 종류별 조회 ---");

        // 등록 화면과 같은 방식으로 enum의 values()를 이용해 선택지를 만든다.
        ProductType[] types = ProductType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println(" " + (i + 1) + ". " + types[i].getLabel());
        }
        System.out.print("선택 > ");
        int typeNum = readInt();
        if (typeNum < 1 || typeNum > types.length) {   // 배열 범위 밖 입력 방어
            System.out.println("잘못된 종류 번호입니다.");
            return;
        }
        ProductType type = types[typeNum - 1];   // 화면 번호(1부터) → 배열 인덱스(0부터)

        System.out.println("--- " + type.getLabel() + " 목록 ---");
        printList(service.findByType(type));
    }

    // 0. 종료 : 파일에 저장하고 끝낸다.
    private void exit() {
        if (service.saveToFile()) {
            System.out.println("상품 목록을 파일에 저장했습니다.");
        } else {
            System.out.println("파일 저장에 실패했습니다.");
        }
        System.out.println("프로그램을 종료합니다.");
        sc.close();
    }

    // 목록 출력 : 객체마다 재정의된 toString()이 호출된다. (다형성)
    private void printList(ArrayList<Product> list) {
        if (list.isEmpty()) {
            System.out.println("상품이 없습니다.");
            return;
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }

    private void registerFavoriteProduct() {
        System.out.println("----- 즐겨찾기 등록 -----");
        printList(service.getAllProducts());

        // 기존 것 추가시, toggle 처리
        System.out.print("즐겨찾기 추가(No 값) > ");
        int no = readInt();

        service.insertFavorite(no);
    }

    private void getFavoriteProduct() {
        System.out.println("----- 즐겨찾기 조회 -----");

        for (Product p : service.getAllProducts()) {
            if (p.getIsFavorite()) {
                System.out.println(p);
            }
        }
    }

    private void updateProduct() {
        System.out.println("----- 제품 수정 -----");
        printList(service.getAllProducts());
        System.out.print("수정 할 제품 선택 (No 값) > ");

        int no = readInt();
        registerProduct(true, no);
    }
}
