package es.dam.fx;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CounterModelTest {
    @Test void limits() {
        var m = new CounterModel();
        m.change( - 5);
        assertEquals(0, m.value());
        m.change(110);
        assertEquals(100, m.value());
        m.change( - 8);
        assertEquals(92, m.value());
    }
}
