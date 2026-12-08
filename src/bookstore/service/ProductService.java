package bookstore.service;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Comparator;

import bookstore.dto.Album;
import bookstore.dto.Book;
import bookstore.dto.EBook;
import bookstore.dto.Product;
import bookstore.dto.ProductType;

/**
 * 상품 관리 서비스 클래스 (비즈니스 로직)
 * - 상품 목록을 ArrayList로 보관하고 등록/조회(번호·종류)/검색/삭제/판매 기능을 제공한다.
 * - 프로그램 시작 시 파일(book.dat)에서 목록을 읽고, 종료 시 파일에 저장한다.
 * - 화면 입출력(Scanner)은 사용하지 않는다. (UI 클래스의 역할)
 */
public class ProductService {

    private static final String FILE_NAME = "book.dat";   // 기본 경로(실행 위치)에 저장

    private ArrayList<Product> list = new ArrayList<>();  // 상품 저장소
    private int nextNo = 0;                               // 마지막으로 부여한 상품번호

    // 0. 파일에서 상품 목록 읽기 (파일이 없으면 빈 리스트로 시작)
    @SuppressWarnings("unchecked")
    public String loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            list = (ArrayList<Product>) ois.readObject();
            // 이어서 번호를 부여하기 위해 저장된 번호 중 가장 큰 값을 찾는다.
            for (Product p : list) {
                if (p.getNo() > nextNo) {
                    nextNo = p.getNo();
                }
            }
            return FILE_NAME + "에서 상품 " + list.size() + "건을 불러왔습니다.";
        } catch (FileNotFoundException e) {
            list = new ArrayList<>();
            return FILE_NAME + " 파일이 없어 빈 목록으로 시작합니다.";
        } catch (IOException | ClassNotFoundException e) {
            list = new ArrayList<>();
            return FILE_NAME + " 파일을 읽지 못해 빈 목록으로 시작합니다. (" + e.getMessage() + ")";
        }
    }

    // 파일에 상품 목록 저장 (리스트 전체를 객체째 저장)
    public boolean saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // 1. 상품 등록 : 번호를 부여하고 부여한 번호를 돌려준다.
    public int addProduct(Product product) {
        product.setNo(++nextNo);
        list.add(product);
        return nextNo;
    }

    // 2. 전체 상품 목록 반환
    public ArrayList<Product> getAllProducts() {
        return list;
    }

    // 3. 제목 검색 (포함 검색)
    public ArrayList<Product> searchByTitle(String keyword) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : list) {
            if (p.getTitle().contains(keyword)) {
                result.add(p);
            }
        }
        return result;
    }

    // 4. 번호로 삭제 (삭제 성공 시 true, 해당 번호가 없으면 false)
    public boolean deleteByNo(int no) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNo() == no) {
                list.remove(i);
                return true;
            }
        }
        return false;
    }

    // 5. 판매 : 해당 상품의 판매 수량을 누적한다. (판매한 상품을 돌려주고, 번호가 없으면 null)
    public Product sell(int no, int quantity) {
        for (Product p : list) {
            if (p.getNo() == no) {
                p.setSalesCount(p.getSalesCount() + quantity);
                return p;
            }
        }
        return null;
    }

    // 6. 즐겨찾기 추가
    public boolean insertFavorite(int no) {
        Product target = null;
        boolean isInsert = false;

        for (Product p : list) {
            if (p.getNo() == no) {
                target = p;
            }
        }

        if (target != null) {
            if(target.getIsFavorite()){
                System.out.println(target.getNo()+"의 제품 등록 해제");
            }
            target.setFavorite(!target.getIsFavorite());
            isInsert = true;
        }

        return isInsert;
    }

    // service/ProductService.java
    public boolean updateProduct(int id, Product newProduct) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNo() == id) {
                newProduct.setNo(id);
                newProduct.setSalesCount(list.get(i).getSalesCount());
                list.set(i, newProduct);
                return true;
            }
        }
        return false;
    }

    // 베스트셀러 조회 : 판매량이 많은 순으로 최대 limit개를 돌려준다.
    // - 원본 list의 순서를 바꾸지 않도록 복사본을 정렬한다.
    // - 판매량이 0인 상품은 "팔린 상품"이 아니므로 제외한다.
    // - 판매량이 같으면 상품번호가 작은(먼저 등록된) 상품을 앞에 둔다.
    public ArrayList<Product> getBestSellers(int limit) {
        ArrayList<Product> sorted = new ArrayList<>();
        for (Product p : list) {
            if (p.getSalesCount() > 0) {
                sorted.add(p);
            }
        }

        // 정렬 기준 : 판매량 내림차순 → 상품번호 오름차순 (TimSort, O(n log n))
        sorted.sort(Comparator.comparingInt(Product::getSalesCount).reversed()
                .thenComparingInt(Product::getNo));

        // 상위 limit개만 잘라서 반환 (상품이 limit개보다 적으면 있는 만큼만)
        return new ArrayList<>(sorted.subList(0, Math.min(limit, sorted.size())));
    }

    // 상품번호로 단건 조회 : 번호가 일치하는 상품을 돌려주고, 없으면 null을 돌려준다.
    // - 상품번호는 등록 시 1씩 증가하며 부여되므로 리스트 안에서 유일(unique)하다.
    //   → 일치하는 상품을 찾는 즉시 반환한다. (최악 O(n) 선형 탐색)
    // - 조회 결과가 "없음"일 수 있으므로 호출하는 쪽에서 null 여부를 반드시 확인해야 한다.
    public Product findByNo(int no) {
        for (Product p : list) {
            if (p.getNo() == no) {
                return p;
            }
        }
        return null;
    }

    // 종류별 목록 조회 : 지정한 종류(책/음반/전자책)의 상품만 모아서 돌려준다.
    // - 원본 list는 건드리지 않고 새 ArrayList에 담아 반환한다.
    // - enum은 JVM 안에서 상수마다 인스턴스가 하나뿐(싱글턴)이므로 equals 대신 == 비교가 안전하다.
    // - 해당 종류가 없으면 빈 리스트를 돌려준다. (null 대신 빈 컬렉션 → 호출부에서 null 체크 불필요)
    public ArrayList<Product> findByType(ProductType type) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : list) {
            if (p.getType() == type) {
                result.add(p);
            }
        }
        return result;
    }

    // ===== 개발/테스트용 임시 메소드 =====
    // 책 3건, 음반 2건, 전자책 2건을 등록한다.
    public void addTestData() {
        addProduct(new Book("자바의 정석", "남궁성", 30000, 1000));
        addProduct(new Album("봄날", "방탄소년단", 18000, 12, 48));
        addProduct(new EBook("혼자 공부하는 자바", "신용권", 21000, "EPUB"));
        addProduct(new Book("이것이 자바다", "신용권", 36000, 1200));
        addProduct(new Album("Love poem", "아이유", 16500, 6, 25));
        addProduct(new EBook("클린 코드", "로버트 C. 마틴", 25000, "PDF"));
        addProduct(new Book("모던 자바 인 액션", "라울-게이브리얼 우르마", 38000, 700));
    }
}
