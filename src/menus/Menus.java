package menus;

public class Menus {
    public static void mostrarMenuPrincipal() {
        System.out.println("\n===== LOS POLLOS HERMANOS =====");
        System.out.println("1. Almacenes");
        System.out.println("2. Vehículos");
        System.out.println("3. Sucursales");
        System.out.println("0. Salir");
        System.out.print("Ingresa una opción: ");
    }

    public static void mostrarMenuAlmacenes() {
        System.out.println("\n===== ALMACENES =====");
        System.out.println("1. Registrar almacén");
        System.out.println("2. Mostrar almacenes");
        System.out.println("3. Registrar artículo");
        System.out.println("4. Consultar inventario");
        System.out.println("5. Actualizar artículo");
        System.out.println("6. Buscar artículo en todos los almacenes");
        System.out.println("0. Regresar");
        System.out.print("Ingresa una opción: ");
    }

    public static void mostrarMenuVehiculos() {
        System.out.println("\n===== VEHICULOS =====");
        System.out.println("1. Registrar vehículo");
        System.out.println("2. Mostrar vehículos");
        System.out.println("3. Consultar vehículo");
        System.out.println("4. Actualizar vehículo");
        System.out.println("0. Regresar");
        System.out.print("Ingresa una opción: ");
    }

    public static void mostrarMenuSucursales() {
        System.out.println("\n===== SUCURSALES =====");
        System.out.println("1. Registrar sucursal");
        System.out.println("2. Consultar sucursal");
        System.out.println("3. Mostrar sucursales en orden alfabético");
        System.out.println("4. Sumar ingresos");
        System.out.println("5. Actualizar sucursal");
        System.out.println("0. Regresar");
        System.out.print("Ingresa una opción: ");
    }

    public static void mostrarMenuEspecias() {
        System.out.println("\n===== ESPECIAS =====");
        System.out.println("1. Consultar kilogramos");
        System.out.println("2. Actualizar kilogramos");
        System.out.println("3. Registrar venta");
        System.out.println("4. Mostrar ventas recientes");
        System.out.println("5. Eliminar venta");
        System.out.println("6. Sumar ganancias");
        System.out.println("0. Regresar");
        System.out.print("Ingresa una opción: ");
    }
}
