package com.omrbranch.pojo.addproductlist;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AddProductList_Output_Pojo {

	
	
	private int status;
    private String message;
    private String currency;
    private int cart_count;
    private AddProductList data;
	
	
	
}
