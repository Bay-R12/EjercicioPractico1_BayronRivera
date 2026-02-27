/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package salon.belleza.EjercicioPractico1_BayronRivera.services;
import java.util.List;
import salon.belleza.EjercicioPractico1_BayronRivera.domain.Servicio;
/**
 *
 * @author bayro
 */
public interface ServicioService {

    List<Servicio> listar();

    void guardar(Servicio servicio);

    void eliminar(Integer id);

    Servicio buscarPorId(Integer id);
}
