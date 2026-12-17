class Carte{
    String titlu;
    int pagini;

    void afiseaza(){
        System.out.println(titlu + ", " + pagini + " de pagini");
    }
}
public class Main{
    public static void main(String[] args) {
        Carte a = new Carte();
        a.titlu = "Algoritmi";
        a.pagini = 120;
        Carte b = new Carte();
        b.titlu = "Web";
        b.pagini = 80;
        a.pagini = 130;
        a.afiseaza();
        b.afiseaza();
    };
}