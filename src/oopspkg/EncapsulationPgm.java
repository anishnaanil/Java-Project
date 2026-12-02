package oopspkg;

public class EncapsulationPgm {
	private int stdId;
	private String stdName;
	private int stdAge;
	
    
	public int getStdId() {
		System.out.println(stdId);
		return stdId;
		
	}


	public void setStdId(int stdId) {
		this.stdId = stdId;
	}


	public String getStdName() {
		System.out.println(stdName);
		return stdName;
	}


	public void setStdName(String stdName) {
		this.stdName = stdName;
	}


	public int getStdAge() {
		System.out.println(stdAge);
		return stdAge;
	}


	public void setStdAge(int stdAge) {
		this.stdAge = stdAge;
	}


	public static void main(String[] args) {
		EncapsulationPgm e=new EncapsulationPgm();
		e.setStdId(101);
		e.getStdId();
		e.setStdName("anishna");
		e.getStdName();
		e.setStdAge(22);
		e.getStdAge();
	}

}
