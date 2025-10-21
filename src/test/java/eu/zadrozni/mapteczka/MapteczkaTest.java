package eu.zadrozni.mapteczka;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;



class MapteczkaTest {

    @Test
    public void generujeKodMapującyPole() throws IOException {

        //given:
        var pakiet = "x.y.z";

        var klasa = "MapowanieFooBar";

        var reguly = List.of(
                ImmutableRegulaMapowania.of("foo", "bar", "FOO"),
                ImmutableRegulaMapowania.of("x","y", "X"));




        //when:
        var kod = new Mapteczka().generujMapowanie(pakiet, klasa, reguly);

        //then:
        var expected = Files.readString(Path.of("src/test/resources/MapowanieFooBar.java"));
        System.out.printf("Kod:\n%s\n", kod);
        assertEquals(expected, kod);


    }

}


