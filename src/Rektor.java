public class Rektor extends Skolpersoner {
    private double mötentid;
    private String mötematerial;

    public Rektor(String förnamn, String efternamn, double mötentid, String mötenmaterial){
        super(förnamn, efternamn);
        this.mötentid=mötentid;
        setMötematerial(mötenmaterial);

    }

    public double getMötentid() {
        return mötentid;
    }

    public String getmötematerial(){
        return mötematerial;
    }

    public void setMötematerial(String mötematerial) {
        if (mötematerial.isBlank()) {
            throw new IllegalArgumentException("Mötets material får ej vara tomt.");
        }
        this.mötematerial = mötematerial;
    }


}
