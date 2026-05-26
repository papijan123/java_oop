class Maincomputer{	
	public static void main(String args[]){
		
		computer com;
		com=new computer();
		com.brand="Msi";
		com.Madein="America";
		com.Gpu="Rtx 5060";
		com.Price=500000;
		com.Hz=4.32;
		com.write();
		System.out.println("computer brand is:"+com.brand);
		System.out.println("computer Madein:"+com.Madein);
		System.out.println("computer Gpu is:"+com.Gpu);
		System.out.println("computer Price is:"+com.Price);
		System.out.println("computer Hz is:"+com.Hz);
	}
}