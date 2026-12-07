package bookstore.dto;

/**
 * 전자책 DTO
 * - Product를 상속하고, 전자책에만 필요한 항목을 추가한다.
 */
public class EBook extends Product {

    private static final long serialVersionUID = 1L;

    private String fileFormat;  // 파일 포맷 (PDF, EPUB 등)

    public EBook() {
    }

    public EBook(String title, String author, int price, String fileFormat) {
        super(ProductType.EBOOK, title, author, price);   // 부모 생성자 호출
        this.fileFormat = fileFormat;
    }

    // 부모의 toString()을 재정의 → 부모 내용 + 자식 고유 내용
    @Override
    public String toString() {
        return super.toString() + ", 파일포맷: " + fileFormat;
    }

    // ===== getter / setter =====
    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }
}
