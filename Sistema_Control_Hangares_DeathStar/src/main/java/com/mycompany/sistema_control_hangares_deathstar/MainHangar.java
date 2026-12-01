/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistema_control_hangares_deathstar;

import clases.Nave;
import java.util.List;
import util.HibernateUtil;

/**
 *
 * @author DAM2P
 */
public class MainHangar {

    public static void main(String[] args) {
         HangarControl control = new HangarControl();

        try {
            // 1. Creamos la nave (estado transitorio: todavia no esta en la BD) y la registramos
            Nave nave = new Nave("TIE Interceptor", "TI-v2", 1, "Critico");
            control.registrarNuevaNave(nave);
            // Tras el persist, Hibernate ya le ha puesto el id
            System.out.println("Nave registrada: " + nave);

            // 2. Simulamos la reparacion: pasamos el estado a "Estable"
            control.actualizarEstadoNave(nave.getId(), "Estable");
            System.out.println("Nave " + nave.getId() + " reparada, estado nuevo: Estable");

            // 3. Listamos todos los cazas del modelo TI-v2
            List<Nave> cazas = control.obtenerCazasPorModelo("TI-v2");
            System.out.println("Cazas del modelo TI-v2 encontrados: " + cazas.size());
            for (Nave n : cazas) {
                System.out.println(" - " + n);
            }
        } finally {
            // Cerramos Hibernate al terminar
            HibernateUtil.cerrar();
        }
    }
}
