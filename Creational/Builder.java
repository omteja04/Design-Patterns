package Creational;

class Product {
    private final String id;
    private final String name;
    private final double price;
    private final double discount;
    private final String description;

    private Product(ProductBuilder builder) {
        this.name = builder.name;
        this.id = builder.id;
        this.price = builder.price;
        this.discount = builder.discount;
        this.description = builder.description;
    }

    @Override
    public String toString() {
        return "{\n" +
                "\tid: \"" + id + "\",\n" +
                "\tname: \"" + name + "\",\n" +
                "\tprice: " + price + ",\n" +
                "\tdiscount: " + discount + ",\n" +
                "\tdescription: \"" + description + "\"\n" +
                "}";
    }

    public static ProductBuilder builder() {
        return new ProductBuilder();
    }

    static class ProductBuilder {
        String id, name, description;
        double price, discount;

        public ProductBuilder setId(String id) {
            this.id = id;
            return this;
        }

        public ProductBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public ProductBuilder setDescription(String description) {
            this.description = description;
            return this;
        }

        public ProductBuilder setPrice(double price) {
            this.price = price;
            return this;
        }

        public ProductBuilder setDiscount(double discount) {
            this.discount = discount;
            return this;
        }

        public Product build() {
            if (id == null || name == null) {
                throw new IllegalStateException("id and name are required");
            }
            if (price <= 0.0) {
                throw new IllegalStateException("Price can't be negative or 0");
            }
            return new Product(this);
        }

    }
}

class BuilderMain {
    public static void main(String[] args) {
        Product product = Product.builder()
                .setId("123")
                .setName("Laptop")
                .setPrice(50000)
                .build();

        System.out.println(product);
    }
}