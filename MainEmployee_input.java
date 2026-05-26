class MainEmployee_input{
	public static void main(String args[]){
		
		
		Employee_input emp1=new Employee_input();
		emp1.setemp("kabil",1234,50000);
		emp1.calbonus();
		emp1.getemp();
		
		Employee_input emp2=new Employee_input();
		emp2.setemp("akil",4321,120000);
		emp2.calbonus();
		emp2.getemp();
	}
}