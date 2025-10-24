package com.omrbranch.globaldata;

import lombok.Data;

@Data
public class GlobalDatas {
	private static GlobalDatas globalDatas;
	private int statusCode;
	private String logToken;
	private String stateId;
	private String cityId;
	private String address_Id;
	private int mainCatId;
	private String subCatIdText;
	private String variation_id;
	private String product_id;
	private String mainCatIdText;
	private String variation_idText;
	private String CartIDText;
	private int order_no;
	private String orderIdText;
	
	
	
	public  synchronized static  GlobalDatas getGlobalDataInstance() {
		
		if(globalDatas==null) {
			globalDatas=new GlobalDatas();
			
		}
		return globalDatas;
		
	}
	
	
	
	
	

}
