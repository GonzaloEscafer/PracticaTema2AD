package com.gef.hotel.Principal;

import com.gef.hotel.persistencia.ClientePersistenciaGEF;

public class TestHotelGEF {

    public static void main(String[] args) {

        System.out.println("Crear Clientes");
        // Crear 3 clientes

        System.out.println("Cliente 1 creado: " + ClientePersistenciaGEF.crearCliente("Gonzalo", "Escañuela", "gonzalo@mail.com", "12345678A", "1234"));
        System.out.println("Cliente 2 creado: " + ClientePersistenciaGEF.crearCliente("Gema", "Gemona", "gema@mail.com", "87654321B", "4321"));
        System.out.println("Cliente 3 creado: " + ClientePersistenciaGEF.crearCliente("Raúl", "Raúlez", "Raul@mail.com", "11223344C", "1122"));

        System.out.println("Leer campos");
        // Leer algunos campos

        System.out.println("Email Gonzalo: " + ClientePersistenciaGEF.leerCliente(1, "email"));
        System.out.println("DNI Gema: " + ClientePersistenciaGEF.leerCliente(2, "dni"));
        System.out.println("Nombre Raúl: " + ClientePersistenciaGEF.leerCliente(3, "nombre"));

        System.out.println("Actualizar");
        // Actualizar el email de Gonzalo
        boolean actualizado = ClientePersistenciaGEF.actualizarCliente(1, "email", "gonzalo.nuevo@mail.com");
        System.out.println("Email Gonzalo actualizado: " + actualizado);

       

        System.out.println("Eliminar clientes");
        // Eliminar a Raul
        boolean eliminado = ClientePersistenciaGEF.eliminarCliente(3);
        System.out.println("Cliente Raúl eliminado: " + eliminado);

        // Intentar leer el nombre de Raul
       
        System.out.println("Nombre Raul después de eliminar: " + ClientePersistenciaGEF.leerCliente(3, "nombre"));
    }
}
