public class Calculadora {
    public static double IMC (double altura, double peso) {
        // Método que realiza e retorna o calculo do IMC do usuário

        double imc= peso/Math.pow(altura, 2);
        return imc;
    }

    public static String Classificacao (double imc) {
        // Método que retorna as mensagens para o usário de acordo com a classificação do imc

        String classificacao;

        if (imc < 18.5) {
            classificacao= "Abaixo do peso";
            
        } else if (imc < 25) {
            classificacao= "Peso normal";
            
        } else if (imc < 30) {
            classificacao= "Excesso de peso";

        } else if (imc < 35) {
            classificacao= "Obesidade classse 1";

        } else if (imc < 40) {
            classificacao= "Obesidade classe 2";

        } else {
            classificacao= "Obesidade classe 3";
        }

        return classificacao;
    }
}
