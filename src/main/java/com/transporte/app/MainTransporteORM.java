package com.transporte.app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class MainTransporteORM {
    public static void main(String[] args) {
        // Usamos exactamente el nombre de tu persistencia
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TransporteUnidad1");
        EntityManager em = emf.createEntityManager();

        try {
            // ====================================================================
            // 1. CREACIÓN DE DATOS DE PRUEBA (Para poder consultar algo)
            // ====================================================================
            em.getTransaction().begin();

            Marca marca1 = new Marca();
            marca1.setNombreMarca("Mercedes-Benz");
            em.persist(marca1);

            Ruta ruta1 = new Ruta();
            ruta1.setNombreRuta("Ruta A");
            ruta1.setOrigen("Terminal Sur");
            ruta1.setDestino("Centro");
            em.persist(ruta1);

            Vehiculo bus = new Vehiculo();
            bus.setTipo("Bus");
            bus.setPlaca("PBA-1234");
            bus.setCapacidadPasajeros(45);
            bus.setMarca(marca1); // Asignamos la relación 1:N
            bus.setRuta(ruta1);   // Asignamos la relación 1:N
            em.persist(bus);

            Conductor conductor = new Conductor();
            conductor.setNombreCompleto("Juan Perez");
            conductor.setLicencia("LIC-001");
            conductor.setVehiculo(bus); // Asignamos la relación 1:1
            em.persist(conductor);

            em.getTransaction().commit();
            System.out.println("-> Datos de prueba generados en MySQL.\n");

            // ====================================================================
            // 2. CONSULTAS JPQL 
            // ====================================================================

            // --- CONSULTA 1: Vehículos por ruta ordenados por capacidad ---
            System.out.println("--- CONSULTA 1: Vehículos en Ruta A ---");
            String jpql1 = "SELECT v FROM Vehiculo v WHERE v.ruta.nombreRuta = :nombreRuta ORDER BY v.capacidadPasajeros DESC";
            TypedQuery<Vehiculo> query1 = em.createQuery(jpql1, Vehiculo.class);
            query1.setParameter("nombreRuta", "Ruta A");
            query1.setFirstResult(0); // Paginación: inicio
            query1.setMaxResults(5);  // Paginación: límite
            
            List<Vehiculo> vehiculosRuta = query1.getResultList();
            for (Vehiculo v : vehiculosRuta) {
                System.out.println("Placa: " + v.getPlaca() + " | Capacidad: " + v.getCapacidadPasajeros());
            }

            // --- CONSULTA 2: Conductores por marca de vehículo ---
            System.out.println("\n--- CONSULTA 2: Conductores de Mercedes-Benz ---");
            String jpql2 = "SELECT c FROM Conductor c JOIN c.vehiculo v WHERE v.marca.nombreMarca = :nombreMarca ORDER BY c.nombreCompleto ASC";
            TypedQuery<Conductor> query2 = em.createQuery(jpql2, Conductor.class);
            query2.setParameter("nombreMarca", "Mercedes-Benz");
            query2.setFirstResult(0);
            query2.setMaxResults(5);
            
            List<Conductor> conductores = query2.getResultList();
            for (Conductor c : conductores) {
                System.out.println("Conductor: " + c.getNombreCompleto() + " | Licencia: " + c.getLicencia());
            }

            // --- CONSULTA 3: Rutas por origen ---
            System.out.println("\n--- CONSULTA 3: Rutas desde Terminal Sur ---");
            String jpql3 = "SELECT r FROM Ruta r WHERE r.origen = :origen ORDER BY r.nombreRuta ASC";
            TypedQuery<Ruta> query3 = em.createQuery(jpql3, Ruta.class);
            query3.setParameter("origen", "Terminal Sur");
            query3.setFirstResult(0);
            query3.setMaxResults(5);
            
            List<Ruta> rutas = query3.getResultList();
            for (Ruta r : rutas) {
                System.out.println("Ruta: " + r.getNombreRuta() + " | Destino: " + r.getDestino());
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}