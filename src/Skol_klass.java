public class Skol_klass extends Elever{
    private String namnklass;
    private int antal_elever;
    private String schema;

    public Skol_klass(String förnamn, String efternamn, int dator, int antekningsboks_sidor, int penna, int sudd, String namnklass, int antal_elever, String schema){
        super(efternamn,efternamn,dator,antekningsboks_sidor,penna,sudd);
        this.namnklass=namnklass;
        setAntal_elever(antal_elever);
        this.schema=schema;
    }

    public int getAntal_elever() {
        return antal_elever;
    }
    public String getNamnklass() {
        return namnklass;
    }
    public String getSchema() {
        return schema;
    }
    
    public void setAntal_elever(int antal_elever) {
        if (antal_elever<=0) {
            throw new IllegalArgumentException("Det måste minst finnas en elev");
        }
        this.antal_elever = antal_elever;
    }
}
