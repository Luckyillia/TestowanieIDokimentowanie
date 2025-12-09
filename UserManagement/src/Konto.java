public class Konto {
    private static int nextId;
    int id;
    String name, surname;
    double saldoKonta, opracontowanie;
    Konto(String name, String surname, double saldoKonta, double opracontowanie){
        this.id = nextId++;
        this.name = name;
        this.surname = surname;
        this.saldoKonta = saldoKonta;
        this.opracontowanie = opracontowanie;
    }
    Konto(String name, String surname){
        this.id = nextId++;
        this.name = name;
        this.surname = surname;
        this.saldoKonta = 0;
        this.opracontowanie = 0.001;
    }
    public void zasil(int amount){
        saldoKonta += amount;
    }
    public void wyplac (int amount){
        if(saldoKonta <= amount){
            throw new RuntimeException("Nie ma srodkow");
        }else if(amount < 0){
            throw new RuntimeException("Nie moze byc ");
        }else{
            saldoKonta -= amount;
        }
    }
    @Override
    public String toString(){
        return "ID: "+this.id
                +", Imie Nazwisko: "+this.name+" " +this.surname
                +", Saldo Konta: "+this.saldoKonta
                +", Opracentowanie: "+this.opracontowanie;
    }
}
