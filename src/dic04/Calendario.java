package dic04;

public class Calendario {
	int giorno;
	String mese;
	
	public void  mostraModulo() {
		
		if (giorno <1 || giorno >31) {
			System.out.println("Data inesistente");
		}
		else if (giorno >30 && (mese.equals("novembre") ||
							   mese.equals("aprile") ||
							   mese.equals("giugno") ||
							   mese.equals("settembre"))){
			System.out.println("Data inesistente");
		}
		else if (giorno >28 && mese.equals("febbraio")) {
			System.out.println("Data inesistente");
		}
		else if (!mese.equals("gennaio") &&
		         !mese.equals("febbraio") &&
		         !mese.equals("marzo") &&
		         !mese.equals("aprile") &&
		         !mese.equals("maggio") &&
		         !mese.equals("giugno") &&
		         !mese.equals("luglio") &&
		         !mese.equals("agosto") &&
		         !mese.equals("settembre") &&
		         !mese.equals("ottobre") &&
		         !mese.equals("novembre") &&
		         !mese.equals("dicembre")) {

		    System.out.println("Data inesistente");

		}
		else if (giorno == 4 && mese.equals("novembre")) {
			System.out.println("DASA");
		}
		else if (giorno >=5 && giorno <=24 && mese.equals("novembre")){
			System.out.println("Web");
		}
		else if (giorno == 25 && mese.equals("novembre")) {
			System.out.println("GitHub");
		}
		else if ((giorno >=26 && giorno <=30 && mese.equals("novembre")) || 
				(giorno >=1 && giorno <=7 && mese.equals("dicembre")) ||
				(giorno >=9 && giorno <=23 && mese.equals("dicembre")) ||
				(giorno >=7 && giorno <=10 && mese.equals("gennaio"))
		){
			System.out.println("Java");
		}
		else if (giorno >=11 && giorno <=25 && mese.equals("gennaio")){
			System.out.println("Database");
		}
		else if (giorno >= 26 && giorno <= 27 && mese.equals("gennaio")){
			System.out.println("JDBC");
		}
		else if ((giorno >=28 && giorno <=31 && mese.equals("gennaio")) || 
				(giorno >=1 && giorno <=2 && mese.equals("febbraio"))		
		){
			System.out.println("AI");
		}
		else if (giorno >=3 && giorno <=16 && mese.equals("febbraio")){
			System.out.println("Spring");
		}
		else if (giorno >=17 && giorno <=26 && mese.equals("febbraio")){
			System.out.println("Project Work");
		}
		else if ((giorno ==8 && mese.equals("dicembre")) || 
				(giorno >=24 && giorno <=31 && mese.equals("dicembre")) ||
				(giorno >=1 && giorno <=6 && mese.equals("gennaio"))
		){
			System.out.println("Festivi");
		}
		else if ((giorno >=1 && giorno <=31 && mese.equals("ottobre")) || 
				(giorno >=1 && giorno <=3 && mese.equals("novembre"))		
		){
			System.out.println("Corso non ancora avviato");
		}
		else if ((giorno >=27 && giorno <=28 && mese.equals("febbraio")) || 
				(giorno >=1 && giorno <=31 && mese.equals("marzo"))		
		){
			System.out.println("Corso terminato");
		}
		else {

		    System.out.println("Corso non presente");
		}
	}
}
