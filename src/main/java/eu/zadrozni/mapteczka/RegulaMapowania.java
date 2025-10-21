package eu.zadrozni.mapteczka;


import org.immutables.value.Value;

@Value.Immutable
public interface RegulaMapowania {

    @Value.Parameter()
    String getZrodlo();

    @Value.Parameter()
    String getCel();

    @Value.Parameter()
    String getKlucz();

}
