/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistema_control_hangares_deathstar;

import clases.Nave;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
/**
 *
 * @author DAM2P
 */
public class HangarControl {
    
    /**
     * Guarda una nave nueva en la base de datos.
     * Si algo falla, se deshace la transaccion (rollback).
     */
    public void registrarNuevaNave(Nave nave) {
        Transaction tx = null;
        // El try-with-resources cierra la sesion solo al terminar
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();   // abrimos la transaccion
            session.persist(nave);             // la nave pasa de transitoria a persistente
            tx.commit();                       // confirmamos los cambios
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();                 // algo ha fallado, deshacemos todo
            }
            System.err.println("Error al registrar la nave: " + e.getMessage());
        }
    }

    /**
     * Cambia el estado de una nave que ya existe.
     * No hace falta llamar a update(): al ser persistente, Hibernate detecta
     * el cambio y lo guarda solo cuando se hace el commit.
     */
    public void actualizarEstadoNave(int idNave, String nuevoEstado) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // Buscamos la nave por su clave primaria
            Nave nave = session.get(Nave.class, idNave);

            if (nave != null) {
                nave.setEstado(nuevoEstado);   // solo cambiamos el objeto
            } else {
                System.out.println("No existe ninguna nave con id " + idNave);
            }

            tx.commit();                       // aqui se lanza el UPDATE
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error al actualizar la nave: " + e.getMessage());
        }
    }

    /**
     * Devuelve todas las naves de un modelo concreto usando una consulta HQL.
     */
    public List<Nave> obtenerCazasPorModelo(String modeloBuscado) {
        List<Nave> resultado = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL con parametro con nombre (:modelo) para evitar inyeccion SQL
            resultado = session.createQuery("FROM Nave n WHERE n.modelo = :modelo", Nave.class).setParameter("modelo", modeloBuscado).list();
        } catch (Exception e) {
            System.err.println("Error al buscar naves por modelo: " + e.getMessage());
        }
        return resultado;
    }
}
