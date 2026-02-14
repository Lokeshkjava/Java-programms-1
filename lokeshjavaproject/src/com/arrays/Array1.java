package com.arrays;

public class Array1 {

	public static void main(String[] args) {
		String[] names = new String[5];
		names[0] = "Lokesh";
		names[1] = "Haripriya";
		names[2] = "Lokesh-Haripriya";
		names[3] = "Chintu";
		names[4] = "Lucky";

		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]+" ");
		}
	}

}
