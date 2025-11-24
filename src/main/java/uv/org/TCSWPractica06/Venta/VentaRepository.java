/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package uv.org.TCSWPractica06.Venta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author Sammy Guergachi <sguergachi at gmail.com>
 */
public interface VentaRepository extends JpaRepository<Venta, Long> {
    
}
