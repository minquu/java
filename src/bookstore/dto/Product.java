package bookstore.dto;

import java.io.Serializable;

/**
 * 상품 베이스(부모) 클래스
 * - 책, 음반, 전자책이 공통으로 가지는 항목을 정의한다.
 * - 상품번호(no)는 등록할 때 Service가 부여한다.
 * - 판매 수량(salesCount)은 판매할 때마다 누적된다. (누적 로직은 Service에서 처리)
 * - 구분(type)은 enum(ProductType)으로 표현한다.
 * - 파일에 객체째 저장하기 위해 Serializable을 구현한다. (자식 클래스도 자동으로 직렬화 가능)
 */
public abstract class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private int no;             // 상품번호 (Service가 부여, 판매·삭제 시 사용)
    private ProductType type;   // 구분 (BOOK, ALBUM, EBOOK)
    private String title;       // 제목
    private String author;      // 저자 (음반은 아티스트)
    private int price;          // 가격 (원)
    private int salesCount;     // 누적 판매 수량
    private boolean isFavorite;


    public Product() {
    }

    public Product(ProductType type, String title, String author, int price) {
        this.type = type;
        this.title = title;
        this.author = author;
        this.price = price;
        this.salesCount = 0;   // 등록 시 판매 수량은 0부터 시작
    }

    @Override
    public String toString() {
        return no + ". (" + type.getLabel() + ") 제목: " + title + ", 저자: " + author
                + ", 가격: " + price + "원, 판매수량: " + salesCount;
    }

    // ===== getter / setter =====
    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(int salesCount) {
        this.salesCount = salesCount;
    }

    public boolean getIsFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}
