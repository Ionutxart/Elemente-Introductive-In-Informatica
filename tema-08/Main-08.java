class ContBancar{
    private double sold;

    ContBancar(double soldInitial){
        if (soldInitial >= 0){
            this.sold = soldInitial;
        } else{
            this.sold = 0;
        }
    }
    double getSold(){
        return sold;
    }

    void depune(double suma){
        if (suma > 0){
            sold += suma;
            System.out.println("depune(" + suma + ") -> acceptat | sold = " + sold);
        }
        else {
            System.out.println("depune(" + suma + ") -> refuzat | sold = " + sold);
        }
    }
    void retrage(double suma){
        if (suma > 0 && suma <= sold) {
            sold -= suma;
            System.out.println("retrage(" + suma + ") -> acceptat | sold = " + sold);
        } 
        else{
            System.out.println("retrage(" + suma + ") -> refuzat | sold = " + sold);
        }
    }
}
public class Main{
    public static void main(String[] args) {
        ContBancar cont = new ContBancar(100);
        System.out.println("start -> sold = " + cont.getSold());
        cont.depune(50);
        cont.retrage(120);
        cont.retrage(40);
        cont.depune(-10);
        System.out.println("final -> sold = " + cont.getSold());
    }
}