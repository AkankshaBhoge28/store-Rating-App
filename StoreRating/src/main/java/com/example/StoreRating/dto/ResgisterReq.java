package com.example.StoreRating.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResgisterReq {
	 @Size(min = 20,max = 60)
	    private String name;

	    @Email
	    
	    private String email;

	    @Size(max = 400)
	    private String address;

	    @Pattern(
	      regexp =
	      "^(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,16}$"
	    )
	    private String password;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}
	    
}
