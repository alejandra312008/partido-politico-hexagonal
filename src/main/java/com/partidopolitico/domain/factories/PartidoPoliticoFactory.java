package com.partidopolitico.domain.factories;

import com.partidopolitico.domain.aggregates.PartidoPolitico;
import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.valueobjects.Eslogan;
import com.partidopolitico.domain.valueobjects.Nombre;
import com.partidopolitico.domain.valueobjects.Pais;

/**
 * Factory para crear instancias de PartidoPolitico.
 * Encapsula la lógica de creación y validación inicial.
 */
public class PartidoPoliticoFactory {
    
    /**
     * Crea un nuevo partido político con los datos básicos.
     */
    public static PartidoPolitico crearPartido(String nombre, String eslogan, String pais) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del partido es requerido");
        }
        if (eslogan == null || eslogan.trim().isEmpty()) {
            throw new IllegalArgumentException("El eslogan del partido es requerido");
        }
        if (pais == null || pais.trim().isEmpty()) {
            throw new IllegalArgumentException("El país del partido es requerido");
        }
        
        PartidoId id = PartidoId.generar();
        Nombre nombreVO = new Nombre(nombre);
        Eslogan esloganVO = new Eslogan(eslogan);
        Pais paisVO = new Pais(pais);
        
        return new PartidoPolitico(id, nombreVO, esloganVO, paisVO);
    }
    
    /**
     * Crea un partido político con ID específico (para casos de reconstrucción).
     */
    public static PartidoPolitico crearPartidoConId(String id, String nombre, String eslogan, String pais) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del partido es requerido");
        }
        
        PartidoId partidoId = new PartidoId(id);
        Nombre nombreVO = new Nombre(nombre);
        Eslogan esloganVO = new Eslogan(eslogan);
        Pais paisVO = new Pais(pais);
        
        return new PartidoPolitico(partidoId, nombreVO, esloganVO, paisVO);
    }
}




