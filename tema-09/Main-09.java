class Notificare{
    void trimite(){
        System.out.println("Notificare generica");
    }
}
class Email extends Notificare{
    @Override
    void trimite(){
        System.out.println("Trimitere notificare prin Email");
    }
}
class SMS extends Notificare{
    @Override
    void trimite(){
        System.out.println("Trimitere notificare prin SMS");
    }
}
public class Main{
    public static void main(String[] args){
        Notificare[] notificari ={ new Email(), new SMS() };
        for (Notificare n : notificari){
            n.trimite();
        }
    }
}
