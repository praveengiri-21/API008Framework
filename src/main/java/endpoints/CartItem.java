package endpoints;

public interface CartItem {

	String addProductToCart="/cartIteam";
	
	String getCartItemProduct="/cartItem/{cartItemId}";
	
	String delelteCartItemProduct="/cartItem/{cartItemId}";
}
