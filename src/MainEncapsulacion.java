public class MainEncapsulacion {

    public static void main(String[] args) {

        Impresora impresora = new Impresora(50, true);
        Menu lista = new Menu(impresora);

        lista.iniciar();
    }
}
