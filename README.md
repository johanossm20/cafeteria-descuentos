# Cafetería - Gestión de descuentos (EA4 Proyecto integrador)

Aplicación de escritorio en Java (Swing + JDBC/SQLite) que calcula el descuento de un pedido de la cafetería.
Si el total es mayor a $10 se aplica 15 % de descuento; si no, 0 %.

## Estructura
- `src/cafeteria/modelo`: Producto (abstracta), Bebida, Comida, Pedido
- `src/cafeteria/descuento`: ReglaDescuento, CalculadoraDescuento (interfaz funcional), DescuentoPorMonto (lambda)
- `src/cafeteria/persistencia`: ConexionBD (JDBC con try-with-resources)
- `src/cafeteria/vista`: VentanaPrincipal (Swing)
- `lib/sqlite-jdbc.jar`: driver JDBC de SQLite

## Compilar y ejecutar (Windows)
```
mkdir out
javac -d out -cp lib/sqlite-jdbc.jar src/cafeteria/modelo/*.java src/cafeteria/descuento/*.java src/cafeteria/persistencia/*.java src/cafeteria/vista/*.java src/cafeteria/Main.java
java -cp "out;lib/sqlite-jdbc.jar" cafeteria.Main
```
En Linux o macOS cambia el `;` por `:` en el classpath.
