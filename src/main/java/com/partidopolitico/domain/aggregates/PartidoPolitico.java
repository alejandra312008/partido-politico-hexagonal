package com.partidopolitico.domain.aggregates;

import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.entities.Persona;
import com.partidopolitico.domain.entities.PersonaId;
import com.partidopolitico.domain.events.PartidoCreado;
import com.partidopolitico.domain.events.CargoAsignado;
import com.partidopolitico.domain.events.EstadisticaActualizada;
import com.partidopolitico.domain.exceptions.CargoDuplicadoException;
import com.partidopolitico.domain.exceptions.PartidoInvalidoException;
import com.partidopolitico.domain.valueobjects.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Agregado raíz que representa un Partido Político.
 * Controla la consistencia interna y las invariantes del dominio.
 */
public class PartidoPolitico {
    private final PartidoId id;
    private Nombre nombre;
    private Eslogan eslogan;
    private Pais pais;
    private Persona presidente;
    private Persona secretario;
    private Persona tesorero;
    private Estadisticas estadisticas;
    private final List<Object> eventosDominio;
    
    public PartidoPolitico(PartidoId id, Nombre nombre, Eslogan eslogan, Pais pais) {
        if (id == null) {
            throw new IllegalArgumentException("El ID del partido no puede ser null");
        }
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del partido no puede ser null");
        }
        if (eslogan == null) {
            throw new IllegalArgumentException("El eslogan del partido no puede ser null");
        }
        if (pais == null) {
            throw new IllegalArgumentException("El país del partido no puede ser null");
        }
        
        this.id = id;
        this.nombre = nombre;
        this.eslogan = eslogan;
        this.pais = pais;
        this.estadisticas = new Estadisticas(0, 0, 0, 0, 0);
        this.eventosDominio = new ArrayList<>();
        
        // Evento de dominio
        this.eventosDominio.add(new PartidoCreado(id, nombre, eslogan, pais));
    }
    
    // Getters
    public PartidoId getId() {
        return id;
    }
    
    public Nombre getNombre() {
        return nombre;
    }
    
    public Eslogan getEslogan() {
        return eslogan;
    }
    
    public Pais getPais() {
        return pais;
    }
    
    public Persona getPresidente() {
        return presidente;
    }
    
    public Persona getSecretario() {
        return secretario;
    }
    
    public Persona getTesorero() {
        return tesorero;
    }
    
    public Estadisticas getEstadisticas() {
        return estadisticas;
    }
    
    public List<Object> getEventosDominio() {
        return new ArrayList<>(eventosDominio);
    }
    
    // Métodos de negocio
    public void asignarPresidente(Persona nuevoPresidente) {
        if (nuevoPresidente == null) {
            throw new IllegalArgumentException("El presidente no puede ser null");
        }
        if (nuevoPresidente.getCargo().esPresidente()) {
            throw new CargoDuplicadoException("La persona ya es presidente");
        }
        
        this.presidente = nuevoPresidente;
        this.eventosDominio.add(new CargoAsignado(id, nuevoPresidente.getId(), "presidente"));
    }
    
    public void asignarSecretario(Persona nuevoSecretario) {
        if (nuevoSecretario == null) {
            throw new IllegalArgumentException("El secretario no puede ser null");
        }
        if (nuevoSecretario.getCargo().esSecretario()) {
            throw new CargoDuplicadoException("La persona ya es secretario");
        }
        
        this.secretario = nuevoSecretario;
        this.eventosDominio.add(new CargoAsignado(id, nuevoSecretario.getId(), "secretario"));
    }
    
    public void asignarTesorero(Persona nuevoTesorero) {
        if (nuevoTesorero == null) {
            throw new IllegalArgumentException("El tesorero no puede ser null");
        }
        if (nuevoTesorero.getCargo().esTesorero()) {
            throw new CargoDuplicadoException("La persona ya es tesorero");
        }
        
        this.tesorero = nuevoTesorero;
        this.eventosDominio.add(new CargoAsignado(id, nuevoTesorero.getId(), "tesorero"));
    }
    
    public void actualizarEstadisticas(Estadisticas nuevasEstadisticas) {
        if (nuevasEstadisticas == null) {
            throw new IllegalArgumentException("Las estadísticas no pueden ser null");
        }
        
        this.estadisticas = nuevasEstadisticas;
        this.eventosDominio.add(new EstadisticaActualizada(id, nuevasEstadisticas));
    }
    
    public void cambiarNombre(Nombre nuevoNombre) {
        if (nuevoNombre == null) {
            throw new IllegalArgumentException("El nombre no puede ser null");
        }
        this.nombre = nuevoNombre;
    }
    
    public void cambiarEslogan(Eslogan nuevoEslogan) {
        if (nuevoEslogan == null) {
            throw new IllegalArgumentException("El eslogan no puede ser null");
        }
        this.eslogan = nuevoEslogan;
    }
    
    // Invariantes del dominio
    public boolean tieneEstructuraCompleta() {
        return presidente != null && secretario != null && tesorero != null;
    }
    
    public boolean tieneCargosAsignados() {
        return estadisticas.tieneCargos();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PartidoPolitico that = (PartidoPolitico) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "PartidoPolitico{" +
                "id=" + id +
                ", nombre=" + nombre +
                ", eslogan=" + eslogan +
                ", pais=" + pais +
                ", presidente=" + presidente +
                ", secretario=" + secretario +
                ", tesorero=" + tesorero +
                ", estadisticas=" + estadisticas +
                '}';
    }
}

