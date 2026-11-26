
package com.entrenosotras;

import java.time.LocalDate;

import com.entrenosotras.model.Evento;
import com.entrenosotras.model.Usuaria;

public class PruebaActividad {

    public static void main(String[] args) {

        // 1. Crear usuarias
        Usuaria maria = new Usuaria(
            "María", "Me gusta el teatro"
        );

        Usuaria ana = new Usuaria(
            "Ana", "Me gusta el cine"
        );

        // 2. Crear un evento
        Evento teatro = new Evento(
            1,
            "Tarde de teatro",
            "Ir juntas al teatro",
            "Teatro Enrique de la Cuadra",
            "Cultura",
            LocalDate.of(2026, 11, 25),
            "Ayuntamiento de Utrera",
            ""
        );

        // 3. Añadir participantes
        System.out.println(teatro.addParticipante(maria));
        System.out.println(teatro.addParticipante(ana));

        // 4. Intentar repetir la inscripción
        System.out.println(teatro.addParticipante(maria));

        // 5. Mostrar las participantes
        System.out.println(
            "Participantes: " + teatro.getNumeroParticipantes()
        );

        for (Usuaria participante : teatro.getParticipantes()) {
            System.out.println(participante.getNombre());
        }

        // 6. Cancelar inscripción
        System.out.println(teatro.removeParticipante(ana));

        System.out.println(
            "Participantes restantes: "
            + teatro.getNumeroParticipantes()
        );
    }
}
