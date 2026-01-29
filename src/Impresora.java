public class Impresora {

    private int nivelToner;
    private int hojasUsadas;
    private boolean dobleCara;

    public Impresora(int nivelToner, boolean dos) {
        if (nivelToner >= 0 && nivelToner <= 100) {
            this.nivelToner = nivelToner;
        } else {
            this.nivelToner = 100;
        }
        this.dobleCara = dos;
        this.hojasUsadas = 0;
    }

    // Añadir tóner
    public int anadirToner(int cantidad) {

        if (cantidad <= 0) {
            return -1;
        }

        int resultado = nivelToner + cantidad;

        if (resultado > 100) {
            return -1;
        }

        nivelToner = resultado;
        return nivelToner;
    }

    // Imprimir páginas
    public int imprimirPaginas(int paginas) {

        if (paginas <= 0) {
            return -1;
        }


        int hojas = paginas;

        if (dobleCara) {
            hojas = paginas / 2;
            if (paginas % 2!= 0) {
                hojas++;
            }
        }

        //Consumo de tóner
        if (nivelToner < hojas) {
            System.out.println("No hay tóner suficiente para imprimir.");
            return 0;
        }

        nivelToner = nivelToner - hojas;
        hojasUsadas = hojasUsadas + hojas;

        return hojas;
    }

    public int getHojasUsadas() {
        return hojasUsadas;
    }

    public int getNivelToner() {
        return nivelToner;
    }

}
