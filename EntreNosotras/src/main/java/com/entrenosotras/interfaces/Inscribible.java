
package com.entrenosotras.interfaces;

import com.entrenosotras.model.Usuaria;

public interface Inscribible {

    boolean addParticipante(Usuaria usuaria);

    boolean removeParticipante(Usuaria usuaria);

    int getNumeroParticipantes();
}
