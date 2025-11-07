package model;

import java.math.BigDecimal;

public class Cards {
	// Atributos
	private String cardNumber;
	private String type; // e.g. "Credit", "Debit"
	private BigDecimal limit;
	private BigDecimal used;
	private BigDecimal available;

	public Cards() {
		
	}
	public Cards(String cardNumber, String type, BigDecimal limit, BigDecimal used,
			BigDecimal available) {
		this.cardNumber = cardNumber;
		this.type = type;
		this.limit = limit;
		this.used = used;
		this.available = available;
	}
	// getter
	public String getCardNumber() {
		return cardNumber;
	}
	public String getType() {
		return type;
	}
	public BigDecimal getLimit() {
		return limit;
	}
	public BigDecimal getUsed() {
		return used;
	}
	public BigDecimal getAvailable() {
		return available;
	}

	// setter
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setLimit(BigDecimal limit) {
		this.limit = limit;
	}
	public void setUsed(BigDecimal used) {
		this.used = used;
	}
	public void setAvailable(BigDecimal available) {
		this.available = available;
	}

	@Override
	public String toString() {
		return "Tarjeta [Número=" + cardNumber + ", Tipo=" + type + ", Límite=" + limit + 
			   ", Usado=" + used + ", Disponible=" + available + "]";
	}
}
