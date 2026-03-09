package entities;

public class account_management {
	// Atributos Encapsulados
	private int numberAccount;
	private String holder;
	private double balance;
	private double tax = 5.0;
	
	// Construtor
	public account_management(int numberAccount, String holder) {
//		super();
		this.numberAccount = numberAccount;
		this.holder = holder;
		this.balance = 0.0;
	}
	
	// Sobrecarga 1
	public account_management(int numberAccount, String holder, double initialDeposit) {
//		super();
		this.numberAccount = numberAccount;
		this.holder = holder;
		deposit(initialDeposit);
	}
	
	// Metodos alteradores em encapsulamento
	public int getNumberAccount() { // Leitura
		return numberAccount;
	}

	public String getHolder() {
		return holder;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setHolder(String holder) {
		this.holder = holder;
	}
	
	// Metodos
	public void cashOut(double value) {
		balance -= value + tax;
	}
	
	public void deposit(double value) {
		balance += value;
	}
	
	
	
	public String toString() {
		return "-=-=-=-=-=-=-= ACCOUNT =-=-=-=-=-=-=-" + String.format("%n") + String.format(" ├── Number Account: %d", getNumberAccount()) + String.format("%n") + String.format(" ├── Name: %s", getHolder()) + String.format("%n") + String.format(" └── Balance: %.8f", getBalance()) + String.format("%n") + "-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-";
	}
	
}
