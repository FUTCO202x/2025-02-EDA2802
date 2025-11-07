package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Balance {
// Atributos
	private LocalDate date;
	private String description;
	private BigDecimal cashIn;
	private BigDecimal cashOut;
	private BigDecimal closingBalance;

	public Balance () {
		
	}

	public Balance(LocalDate date, String description, BigDecimal cashIn, BigDecimal cashOut,
			BigDecimal closingBalance) {
		this.date = date;
		this.description = description;
		this.cashIn = cashIn;
		this.cashOut = cashOut;
		this.closingBalance = closingBalance;
	}

	public LocalDate getDate() {
		return date;
	}
	public String getDescription() {
		return description;
	}
	public BigDecimal getCashIn() {
		return cashIn;
	}
	public BigDecimal getCashOut() {
		return cashOut;
	}
	public BigDecimal getClosingBalance() {
		return closingBalance;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setCashIn(BigDecimal cashIn) {
		this.cashIn = cashIn;
	}
	public void setCashOut(BigDecimal cashOut) {
		this.cashOut = cashOut;
	}
	public void setClosingBalance(BigDecimal closingBalance) {
		this.closingBalance = closingBalance;
	}

@Override
public String toString() {
	return "Balance [Fecha=" + date + ", Descripción=" + description + ", Entrada=" + cashIn + 
    ", Salida=" + cashOut + ", Saldo=" + closingBalance + "]";
}

}
