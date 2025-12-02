public class Conta {

    private double saldo;
    private double valorChequeEspecial;
    private boolean useChequeEspecial;

    public Conta(double saldo) {
        this.saldo = saldo;
        setValorChequeEspecial(saldo);
        this.useChequeEspecial = false;
    }

    public double getSaldo() {
        return this.saldo + this.valorChequeEspecial;
    }

    public double getValorChequeEspecial() {
        return this.valorChequeEspecial;
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (this.saldo < valor || this.saldo == 0) {
            System.out.println("Seu saldo é: " + this.saldo);
            if (this.valorChequeEspecial < valor || this.valorChequeEspecial == 0) {
                System.out.println("Sua conta não possui saldo, e nem saldo em cheque especial!");
            } else {
                System.out.println("Ao usar o limite de cheque especial, será cobrado 20% do valor utilizado!");
                var taxa = valor * 0.2;
                if (calculaSaque(valor, taxa) <= 0) {
                    System.out.println("O valor do saque excede o limite do cheque especial!");
                } else {
                    this.valorChequeEspecial -= (valor + taxa);
                    System.out.println("Total Cobrado: " + "Valor solicitado: " + valor + "Valor Taxa: " + valor * 0.2);
                    this.useChequeEspecial = true;
                }
            }
        } else {
            this.saldo -= valor;
        }
    }

    private double calculaSaque(double valor, double taxa) {
        return this.valorChequeEspecial - (valor + taxa);
    }

    public void pagarBoleto(double valor) {
        if (this.saldo < valor || this.saldo == 0) {
            System.out.println("Seu saldo é: " + this.saldo);
            if (this.valorChequeEspecial < valor || this.valorChequeEspecial == 0) {
                System.out.println("Sua conta não possui saldo, e nem saldo em cheque especial!");
            } else {
                System.out.println("Ao usar o limite de cheque especial, será cobrado 20% do valor utilizado!");
                var taxa = valor * 0.2;
                if (calculaSaque(valor, taxa) <= 0) {
                    System.out.println("O valor do saque excede o limite do cheque especial!");
                } else {
                    this.valorChequeEspecial -= (valor + taxa);
                    System.out.println("Total Cobrado: " + "Valor solicitado: " + valor + "Valor Taxa: " + valor * 0.2);
                    this.useChequeEspecial = true;
                }
            }
        } else {
            this.saldo -= valor;
        }

    }

    private void setValorChequeEspecial(double valor) {
        if (valor <= 500D) {
            this.valorChequeEspecial = 50.0D;
        } else {
            this.valorChequeEspecial = valor * 0.5;
        }

    }

    public boolean getUseChequeEspecial() {
        return this.useChequeEspecial;
    }

}
