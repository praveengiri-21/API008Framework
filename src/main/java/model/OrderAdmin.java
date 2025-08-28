package model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(Include.NON_DEFAULT)
public class OrderAdmin {

	@JsonProperty("orderId")
	private Long orderId;
	
	@JsonProperty("status")
	private String status;
	
	@JsonProperty("deiveryDate")
	private LocalDate deiveryDate;

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getDeiveryDate() {
		return deiveryDate;
	}

	public void setDeiveryDate(LocalDate deiveryDate) {
		this.deiveryDate = deiveryDate;
	}
}
