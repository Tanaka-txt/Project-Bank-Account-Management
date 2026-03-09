package application;

import java.util.Scanner;

import entities.account_management;

public class Main {

	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		int op;
		account_management account = null;
		
		do {
			System.out.println("-=-=-=-=-=-=-= MENU =-=-=-=-=-=-=-");
			System.out.println(" ├── 1. Create Account");
			System.out.println(" ├── 2. Cash out");
			System.out.println(" ├── 3. Deposit");
			System.out.println(" ├── 4. Change account holder's name");
			System.out.println(" └── 0. Exiting Program");
			System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
			op = read.nextInt();
			
			switch(op) {
			case 1: 
				// Create account
				System.out.println("Number Account: ");
				int number = read.nextInt();
				
				System.out.println("Holder's Name: ");
				read.nextLine(); // Clear Buffer "/n"
				String name = read.nextLine();
				
				System.out.println("Is there an initial deposit required?");
				System.out.println(" ├── 1. Yes");
				System.out.println(" └── 2. No");
				
				int initialDeposit = read.nextInt();
				if (initialDeposit == 1) {
					System.out.println("Initial value deposit: ");
					double valueDeposit = read.nextDouble();
					account = new account_management(number,name,valueDeposit);
				}
				else if(initialDeposit == 2) {
					account = new account_management(number,name);
				}
				else {
					System.out.println("Invalid Value");
				}
				System.out.println(account.toString());
				break;
				
			case 2:
				// Cash out
				System.out.println("Value Cash Out:");
				double valueCashOut = read.nextDouble();
				account.cashOut(valueCashOut);
				System.out.println(account.toString());
				break;
				
			case 3:
				// Deposit
				System.out.println("Value Deposit:");
				double valueDeposit = read.nextDouble();
				account.deposit(valueDeposit);
				System.out.println(account.toString());
				break;
				
			case 4:
				// Change Name 
				System.out.println("New Holder's Name:");
				read.nextLine(); // Clear Buffer "/n"
				String newName = read.nextLine();
//				read.nextLine(); // Clear Buffer
				account.setHolder(newName);
				System.out.println(account.toString());
				break;
				
			case 0:
				System.out.println("0 - Exit Program");
				return;
			}
		} while(op != 0);
		
		read.close();
	}

}


// Cadastro Conta bancária
// - informe numero conta
// - nome titular
// - valor de deposito inicial (que o titular depositou para abrir a conta) | Esse valor inicial é opcional, se n tiver dinheiro pode começar com zero

// Uma vez que a conta bancária foi aberta o numero da conta nunca poderá ser alterado (numero da conta n pode ter set!)
// O nome do titular pode ser alterado (pode ter set)

// O saldo não pode ser alterado livremente (precisamos proteger), temos que ter um mecanismo
// O saldo só aumenta se houver depósito, e so diminui se houver saqu, (para cada saque o banco cobra 5.00 de taxa)
// A conta pode ficar com saldo negativo se o saldo não for o suficiente para fazer o saque+taxa

// Devo fazer um programa que realize:
// - Cadastro de conta (dando opção para que seja feito ou não um deposito inicial e o valor)
// - Deposito e saque e sempre mostre os dados da conta após cada operação.