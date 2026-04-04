package dto;



import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDTO {

    private String token;

	public Object getEmail() {
	
		return null;
	}

	public Object getPassword() {
		
		return null;
	}
}