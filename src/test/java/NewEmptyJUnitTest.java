/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import static com.mycompany.miclase1.MiClase1.dia_laboral;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tarde
 */
public class NewEmptyJUnitTest {
    
    public NewEmptyJUnitTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    @Test
    public void MiClase(){
        assertEquals(dia_laboral("Lunes"), true);
        // assertEquals( LO_Q_VOY_A_COMPROBAR , ESPERADO_del_método que compruebas );
    }
    
    @Test
    public void MiClase1(){
        assertEquals(dia_laboral("Martes"), true);
    }
    
    @Test
    public void MiClase2(){
        assertEquals(dia_laboral("Miercoles"), true);
    }
    
    @Test
    public void MiClase3(){
        assertEquals(dia_laboral("Jueves"), true);
    }
    
    @Test
    public void MiClase4(){
        assertEquals(dia_laboral("Viernes"), true);
    }
    
    @Test
    public void MiClase5(){
        assertEquals(dia_laboral("Sabado"), false);
    }
    
    @Test
    public void MiClase6(){
        assertEquals(dia_laboral("Domingo"), false);
    }
    
    @Test
    public void MiClase7(){
        assertEquals(dia_laboral("ArmicheD"), false);
    }
    
}
