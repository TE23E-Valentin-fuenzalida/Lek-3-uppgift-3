public class Elever extends Skolpersoner{
    private int dator;
    private int antekningsboks_sidor;
    private int penna;
    private int sudd;

    public Elever(String förnamn, String efternamn, int dator, int antekningsboks_sidor, int penna, int sudd){
        super(förnamn, efternamn);
       setDator(dator);
        this.antekningsboks_sidor=antekningsboks_sidor;
        setPenna(penna);
        setSudd(sudd);
    }

    public int getDator() {
        return dator;
    }
    public int getPenna() {
        return penna;
    }
    public int getAntekningsboks_sidor() {
        return antekningsboks_sidor;
    }
    public int getSudd() {
        return sudd;
    }

    public void setPenna(int penna) {
        if (penna<=0) {
            throw new IllegalArgumentException("Du måste ha minst en penna");
        }
        this.penna = penna;
    }
    
    public void setSudd(int sudd) {
        if (sudd<=0) {
            throw new IllegalArgumentException("Du måste ha minst ett sudd");
        }
        this.sudd = sudd;
    }

    public void setDator(int dator) {
        if (dator<=0 || dator>1) {
            throw new IllegalArgumentException("Du får endast och minst ha en dator");
        }
        this.dator = dator;
    }

    public void setAntekningsboks_sidor(int antekningsboks_sidor) {
        if (antekningsboks_sidor<=0) {
            throw new IllegalArgumentException("Du får inte ha med dig en tom antekningsbok");
        }
        this.antekningsboks_sidor = antekningsboks_sidor;
    }


    
}
