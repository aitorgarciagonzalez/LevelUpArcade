package AE1;

public enum TipoEspecialidad {
	MEDICO_GENERAL(0),
	PEDIATRA(2),
	CIRUJANO(5);

	private int antiguedadMinima;
	
	TipoEspecialidad(int antiguedadMinima){
		this.antiguedadMinima = antiguedadMinima;
	}

	public int getAntiguedadMinima() {
		return antiguedadMinima;
	}
	
}
