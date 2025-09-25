package com.qa.opencart.Constants;

import java.util.Collection;
import java.util.List;

public class AppConstants {

	public static final int DEFAULT_SHORT_WAIT=5;
	public static final int DEFAULT_MEDIUM_WAIT=10;
	public static final int DEFAULT_LONG_WAIT=20;
	
	
	public static final String LOGIN_PAGE_TITLE="Account Login";
	public static final String LOGIN_PAGE_FRACTION_URL="route=account/login";
	
	public static final int EXPECTED_ACC_PAGE_HEADER_LIST_CNT=4;
	public static final List<String> EXPECTED_ACC_PAGE_HEADER_LIST=List.of("My Account" , 
			                                              "My Orders" ,
			                                              "My Affiliate Account" , 
			                                              "Newsletter" );
	public static final int EXPECTED_FOOTER_EXTRAS_LINKS_CNT=4;
	public static final String EXPECTED_ACC_CREATION_MSG = "Your Account Has Been Created!";
	
}
