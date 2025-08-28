package endpoints;

public interface Products {

	String addProducts="/products";
	
	String getProduct="/products";
	
	String getProductsAsPerPId ="/products/{productId}";
	
	String updateProductsAsPerPid="/products/{productId}";
	
	String deleteProductsAsPerPid="/product/{productId}";
	
	String addProduIdImage = "/Products/{productid}/image";
	
	String getProduIdImage = "/Products/{productid}/image";
	
	String getProductAsPerCategoryId="/Products/category/{categoryId}";

}
