package com.omrbranch.pojo.getuserfavourites;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetUserFavourities_Output_Pojo {
	  public int status;
	    public String message;
	    public ArrayList<GetUserFavourities> data;
	    public int cart_count;
	    public String currency;
	

}
