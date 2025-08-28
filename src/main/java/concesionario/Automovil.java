package concesionario;

import java.util.Arrays;
import lombok.Setter;
import lombok.Getter;


public class Automovil {
    private final int TAM = 4;

    @Setter
    @Getter
    private Llanta [] llantas;

    public Automovil() {
        llantas = new Llanta[ TAM ];
        for( int i = 0; i < TAM; i++ ) {
            llantas[i] = new Llanta();
        }
    }

    public String toString() {
        return "Automovil{TAM=" + TAM + ", llantas=" + Arrays.toString(llantas) + "}";
    }

    @Override
    public boolean equals( Object obj ) {
        if( this == obj ) return true;
        if( obj == null || getClass() != obj.getClass() ) return false;
        Automovil b = ( Automovil ) obj;
        return toString().equals( b.toString() );
    }


}