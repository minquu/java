package dto;

public abstract class Product {
    private int no;
    private ProductType type;
    private String title;
    private String author;
    private int price;
    private int salesCount;

    public Product(){};

    public Product(ProductType type, String title, String author, int price) {
        this.type = type;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("("+this.type.getLabel()+")");
        builder.append(" 제목: "+this.title);
        builder.append(", 저자: "+this.author);
        builder.append(", 가격: "+this.price+"원");
        builder.append(", 판매수량: "+this.salesCount);
        return  builder.toString();
    }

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

}
