package com.codegnan.oops;

public class coffeshop {
	String type;
	String size;
	boolean sugar;

	public coffeshop(String type,String size, boolean sugar) {
		this.type=type;
		this.size=size;
		this.sugar=sugar;
		displayorder();
		 
		
	}
	public void displayorder() {
		String s=sugar?"Yes":"No";
	
		System.out.println("the Flavour  is "+ type + " size is " + size +" with sugar "+ s);
	}

	

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
		coffeshop order=new coffeshop("Capichino","large",true);
		/*order.type="Capichino";
		order.size="large";
		order.sugar=true;*/
		coffeshop order1=new coffeshop("Expresso","Medium",false);
		/*order1.type="Capichino";
		order1.size="large";
		order1.sugar=true;*/
		coffeshop order2=new coffeshop("Latte","Small",true);
		/*order2.type="Capichino";
		order2.size="large";
		order2.sugar=true;*/
		
		
		
		System.out.println("The Order is: ");
		order.displayorder();
		order1.displayorder();
		order2.displayorder();

	}

}
