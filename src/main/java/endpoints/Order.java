package endpoints;

public interface Order {

	String userPlaceOrder = "/order/user/{userId}";
	
	String usergetOredrAsPerCustomerId = "/order/user/{userId}";

	String userDeleteOrderAsUserId = "/order/user/{userId}";
	
	String userCancelOrderAsPerOrderId = "/order/user/cancel/{orerId}";
	
	String adminGetOrder="/order/admin ";
	
	String adminUpdateOrder="/order/admin ";

	
}
