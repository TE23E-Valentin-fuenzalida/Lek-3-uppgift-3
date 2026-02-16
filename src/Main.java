public class Main {
    public static void main(String[] args) {

        // Skapa rektor och skola
        Skola skola = new Skola(
                "Anna",
                "Andersson",
                2.5,
                "Budget och verksamhetsplan",
                "Storgatan 10",
                2
        );

        // Skapa lärare
        Teacher lärare1 = new Teacher(
                "Erik",
                "Svensson",
                "Matematikbok"
        );

        Teacher lärare2 = new Teacher(
                "Maria",
                "Karlsson",
                "Svenskabok"
        );

        // Skapa elever
        Elever elev1 = new Elever(
                "Lisa",
                "Nilsson",
                1,
                120,
                2,
                1
        );

        Elever elev2 = new Elever(
                "Oskar",
                "Johansson",
                1,
                100,
                1,
                1
        );

        // Skapa klasser
        Skol_klass klass1 = new Skol_klass(
                "Lisa",
                "Nilsson",
                1,
                120,
                2,
                1,
                "8A",
                25,
                "Matte, Svenska, Engelska"
        );

        Skol_klass klass2 = new Skol_klass(
                "Oskar",
                "Johansson",
                1,
                100,
                1,
                1,
                "9B",
                22,
                "NO, SO, Idrott"
        );

        // Enkel utskrift för att visa att allt fungerar
        IO.println("Skolan är skapad på adress: " + skola.getAdress());
        IO.println("Antal klasser: " + skola.getAntal_klasser());
        IO.println("Lärare 1 material: " + lärare1.getMaterial());
        IO.println("Elev 1 har " + elev1.getAntekningsboks_sidor() + " sidor i sin anteckningsbok");
        IO.println("Klass 1 heter: " + klass1.getNamnklass());
    }
}
