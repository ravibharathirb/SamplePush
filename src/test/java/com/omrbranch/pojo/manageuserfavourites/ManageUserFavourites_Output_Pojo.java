package com.omrbranch.pojo.manageuserfavourites;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManageUserFavourites_Output_Pojo {
	 private int status;
	    private String message;
	    private ArrayList<ManageUser> data;
	    private int cart_count;
	    private String currency;
	
	
	

}
