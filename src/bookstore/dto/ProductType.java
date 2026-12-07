package bookstore.dto;

/**
 * 상품 종류 enum
 * - 책, 음반, 전자책 세 가지 종류만 존재하므로 문자열 대신 enum으로 구분한다.
 * - 각 상수는 화면에 보여줄 이름(label)을 가진다.
 */
public enum ProductType {
    BOOK("책"),
    ALBUM("음반"),
    EBOOK("전자책");

    private final String label;   // 화면 표시용 이름

    ProductType(String label) {   // enum 생성자는 항상 private
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
