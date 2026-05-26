class Student{
    int id;
    String name;
    int y;
    int[] m;

    Student(){
        id=1234;
        name="Akil";
    }

    void setMarks(int[] m){
        this.m=m;
        this.y=m.length;
    }

    int calTotal() {                                                                                    
        int x=0;
        int total=0;
        while (y>x) {
            total+=this.m[x];
            x++;
        }
        return total;
    }
	
	double calAvg(int total){
		int z=this.y;
		double avg=total/(z);
		return avg;
	}
	char getResult(double avg){
		char result;
		if (avg>=75){
			result='A';
		}else if (avg>=65){
			result='B';
		}else if (avg>=55){
			result='C';
		}else if (avg>=45){
			result='S';
			
		}else{
			result='F';
		}
		return result;
	}
	

    void diplay(){
        int x=0;
        System.out.println("Name:"+name);
        System.out.println("id:"+id);
        while (y>x){
            System.out.println("Marks["+(x+1)+"]"+this.m[x]);
            x++;
        }
		int t=this.calTotal();
		double a=this.calAvg(t);
		char c=this.getResult(a);
		System.out.println("calTotal:"+t);
		System.out.println("calAvg:"+a);
		System.out.println("Result:"+c);
		
    }
}









