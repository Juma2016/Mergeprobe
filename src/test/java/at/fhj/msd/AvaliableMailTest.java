package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AvaliableMailTest {
    private AvaliableMail am;
    @BeforeEach
    void setup(){
         am=new AvaliableMail();
    }

    @Test
    void testTrueMail() {
        assertTrue(am.isValid("mario@edu.fh-joanneum.com"));
        assertTrue(am.isValid("konfiguration@fhjoanneum.com"));
    }

    @Test
    void testFalseMail(){
        assertFalse(am.isValid("@"));
        assertFalse(am.isValid("mario@edu@fhJoanneum.com"));
        assertFalse(am.isValid("mario@edu-fhjoanneum.at"));
        assertFalse(am.isValid("mario.asd.com"));
        assertFalse(am.isValid("null"));
        assertFalse(am.isValid(""));
        assertFalse(am.isValid("  "));
        assertFalse(am.isValid(null));
        
    }
}
