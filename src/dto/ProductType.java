package dto;

/**
 *
 *
 * 1. (책) 제목: 자바의 정석, 저자: 남궁성, 가격: 30000원, 판매수량: 0, 페이지: 1000쪽
 * 2. (음반) 제목: 봄날, 저자: 방탄소년단, 가격: 18000원, 판매수량: 0, 트랙: 12곡, 재생시간: 48분
 * 3. (전자책) 제목: 혼자 공부하는 자바, 저자: 신용권, 가격: 21000원, 판매수량: 0, 파일포맷: EPUB
 * **/

public enum ProductType {
    BOOK(1, "도서"),
    ALBUM(2, "앨범"),
    EBOOK(3, "전자책");

    private final int code;
    private final String label;

    ProductType(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    // 입력받은 번호로 enum 찾기 (1 → BOOK, 2 → ALBUM, 3 → EBOOK)
    public static ProductType fromCode(int code) {
        for (ProductType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("잘못된 상품 타입 번호: " + code);
    }
}
