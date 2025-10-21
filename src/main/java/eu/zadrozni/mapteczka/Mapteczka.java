package eu.zadrozni.mapteczka;

import io.vavr.control.Try;
import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import org.stringtemplate.v4.STGroupFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


public class Mapteczka {

    String generujMapowanie(String pakiet, String klasa, List<? extends RegulaMapowania> reguly) {

        var stg = new STGroupFile("src/main/resources/mapowanie.stg");

        //var s = Try.of(() -> Files.readString(Path.of("src/main/resources/mapowanie.stg"))).get();
        //log("Załadowałem szablon: %s", stg.show());
        var t = stg.getInstanceOf("klasaMapujaca");


            t.add("klasa", klasa);
            t.add("pakiet", pakiet);
            t.add("reguly", reguly);

            return t.render();


    }

    private void log(String komunikat, String...parametry) {
        System.out.printf(komunikat, parametry);
    }

}
