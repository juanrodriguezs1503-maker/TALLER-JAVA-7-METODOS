public class moduloCalculoEnvios {

    public static boolean validarPeso (double peso){

        return peso > 0 && peso <= 50;
    }

    //--------------------------------------------------------------------------------------------

    public static int calcularTarifaBase (double peso) {

        if (peso <= 1){
            return 5;
        }

        else if (peso <= 5){
            return 10;
        }

        else if (peso <= 20){
            return 20;
        }

        else {
            return 50;
        }
    }

    //-------------------------------------------------------------------------------------------------------

    public static double calcularRecargoDistancia (int km) {

        if (km <= 10){
            return 0;

        } else if (km <= 50) {
            return 5;

        } else if (km <= 200) {
            return 15;

        }else{
            return 30;
        }
    }

    //-----------------------------------------------------------------------------------------------------------------


    public static int calcularRecargoTipo (String tipo){



        switch (tipo.toLowerCase()){

            case "normal": return 0;
            case "express": return 15;
            case "prioritario": return 30;

            default: return -9;
        }
    }

    //--------------------------------------------------------------------------------------------------------------------------

    public static String generarResumen(double tarifaBase, double recargoDistancia, double recargoTipo) {

        String textoFinal = "";
        String linea = "";
        double montoTotal = tarifaBase + recargoDistancia + recargoTipo;

        for(int i = 1; i <= 30; i++) {
            linea = linea + "-";
        }

        textoFinal = linea +
                "\nTarifa base: USD$" + tarifaBase +
                "\nRecargo por distancia: USD$" + recargoDistancia +
                "\nRecargo por tipo de envío: USD$" + recargoTipo +
                "\nTotal a pagar por el envío: USD$" + montoTotal + "\n" + linea;

        return textoFinal;
    }

}
