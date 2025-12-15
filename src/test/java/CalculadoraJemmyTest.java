
/**
 *
 * @author Alba
 */

import com.mycompany.calculadorajunit.calculadora;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import org.netbeans.jemmy.operators.JButtonOperator;
import org.netbeans.jemmy.operators.JFrameOperator;
import org.netbeans.jemmy.operators.JLabelOperator;

/**
 * Pruebas de la calculadora usando Jemmy.
 * Se simulan acciones sobre la interfaz.
 */
public class CalculadoraJemmyTest {

    private JFrameOperator ventana; /* ventana de la calculadora*/
    private calculadora calc;       /* instancia de la calculadora*/


    /**
     * Se ejecuta antes de cada prueba.
     * Abre la calculadora y conecta Jemmy con la ventana.
     */
    @BeforeEach
    public void iniciarFrame() throws Exception {
        // crea la instancia de la calculadora
        calc = new calculadora();

        // muestra la ventana en el hilo de Swing
        SwingUtilities.invokeAndWait(() -> calc.setVisible(true));

        // conecta Jemmy con la ventana de la calculadora
        ventana = new JFrameOperator(calc);

        // limppia la pantalla antes de cada prueba
        new JButtonOperator(ventana, "C").push();
    }
    
    /**
     * Cierra la calculadora tras cada prueba para liberar recursos.
    */
   @AfterEach
    public void acabarTest() throws Exception {
        // cierra la ventana de forma segura 
        SwingUtilities.invokeAndWait(() -> calc.dispose());
    }
    
    /**
     * Prueba de suma: 7 + 3 = 10
    */
    @Test
    public void pruebaSuma() {
        new JButtonOperator(ventana, "7").push();
        new JButtonOperator(ventana, "+").push();
        new JButtonOperator(ventana, "3").push();
        new JButtonOperator(ventana, "=").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("10.0", pantalla.getText());
    }

    /**
     * Prueba de resta: 9 - 4 = 5
     */
    @Test
    public void pruebaResta() {
        new JButtonOperator(ventana, "9").push();
        new JButtonOperator(ventana, "-").push();
        new JButtonOperator(ventana, "4").push();
        new JButtonOperator(ventana, "=").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("5.0", pantalla.getText());
    }

    /**
     * Prueba de multiplicación: 6 x 5 = 30
     */
    @Test
    public void pruebaMultiplicacion() {
        new JButtonOperator(ventana, "6").push();
        new JButtonOperator(ventana, "x").push();
        new JButtonOperator(ventana, "5").push();
        new JButtonOperator(ventana, "=").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("30.0", pantalla.getText());
    }

    /**
     * Prueba de división: 8 / 2 = 4
    */
    @Test
    public void pruebaDivision() {
        new JButtonOperator(ventana, "8").push();
        new JButtonOperator(ventana, "/").push();
        new JButtonOperator(ventana, "2").push();
        new JButtonOperator(ventana, "=").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("4.0", pantalla.getText());
    }

    /**
     * Prueba de operación combinada: 2 + 3 x 4 = 14
     * Verifica la prioridad de operadores.
     */
    @Test
    public void pruebaOperacionCombinada() {
        new JButtonOperator(ventana, "2").push();
        new JButtonOperator(ventana, "+").push();
        new JButtonOperator(ventana, "3").push();
        new JButtonOperator(ventana, "x").push();
        new JButtonOperator(ventana, "4").push();
        new JButtonOperator(ventana, "=").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("14.0", pantalla.getText());
    }
    
    /**
    * Prueba parametrizada con error intencional
    */
   @ParameterizedTest(name = "Pulsar 1 {0} veces, esperando {1}")
   @CsvSource({
       "1, 1",   // correcto
       "3, 111", // correcto
       "4, 111"  // error debería ser 1111
   })
   public void pruebaPulsarUnoVariasVecesConError(
        int numPulsaciones,
        String resultadoEsperado) {

       // pulsa el boton 1 numPulsaciones veces
       for (int i = 0; i < numPulsaciones; i++) {
           new JButtonOperator(ventana, "1").push();
       }

       // lee el contenido de la pantalla
       JLabelOperator pantalla = new JLabelOperator(ventana);

       // fallara en el tercer caso
       assertEquals(
           resultadoEsperado,
           pantalla.getText(),
           "Tras pulsar 1 " + numPulsaciones + " veces, el valor mostrado no es correcto"
       );
   }

    /**
     * Comprueba que el botón C limpia la pantalla.
     */
    @Test
    public void pruebaBorrarTodo() {
        new JButtonOperator(ventana, "9").push();
        new JButtonOperator(ventana, "C").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("", pantalla.getText());
    }

    /**
     * Comprueba que el boton retroceder elimina el ultimo caracter.
    */
    @Test
    public void pruebaRetroceder() {
        new JButtonOperator(ventana, "1").push();
        new JButtonOperator(ventana, "2").push();
        new JButtonOperator(ventana, "←").push();

        JLabelOperator pantalla = new JLabelOperator(ventana);
        assertEquals("1", pantalla.getText());
    }
    
}
