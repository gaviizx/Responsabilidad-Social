package Clase;

public class MetaAhoro {
	private double meta;
	private String motivo;
	private boolean acitva; 
	
	public MetaAhoro(double meta, String motivo) {
		this.meta = meta;
		this.motivo = motivo;
		this.acitva = true;
	}

	public double getMeta() {
		return meta;
	}

	public void setMeta(double meta) {
		this.meta = meta;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public boolean isAcitva() {
		return acitva;
	}

	public void setAcitva(boolean acitva) {
		this.acitva = acitva;
	}


}
