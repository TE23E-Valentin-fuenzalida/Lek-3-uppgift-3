public class Skola extends Rektor {
    private String Adress;
    private int antal_klasser;

    public Skola(String förnamn, String efternamn, double mötentid, String mötenmaterial, String Adress, int antal_klasser){
        super(förnamn, efternamn, mötentid, mötenmaterial);
        setAdress(Adress);
        setAntal_klasser(antal_klasser);

    }

    public String getAdress() {
        return Adress;
    }
    public int getAntal_klasser() {
        return antal_klasser;
    }

    public void setAdress(String adress) {
        if (Adress.isBlank()) {
            throw new IllegalArgumentException("Skolan måste ha en adress");
        }
        this.Adress=Adress;
    }
    
    public void setAntal_klasser(int antal_klasser) {
        if (antal_klasser<=0) {
            throw new IllegalArgumentException("Det måste finnas minst en klass på skolan");
        }
        this.antal_klasser = antal_klasser;
    }
}
