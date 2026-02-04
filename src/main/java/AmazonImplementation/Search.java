package AmazonImplementation;

public class Search {
    public String displayProduct(Product product) {
        if (product == null) {
            return null;
        }
        // Just return the product's name for this simple example
        return product.getProductName();
    }
}



