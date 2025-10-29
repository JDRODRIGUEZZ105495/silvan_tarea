package co.edu.umanizales;

public class HerenciaCocina {
    public static void main(String[] args) {
        Olga olga = new Olga();
        Lyzeth lyzeth = new Lyzeth();
        Silvana silvana = new Silvana();

        // Demostración de herencia
        olga.cocinar();     // Olga cocina pasta
        lyzeth.cocinar();   // Lyzeth cocina agua hervida
        silvana.cocinar();  // Silvana cocina código
        silvana.programar(); // Silvana programa en Java

        // Demostración de polimorfismo
        System.out.println("\nDemostración de polimorfismo:");
        Olga persona1 = new Lyzeth();
        Olga persona2 = new Silvana();
        
        persona1.cocinar();  // Lyzeth cocina agua hervida
        persona2.cocinar();  // Silvana cocina código
        
        // La siguiente línea daría error de compilación
        // persona2.programar(); // No se puede llamar, el tipo de referencia es Olga
        
        // Demostración de casting (quitar disfraz)
        System.out.println("\nDemostración de casting (quitar disfraz del código):");
        
        // Casting de Olga a Silvana
        if (persona2 instanceof Silvana) {
            Silvana silvanaReal = (Silvana) persona2;  // Casting explícito
            silvanaReal.programar();  // Ahora sí podemos llamar a programar()
            System.out.println("Se quitó el disfraz: Silvana puede programar");
        }
        
        // Casting de Olga a Lyzeth
        if (persona1 instanceof Lyzeth) {
            Lyzeth lyzethReal = (Lyzeth) persona1;
            System.out.println("Se quitó el disfraz: accedemos a Lyzeth directamente");
            lyzethReal.cocinar();
        }
        
        // Intento de casting incorrecto (genera ClassCastException en tiempo de ejecución)
        System.out.println("\nIntento de casting incorrecto:");
        try {
            Silvana silvanaFalsa = (Silvana) persona1;  // persona1 es Lyzeth, no Silvana
            silvanaFalsa.programar();
        } catch (ClassCastException e) {
            System.out.println("Error: No se puede hacer casting de Lyzeth a Silvana");
            System.out.println("ClassCastException: " + e.getMessage());
        }
    }
}
