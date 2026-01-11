package com.example.pacientes.config;

import com.example.pacientes.entity.DafTiposIdentificacion;
import com.example.pacientes.entity.MgmPacientes;
import com.example.pacientes.repository.DafTiposIdentificacionRepository;
import com.example.pacientes.repository.MgmPacientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DafTiposIdentificacionRepository tipoIdentificacionRepository;

    @Autowired
    private MgmPacientesRepository pacienteRepository;

    @Override
    public void run(String... args) throws Exception {
        if (tipoIdentificacionRepository.count() == 0) {
            List<DafTiposIdentificacion> tipos = List.of(
                    new DafTiposIdentificacion("CC", "Cédula de Ciudadanía", "A"),
                    new DafTiposIdentificacion("CE", "Cédula de Extranjería", "A"),
                    new DafTiposIdentificacion("TI", "Tarjeta de Identidad", "A"),
                    new DafTiposIdentificacion("PA", "Pasaporte", "A")
            );
            tipoIdentificacionRepository.saveAll(tipos);
            System.out.println("Tipos de identificación insertados");
        }

        if (pacienteRepository.count() == 0) {
            MgmPacientes paciente1 = new MgmPacientes();
            paciente1.setCodigoTipoIdentificacion("CC");
            paciente1.setNumeroIdentificacion("1234567890");
            paciente1.setPrimerNombre("Juan");
            paciente1.setSegundoNombre("Carlos");
            paciente1.setPrimerApellido("Pérez");
            paciente1.setSegundoApellido("García");
            paciente1.setEmail("juan.perez@example.com");
            paciente1.setEstado("A");
            paciente1.setFechaIngreso(new Date());
            paciente1.setUsuarioIngreso("SYSTEM");
            paciente1.generarNombreCompleto();

            MgmPacientes paciente2 = new MgmPacientes();
            paciente2.setCodigoTipoIdentificacion("CE");
            paciente2.setNumeroIdentificacion("9876543210");
            paciente2.setPrimerNombre("María");
            paciente2.setPrimerApellido("González");
            paciente2.setSegundoApellido("López");
            paciente2.setEmail("maria.gonzalez@example.com");
            paciente2.setEstado("A");
            paciente2.setFechaIngreso(new Date());
            paciente2.setUsuarioIngreso("SYSTEM");
            paciente2.generarNombreCompleto();

            pacienteRepository.saveAll(List.of(paciente1, paciente2));
            System.out.println("Pacientes de ejemplo insertados");
        }
    }
}

