package org.company;

public class CompanyInfo {
	private void companyName(String name) {
		System.out.println("Company name is:"+name);
		this.companyName(23456);
	}
	private void companyName(int id) {
		System.out.println("Company id is:"+id);
		this.companyName("abc@gmail.com", 8765432109l);
	}
	private void companyName(String mailid,long phoneno) {
		System.out.println("Company mailid is:"+mailid+"\n"+"Company phone number is:"+phoneno);
		this.companyName("Chennai", 50000000);
	}
	private void companyName(String address,int income) {
		System.out.println("Company address is:"+address+"\n"+"Company income is:"+income);
	}
	public static void main(String[]args) {
		CompanyInfo ci = new CompanyInfo();
		ci.companyName("Abc solutions");
	}
}
