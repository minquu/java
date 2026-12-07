package dto;

public class EBook extends Product {
    String fileFormat;

    public EBook() {}

    public EBook(String title, String author, int price, String fileFormat) {
        super(ProductType.EBOOK, title, author, price);
        this.fileFormat = fileFormat;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }

    @Override
    public String toString() {
        return super.toString() + ", 파일포맷: " + this.fileFormat;
    }
}
