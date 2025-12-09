public class Osoba {
    private String name, surname;
    private final int dayOfBithrday;
    private final int monthOfBithrday;
    private final int yearOfBithrday;

    public int getDayOfBithrday(){
        return dayOfBithrday;
    }
    public int getMonthOfBithrday(){
        return monthOfBithrday;
    }
    public int getYearOfBithrday(){
        return yearOfBithrday;
    }
    public Osoba(int dayOfBithrday, int monthOfBithrday, int yearOfBithrday, String name, String surname){
        this.dayOfBithrday = dayOfBithrday;
        this.monthOfBithrday = monthOfBithrday;
        this.yearOfBithrday = yearOfBithrday;
        this.name = name;
        this.surname = surname;
    }
    public String toString(){
        return "Dzien: "+dayOfBithrday+"\n"+
                "Miesac: "+monthOfBithrday+"\n"+
                "Rok: "+yearOfBithrday+"\n"+
                "Imie: "+name+"\n"+
                "Nazwisko: "+surname+"\n";
    }
//    public void setDayOfBithrday(int dayOfBithrday){
//        this.dayOfBithrday = dayOfBithrday;
//    }
//    public void setMonthOfBithrday(int monthOfBithrday){
//        this.monthOfBithrday = monthOfBithrday;
//    }
//    public void setYearOfBithrday(int yearOfBithrday){
//        this.yearOfBithrday = yearOfBithrday;
//    }
}
