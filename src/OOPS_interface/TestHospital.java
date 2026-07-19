package OOPS_interface;

public class TestHospital {

	public static void main(String[] args) {

		FortisHospital f = new FortisHospital();
		f.audiologyServices();
		f.emergencyServices();
		f.ENTServices();
		f.pediaServices();
		f.physioServices();
		USMedical.minFee();
		System.out.println();

		// Top casting

		USMedical us = new FortisHospital();
		us.audiologyServices();
		us.emergencyServices();
		us.orthoServices();
		us.physioServices();

		// down casting

		// FortisHospital f1=new USMedical();

	}

}
