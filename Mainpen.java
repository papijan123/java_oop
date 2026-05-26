class Mainpen{
	public static void main(String args[]){
		pen p;
		p=new pen();
		p.brand="atlas";
		p.color="black";
		p.madein="india";
		p.height=12.3;
		p.price=56.5;
		
		p.write();
		System.out.println("pen brand is:"+p.brand);
		System.out.println("pen color is:"+p.color);
		System.out.println("pen madein:"+p.madein);
		System.out.println("pen height is:"+(p.height));
		System.out.println("pen price is:"+(p.price));
	}
}