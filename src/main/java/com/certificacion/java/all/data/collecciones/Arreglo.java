package com.certificacion.java.all.data.collecciones;





public class Arreglo {
	
	
	
	  public static void main(String[] args) {
	        
	    
		  arreglo03();

    }
	  
	  
	  
	  public static void arreglo01() {
		  
		   int []arreglo;
	        
	        arreglo = new int[3];
	        
	        arreglo[0]=30;
	        arreglo[1]=30;
	        arreglo[2]=33;
	        int total =0;
	        
	        for (int contador=0;contador<arreglo.length;contador++)
	            total= total +arreglo[contador];
	        System.out.printf("total de los elementos del arreglo:%d\n",total);
		  
		  
	  }
	  
	  
	  public static void arreglo02() {
		  
        int x [];
	       
	       x  = new int [4] ;
	       
	       x [0] = 10;
	       x [1] = 5;
	       x [2] = 9;
	       x [3]= 8;
	       
	       for(int i = 0; i<x.length;i++)
	           {
	     System.out.println("El arreglo es : " + i );   
	    }
		  
		  
	  }
	  
	  	  
	  
	  public static void arreglo03() {
		  
	      int arreglo[];
	      
	      arreglo = new int[4];
	      
	      arreglo[0]=90;
	      arreglo[0]=80;
	      arreglo[0]=70;
	      arreglo[0]=60;
	      
	      for(int i=0;i<arreglo.length;i++) {
	    	  
	    	  System.out.println("El arreglo es : " + i );  
	    	  
	      }
			  
	 }
	  
	  
	  
	  
	  
}