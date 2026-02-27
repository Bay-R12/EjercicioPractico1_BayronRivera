/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package salon.belleza.EjercicioPractico1_BayronRivera.services;

/**
 *
 * @author bayro
 */
import java.util.List;
import salon.belleza.EjercicioPractico1_BayronRivera.domain.Categoria;

public interface CategoriaService {

    List<Categoria> listar();

    void guardar(Categoria categoria);

    void eliminar(Integer id);

    Categoria buscarPorId(Integer id);
}
