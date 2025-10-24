package com.omrbranch.pojo.getproductlist;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProducList_Output_Pojo {

	  private int status;
	    private String message;
	    private String currency;
	    private ArrayList<ProductList> data;
	    private String banner;
	    private int cart_count;
	
	
}
