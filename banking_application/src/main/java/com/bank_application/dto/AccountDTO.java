package com.bank_application.dto;

import lombok.AllArgsConstructor;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
public class AccountDTO {
	
	private Long id;
	private String accountHolderName;
	private Double balance;
}
