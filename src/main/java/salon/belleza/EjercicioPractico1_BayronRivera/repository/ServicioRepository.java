/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package salon.belleza.EjercicioPractico1_BayronRivera.repository;

/**
 *
 * @author bayro
 */
import org.springframework.data.jpa.repository.JpaRepository;
import salon.belleza.EjercicioPractico1_BayronRivera.domain.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

}
