package com.javaintro;

public class GarbageCollector {
	 // This method is called by Garbage Collector before object destruction
    @Override
    protected void finalize() {
        System.out.println("Object is garbage collected");
    }

	public static void main(String[] args) {
		 // Creating objects
        GarbageCollector obj1 = new GarbageCollector();
        GarbageCollector obj2 = new GarbageCollector(); 

        // Making objects eligible for GC
        obj1 = null;
        obj2 = null;

        // Requesting Garbage Collection
        System.gc();

        System.out.println("End of main method");
        
	}
}
		

			   