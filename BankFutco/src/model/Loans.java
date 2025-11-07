package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Loans {
	// Atributos
	private LocalDate date;
	private String type; // e.g. "Hogar", "Vehiculo", "Personal"
	private BigDecimal total;
	private BigDecimal paid;
	private BigDecimal outstanding;

	public Loans() {
		
	}

	public Loans(LocalDate date, String type, BigDecimal total, BigDecimal paid,
			BigDecimal outstanding) {
		this.date = date;
		this.type = type;
		this.total = total;
		this.paid = paid;
		this.outstanding = outstanding;
	}

	public LocalDate getDate() {
		return date;
	}
	public String getType() {
		return type;
	}
	public BigDecimal getTotal() {
		return total;
	}
	public BigDecimal getPaid() {
		return paid;
	}
	public BigDecimal getOutstanding() {
		return outstanding;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setTotal(BigDecimal total) {
		this.total = total;
	}
	public void setPaid(BigDecimal paid) {
		this.paid = paid;
	}
	public void setOutstanding(BigDecimal outstanding) {
		this.outstanding = outstanding;
	}

	@Override
	public String toString() {
		return "Préstamo [Fecha=" + date + ", Tipo=" + type + ", Total=" + total + 
            ", Pagado=" + paid + ", Pendiente=" + outstanding + "]";
	}
}
