package org.example;

import org.example.entidades.Alumno;
import org.example.entidades.Producto;
import org.example.entidades.Libro;
import org.example.entidades.Empleado;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // --- Caso Práctico 1: Alumnos ---
        List<Alumno> alumnos = List.of(
                new Alumno("Ana", 9.5, "Java"),
                new Alumno("Luis", 6.8, "Python"),
                new Alumno("Carlos", 8.0, "Java"),
                new Alumno("Elena", 7.2, "JavaScript"),
                new Alumno("Pedro", 4.5, "Python"),
                new Alumno("Sofia", 10.0, "Java")
        );

        System.out.println("--- Caso Práctico 1: Alumnos ---");

        System.out.println("\n1. Aprobados (>= 7), Mayúsculas y Ordenados:");
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .toList();
        System.out.println(aprobados);

        System.out.println("\n2. Promedio General de Notas:");
        double promedioGeneralAlumnos = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("Promedio general: " + promedioGeneralAlumnos);

        System.out.println("\n3. Agrupar Alumnos por Curso:");
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));

        alumnosPorCurso.forEach((curso, lista) -> {
            System.out.println("Curso: " + curso);
            lista.forEach(System.out::println);
        });

        System.out.println("\n4. Top 3 Mejores Alumnos (por Nota):");
        List<Alumno> top3Alumnos = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
        System.out.println(top3Alumnos);

        // --- Caso Práctico 2: Productos ---
        List<Producto> productos = List.of(
                new Producto("Monitor", "Electrónica", 250.0, 15),
                new Producto("Teclado", "Electrónica", 80.0, 30),
                new Producto("Silla", "Hogar", 180.0, 10),
                new Producto("Mesa", "Hogar", 320.0, 5),
                new Producto("Mouse", "Electrónica", 45.0, 50)
        );

        System.out.println("\n--- Caso Práctico 2: Productos ---");

        System.out.println("\n1. Productos > 100, ordenados por precio (desc):");
        List<Producto> productosCaros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
        System.out.println(productosCaros);

        System.out.println("\n2. Stock total por categoría:");
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        System.out.println(stockPorCategoria);

        System.out.println("\n3. String de productos (nombre y precio) separados por ';':");
        String reporteProductos = productos.stream()
                .map(p -> p.getNombre() + ": $" + p.getPrecio())
                .collect(Collectors.joining("; "));
        System.out.println(reporteProductos);

        System.out.println("\n4. Precio promedio general y por categoría:");
        double promedioGeneralProductos = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
        System.out.println("Promedio General: " + promedioGeneralProductos);

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("Promedio por Categoría: " + promedioPorCategoria);

        // --- Caso Práctico 3: Libros ---
        List<Libro> libros = List.of(
                new Libro("El Aleph", "Borges", 150, 25.0),
                new Libro("Cien Años de Soledad", "García Márquez", 450, 40.0),
                new Libro("Fundación", "Asimov", 280, 30.0),
                new Libro("Rayuela", "Cortázar", 550, 45.0),
                new Libro("Ficciones", "Borges", 200, 28.0)
        );

        System.out.println("\n--- Caso Práctico 3: Libros ---");

        System.out.println("\n1. Títulos de libros con > 300 páginas (ordenados):");
        List<String> titulosLargos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();
        System.out.println(titulosLargos);

        System.out.println("\n2. Promedio de páginas:");
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);
        System.out.println("Promedio de páginas: " + promedioPaginas);

        System.out.println("\n3. Libros por autor (conteo):");
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println(librosPorAutor);

        System.out.println("\n4. Libro más caro:");
        Optional<Libro> libroMasCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio));
        libroMasCaro.ifPresent(libro -> System.out.println("Libro más caro: " + libro));

        // --- Caso Práctico 4: Empleados ---
        List<Empleado> empleados = List.of(
                new Empleado("Juan", "Ventas", 2100, 35),
                new Empleado("Maria", "IT", 2800, 28),
                new Empleado("Pedro", "Ventas", 1900, 42),
                new Empleado("Ana", "Marketing", 2300, 25),
                new Empleado("Carlos", "IT", 3200, 30),
                new Empleado("Alvaro Moreno", "IT", 2900, 32),
                new Empleado("Jennifer Araya Tejo", "Marketing", 2400, 26)
        );

        System.out.println("\n--- Caso Práctico 4: Empleados ---");

        System.out.println("\n1. Empleados con salario > 2000 (ordenados por salario desc):");
        List<Empleado> empleadosSalarioAlto = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .toList();
        System.out.println(empleadosSalarioAlto);

        System.out.println("\n2. Salario promedio general:");
        double salarioPromedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);
        System.out.println("Salario promedio: " + salarioPromedio);

        System.out.println("\n3. Suma de salarios por departamento:");
        Map<String, Double> sumaSalariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        System.out.println(sumaSalariosPorDepto);

        System.out.println("\n4. Nombres de los 2 empleados más jóvenes:");
        List<String> empleadosMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();
        System.out.println(empleadosMasJovenes);
    }
}