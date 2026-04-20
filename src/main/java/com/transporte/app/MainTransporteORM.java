package com.transporte.app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class MainTransporteORM {
    public static void main(String[] args) {
        // Iniciamos la conexión con la base de datos de XAMPP
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TransporteUnidad1");
        EntityManager em = emf.createEntityManager();

        try {
            // 1. CREATE: Guardar un bus y un taxi
            em.getTransaction().begin();
            Vehiculo bus = new Vehiculo("Bus", "Mercedes-Benz", "PBA-1234", 40);
            Vehiculo taxi = new Vehiculo("Taxi", "Kia", "GCA-9876", 4);
            em.persist(bus);
            em.persist(taxi);
            em.getTransaction().commit();
            System.out.println("-> Vehículos guardados en XAMPP con éxito.");

            // 2. READ: Ver la lista en consola
            List<Vehiculo> lista = em.createQuery("FROM Vehiculo", Vehiculo.class).getResultList();
            System.out.println("\n--- LISTA DE TRANSPORTE PÚBLICO ---");
            for (Vehiculo v : lista) {
                System.out.println(v.getTipo() + " " + v.getMarca() + " | Placa: " + v.getPlaca());
            }

            // 3. UPDATE: Cambiar capacidad al bus
            em.getTransaction().begin();
            bus.setCapacidadPasajeros(45);
            em.merge(bus);
            em.getTransaction().commit();
            System.out.println("\n-> Capacidad del bus actualizada a 45.");

            // 4. DELETE: Eliminar el taxi
            em.getTransaction().begin();
            em.remove(em.contains(taxi) ? taxi : em.merge(taxi));
            em.getTransaction().commit();
            System.out.println("-> Taxi eliminado (dado de baja).");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}