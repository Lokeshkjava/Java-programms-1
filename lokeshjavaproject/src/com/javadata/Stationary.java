package com.javadata;

public class Stationary {
	int RW = 18000;
	int LC = 12000;
	int FO = 6000;
	
	double WM = 0.05;
	double WS = 0.02;
	
	int PR = 3000;
	int RR = 4000;
	
	int TP=2000;
	
	
	public static void main(String[] args) {
		Stationary s = new Stationary();
	
			double Rawmaterial =s.RW*s.WM;
			double Wastage =s.RW*s.WS;
			double actualcost =s.RW-Rawmaterial;
			double scrap=actualcost+Wastage;
			double additional =s.LC+s.PR+s.FO+scrap;
			double totalprod=additional/s.TP;
			  
		System.out.println(Rawmaterial);
		System.out.println(Wastage);
		System.out.println(actualcost);
		System.out.println(scrap);
		System.out.println(additional);
		System.out.println(totalprod);
		 
		

	}

}
