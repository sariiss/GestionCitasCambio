package com.sena.GestionCitas.service.implementacion;

import com.sena.GestionCitas.DTO.DoctorDTO;
import com.sena.GestionCitas.entity.Doctor;
import com.sena.GestionCitas.entity.Especialidad;
import com.sena.GestionCitas.repository.DoctorRepository;
import com.sena.GestionCitas.repository.EspecialidadRepository;
import com.sena.GestionCitas.service.DoctorService;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final EspecialidadRepository especialidadRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository, EspecialidadRepository especialidadRepository) {
        this.doctorRepository = doctorRepository;
        this.especialidadRepository = especialidadRepository;
    }

    @Override
    public Doctor registrar(Doctor doctor) {
        // Validar que la especialidad exista
        Especialidad especialidad = especialidadRepository.findById(
                doctor.getEspecialidad().getEspecialidad_id()
        ).orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));

        doctor.setEspecialidad(especialidad);
        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor registrar(DoctorDTO doctor) {
        return null;
    }

    @Override
    public List<Doctor> listar() {
        return doctorRepository.findAll();
    }

    @Override
    public Optional<Doctor> buscarPorId(Long id) {
        return doctorRepository.findById(id);
    }

    @Override
    public Doctor actualizar(Long id, Doctor doctor) {
        Doctor doctorExistente = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));

        doctorExistente.setNombre(doctor.getNombre());
        doctorExistente.setCorreo(doctor.getCorreo());
        doctorExistente.setTelefono(doctor.getTelefono());
        doctorExistente.setTarjetaProfesional(doctor.getTarjetaProfesional());

        if (doctor.getEspecialidad() != null) {
            Especialidad especialidad = especialidadRepository.findById(
                    doctor.getEspecialidad().getEspecialidad_id()
            ).orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
            doctorExistente.setEspecialidad(especialidad);
        }

        return doctorRepository.save(doctorExistente);
    }

    @Override
    public void eliminar(Long id) {
        doctorRepository.deleteById(id);
    }

    
    public Doctor registrarConDTO(DoctorDTO dto) {

        Especialidad especialidad = especialidadRepository.findById(dto.getEspecialidadId())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));

        Doctor doctor = new Doctor();
        doctor.setNombre(dto.getNombre());
        doctor.setTarjetaProfesional(dto.getTarjetaProfesional());
        doctor.setTelefono(dto.getTelefono());
        doctor.setCorreo(dto.getCorreo());
        doctor.setEspecialidad(especialidad);

        return doctorRepository.save(doctor);
    }

}
