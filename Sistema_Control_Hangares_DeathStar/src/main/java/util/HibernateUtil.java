/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
/**
 *
 * @author DAM2P
 */
public class HibernateUtil {
    
    private static final SessionFactory sessionFactory = construir();
    
    
    private static SessionFactory construir(){
        try {
            return new Configuration().configure().buildSessionFactory();
            
        } catch (HibernateException ex) {
            System.err.println("Fallo al inicializar SessionFactory de Hibernate");
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    
    public static SessionFactory getSessionFactory(){
        return sessionFactory;
    }
    
    public static void cerrar(){
        if(sessionFactory != null && !sessionFactory.isClosed())
            sessionFactory.close();
        
        System.out.println("SessionFactory cerrada correctamente");
    }
}
