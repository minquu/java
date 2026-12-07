package bookstore.dto;

/**
 * 책 DTO
 * - Product를 상속하고, 책에만 필요한 항목을 추가한다.
 */
public class Book extends Product {

    private static final long serialVersionUID = 1L;

    private int pages;  // 페이지 수

    public Book() {
    }

    public Book(String title, String author, int price, int pages) {
        super(ProductType.BOOK, title, author, price);   // 부모 생성자 호출
        this.pages = pages;
    }

    // 부모의 toString()을 재정의 → 부모 내용 + 자식 고유 내용
    @Override
    public String toString() {
        return super.toString() + ", 페이지: " + pages + "쪽";
    }

    // ===== getter / setter =====
    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }
}
