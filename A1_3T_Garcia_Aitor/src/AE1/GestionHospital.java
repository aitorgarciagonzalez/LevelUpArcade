package AE1;

public class GestionHospital {
	public static void main(String[]args) {
		
		Hospital hospital1 = new Hospital("Urdillo","calle 143","Castrourdiales", 67);
		Hospital hospital2 = new Hospital("Tutulan","calle 67","Rumania", 13);		
	
		Doctor doctor1 = new Doctor("Aitor",20, TipoEspecialidad.CIRUJANO, hospital2);
		Doctor doctor2 = new Doctor("Osado",25, TipoEspecialidad.PEDIATRA, hospital2);
		Doctor doctor3 = new Doctor("Tomas",38, TipoEspecialidad.CIRUJANO, hospital1);
		Doctor doctor4 = new Doctor("Denis",19, TipoEspecialidad.MEDICO_GENERAL, hospital1);
	
		Doctor doctor[] = new Doctor[4];
		doctor[0] = doctor1;
		doctor[1] =	doctor2;
		doctor[2] = doctor3;
		doctor[3] = doctor4;
		
		for (Doctor d: doctor) {
			System.out.println(d.toString());
		}
		System.out.println("NUMERO TOTAL DE DOCTORES =" + Doctor.numeroDoctores);
	}

}
