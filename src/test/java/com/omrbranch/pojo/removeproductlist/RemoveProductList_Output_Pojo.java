package com.omrbranch.pojo.removeproductlist;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RemoveProductList_Output_Pojo {

	
	private int status;
    private String message;
    private String currency;
    private int cart_count;
    private RemoveProductList data;
	
	
}
