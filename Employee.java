class Employee{
	
	static int x;
	String name;
	int id;
	double basesalary;
	double bonus;
	double total;
	
	void setEmp(){
		name="papijan";
		id=1234;
		basesalary=120000;
	}
	void calBonus(){
		if (basesalary>100000){
			bonus=basesalary*(0.1);
		}else{
			bonus=basesalary*(0.05);
		}
		total=bonus+basesalary;
	}
	void getemp(){
		System.out.println("Employee name is"+name);
		System.out.println("Employee id is:"+id);
		System.out.println("Employee basesalary is"+basesalary);
		System.out.println("Employee bonus is"+bonus);
		System.out.println("Employee total salary is"+total);
	}
}