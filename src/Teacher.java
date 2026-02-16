public class Teacher extends Skolpersoner {
    private String material;
    
    public Teacher(String förnamn, String efternamn, String material){
        super(förnamn, efternamn);
        setMaterial(material);
    }

    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        if (material.isBlank()) {
            throw new IllegalArgumentException("Material får inte vara tomt");
        }
        this.material = material;
    }
}
