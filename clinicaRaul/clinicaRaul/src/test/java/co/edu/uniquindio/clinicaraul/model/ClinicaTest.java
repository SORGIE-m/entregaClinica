package co.edu.uniquindio.clinicaraul.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

class ClinicaTest {

    private Clinica clinica;
    private Mascota mascota1;
    private Mascota mascota2;
    private Persona persona1;
    private Persona persona2;
    private Propietario propietario1;
    private Propietario propietario2;
    private Veterinario veterinario1;
    private Veterinario veterinario2;
    private Cita cita1;
    private Cita cita2;
    private Consulta consulta1;
    private Consulta consulta2;
    private Personal personal1;
    private Personal personal2;

    @BeforeEach
    void setUp() {
        // Configuración inicial de la clínica
        clinica = new Clinica("Veterinaria Patitas");

        // Creación de propietarios
        propietario1 = new Propietario("Carlos Perez", "1001", "555-1234", "Calle 123");
        propietario2 = new Propietario("María Gómez", "1002", "555-5678", "Calle 456");

        // Creación de mascotas
        mascota1 = new Mascota("Firulais", "Labrador", 5, "M001", propietario1, Especie.PERRO);
        mascota2 = new Mascota("Michi", "Siamés", 3, "M002", propietario2, Especie.GATO);

        // Creación de personas
        persona1 = new Persona("Juan Rodriguez", "2001");
        persona2 = new Persona("Ana Torres", "2002");

        // Creación de veterinarios
        veterinario1 = new Veterinario("Dr. Raul", "V001", true, Especialidad.PEQUENIOS);
        veterinario2 = new Veterinario("Dra. Sofia", "V002", false, Especialidad.EXOTICOS);

        // Creación de citas
        cita1 = new Cita(LocalDate.of(2023, 10, 15), "Consultorio 1", mascota1, veterinario1);
        cita2 = new Cita(LocalDate.of(2023, 10, 16), "Consultorio 2", mascota2, veterinario2);

        // Creación de consultas
        consulta1 = new Consulta(LocalDate.of(2023, 10, 15), LocalTime.of(10, 0),
                "Chequeo anual", "Todo normal");
        consulta2 = new Consulta(LocalDate.of(2023, 10, 16), LocalTime.of(11, 30),
                "Vacunación", "Vacuna aplicada");

        // Creación de personal
        personal1 = new Personal("Luis Sanchez", "P001", "123456789");
        personal2 = new Personal("Laura Diaz", "P002", "987654321");

        // Agregar datos iniciales a la clínica
        clinica.getListMascotas().add(mascota1);
        clinica.getListPropietarios().add(propietario1);
        clinica.getListPersonas().add(persona1);
        clinica.getListVeterinarios().add(veterinario1);
        clinica.getListCitas().add(cita1);
        clinica.getListConsultas().add(consulta1);
        clinica.getListPersonal().add(personal1);
    }

    @Test
    @DisplayName("Agregar nueva mascota exitosamente")
    void agregarMascotaExitosaTest() {
        // Intentar agregar una mascota que no existe en el sistema
        boolean resultado = clinica.agregarMascota("M002");
        assertTrue(resultado);
        assertEquals(2, clinica.getListMascotas().size());
    }

    @Test
    @DisplayName("Fallo al agregar mascota duplicada")
    void agregarMascotaDuplicadaTest() {
        // Intentar agregar una mascota que ya existe
        boolean resultado = clinica.agregarMascota("M001");
        assertFalse(resultado);
        assertEquals(1, clinica.getListMascotas().size());
    }

    @Test
    @DisplayName("Agregar nueva persona exitosamente")
    void agregarPersonaExitosaTest() {
        boolean resultado = clinica.agregarPersona("2002");
        assertTrue(resultado);
        assertEquals(2, clinica.getListPersonas().size());
    }

    @Test
    @DisplayName("Fallo al agregar persona duplicada")
    void agregarPersonaDuplicadaTest() {
        boolean resultado = clinica.agregarPersona("2001");
        assertFalse(resultado);
        assertEquals(1, clinica.getListPersonas().size());
    }

    @Test
    @DisplayName("Agregar nuevo propietario exitosamente")
    void agregarPropietarioExitosaTest() {
        boolean resultado = clinica.agregarPropietario("1002");
        assertTrue(resultado);
        assertEquals(2, clinica.getListPropietarios().size());
    }

    @Test
    @DisplayName("Fallo al agregar propietario duplicado")
    void agregarPropietarioDuplicadoTest() {
        boolean resultado = clinica.agregarPropietario("1001");
        assertFalse(resultado);
        assertEquals(1, clinica.getListPropietarios().size());
    }

    @Test
    @DisplayName("Agregar nuevo veterinario exitosamente")
    void agregarVeterinarioExitosaTest() {
        boolean resultado = clinica.agregarVeterinario("V002");
        assertTrue(resultado);
        assertEquals(2, clinica.getListVeterinarios().size());
    }

    @Test
    @DisplayName("Fallo al agregar veterinario duplicado")
    void agregarVeterinarioDuplicadoTest() {
        boolean resultado = clinica.agregarVeterinario("V001");
        assertFalse(resultado);
        assertEquals(1, clinica.getListVeterinarios().size());
    }

    @Test
    @DisplayName("Agregar nueva consulta exitosamente")
    void agregarConsultaExitosaTest() {
        boolean resultado = clinica.agregarConsulta(consulta2);
        assertTrue(resultado);
        assertEquals(2, clinica.getListConsultas().size());
    }

    @Test
    @DisplayName("Buscar personal existente")
    void buscarPersonalExistenteTest() {
        boolean resultado = clinica.buscarPersonal("P001","Luis Sanchez");
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Buscar personal no existente")
    void buscarPersonalNoExistenteTest() {
        boolean resultado = clinica.buscarPersonal("P999","Juancho Guti");
        assertFalse(resultado);
    }


    @Test
    @DisplayName("Agregar elementos a listas directamente")
    void agregarElementosDirectamenteTest() {
        // Agregar elementos directamente a las listas
        clinica.getListMascotas().add(mascota2);
        clinica.getListPersonas().add(persona2);
        clinica.getListPropietarios().add(propietario2);
        clinica.getListVeterinarios().add(veterinario2);
        clinica.getListCitas().add(cita2);
        clinica.getListConsultas().add(consulta2);
        clinica.getListPersonal().add(personal2);

        // Verificar que los elementos se agregaron correctamente
        assertEquals(2, clinica.getListMascotas().size());
        assertEquals(2, clinica.getListPersonas().size());
        assertEquals(2, clinica.getListPropietarios().size());
        assertEquals(2, clinica.getListVeterinarios().size());
        assertEquals(2, clinica.getListCitas().size());
        assertEquals(2, clinica.getListConsultas().size());
        assertEquals(2, clinica.getListPersonal().size());
    }
}