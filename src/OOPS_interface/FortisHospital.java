package OOPS_interface;

public class FortisHospital extends CentralizedHospital implements USMedical, UKMedical, IndianMedical {
	// US Medical
	@Override
	public void orthoServices() {
		System.out.println("FH--orthoServices");
	}

	@Override
	public void physioServices() {
		System.out.println("FH--orthoServices");
	}

	@Override
	public void emergencyServices() {
		System.out.println("FH--orthoServices");
	}

	@Override
	public void ENTServices() {
		System.out.println("FH--orthoServices");
	}

	@Override
	public void pediaServices() {
		System.out.println("FH--orthoServices");
	}

	@Override
	public void audiologyServices() {
		System.out.println("FH--orthoServices");
	}

	// WHO
	@Override
	public void covidTest() {

		System.out.println("FH -- CovidTest");
	}

	@Override
	public void oncologyServices() {
		System.out.println("FH--oncologyServices");
	}

	@Override
	public void cardiaService() {
		System.out.println("FH--cardiaService");
	}

	@Override
	public void gyncServices() {
		System.out.println("FH--gyncServices");
	}

	@Override
	public void pandamicControl() {
		System.out.println("FH--pandamicControl");
	}
	
	@Override
	public void bloodBank() {
		System.out.println("FH -- bloodBank");
	}

}
