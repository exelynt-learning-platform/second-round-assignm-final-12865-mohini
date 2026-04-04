package dto;



import lombok.Data;

@Data
public class CartDTO {

    private Long userId;
    private Long productId;
    private int quantity;
	public Long getUserId() {
		
		return null;
	}
	public Long getProductId() {
		
		return null;
	}
	public int getQuantity() {
		
		return 0;
	}
}