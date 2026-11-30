# RetroGaming Manager

## Sencillez del código Java

- Usa tipos explícitos, llamadas directas, condicionales claros y bucles simples. Evita métodos complicados, abstracciones innecesarias y comentarios que repitan lo que ya dice el código.
- Reserva el argumento `evt` para los eventos que genera NetBeans. Los eventos deben llamar a los metodos de la aplicacion sin pasarles `evt`.
- Nunca uses lambdas, referencias a métodos (`::`), `var`, `static`, `final`, bloques `try` o `catch` de ningún tipo, `split()` ni `removeIf()`.
- Nunca uses la clase `java.util.Arrays` ni sus métodos, incluidos `Arrays.sort()` y `Arrays.copyOf()`. Si hace falta recorrer, copiar u ordenar un arreglo, usa bucles simples.
- Usa bucles `for` con índice. Nunca uses `:` para recorrer elementos, `equalsIgnoreCase()`, `compareToIgnoreCase()`, `ArrayList`, `trim()`, `strip()` ni `isEmpty()`.
- Usa el texto ingresado directamente. No uses `quitarEspacios()`, `substring()` ni conversiones de mayusculas o minusculas para comparar.
- Nunca uses `charAt()`, `startsWith()`, `indexOf()`, `toCharArray()`, `String.codePointAt()`, `Character.charCount()` ni `chars().toArray()`.
- Nunca uses `Math.abs()`. Para mostrar dos decimales, usa solo `%.2f`. Limita el parsing a las clases de ventanas.
- Nunca uses `getSelectedRow()`, `getValueAt()`, `isDisplayable()` ni `dispose()`.
- Nunca uses `Double.isFinite()`, `isSelected()`, `clearSelection()`, `requestFocus()`, `rowAtPoint()`, `getMinSelectionIndex()` ni `String.getChars()`.
- Usa `getSelectedIndex()` y `getSelectedItem()` solo en `JComboBox`. Evita expresiones regulares (`Pattern.compile()`, `matcher()`, `matches()` y `group()`), la clase `OpcionCombo`, `getSelection()` y `removeRowSelectionInterval()`.
- Nunca uses `BigDecimal`, `isRowSelected()`, `getSelectedObjects()` ni `getBytes()`. Convierte los precios ingresados a `double` con `Double.parseDouble()` y los enteros con `Integer.parseInt()`, dentro de cada ventana. No compruebes si una fila de tabla esta seleccionada.

- Configura las propiedades visuales estáticas de Swing (fuentes, colores, bordes, imágenes y tamaños) en **Design** de NetBeans o en el archivo `.form`. El `.form` es la fuente de verdad del diseño.
- Mantén esas asignaciones dentro del bloque plegado **Generated Code** que sincroniza el formulario con Java. Evita duplicarlas en constructores, métodos auxiliares u otras secciones editables de **Source**. Reserva esas secciones para la lógica y los valores que se calculan al ejecutar el formulario.
- Para las tablas, sigue el ejemplo PprincipalSemana13S2 (2).zip de la profesora. Define una JTable vacía con sus columnas fijas en el .form. La ventana obtiene el DefaultTableModel con getModel() después de initComponents(), limpia las filas con setNumRows(0) y arma cada Object[] antes de llamar a addRow(fila). Las clases de gestión y reporte entregan datos y cálculos. Las filas se crean en la ventana. Para conjuntos de columnas distintos, usa tablas definidas en el formulario.

## Visibilidad en las jerarquías del proyecto

- En las clases propias que sirven de padre, declara los atributos como `protected` y los métodos y constructores como `public`.
- En las clases hijas que no tienen subclases, declara sus atributos propios como `private` y sus métodos y constructores como `public`.
- Cuando una clase es hija y también es padre, como `Clientes`, aplica la regla de clase padre a sus atributos propios. Los miembros generados por NetBeans en las ventanas Swing siguen la visibilidad del formulario.

## Diseño aprobado del login y el menú

Usa `Login.form` y `MenuPrincipal.form` como referencia visual al adaptar las demás ventanas. Conserva el diseño de estas dos pantallas salvo que la usuaria pida cambiarlo.

- **Estilo común.** Tipografía Century Gothic del sistema, fondos oscuros VHS/CRT, texto crema `#FCF5E0` y acentos amarillos `#FDD818`.
- **Login.** `fondo-login-crt.png` contiene el logo, las líneas de barrido y el halo de **Ingresar**. Etiquetas crema en Century Gothic regular 14, campos crema claro `#FBEDC5` en Century Gothic regular 13 y botón amarillo con texto oscuro en Century Gothic negrita 14.
- **Menú principal.** Fondo `bg-pequeno.png` de 457 × 333 px en un `JLabel` detrás del contenido, en `(0, 0)` y con tamaño preferido. `pack()` ajusta el interior de la ventana al fondo y el panel de botones es transparente. Bienvenida crema en Century Gothic negrita 21 y rol amarillo en Century Gothic regular 13.
- **Botones del menú.** Dos columnas que se ajustan a las opciones visibles de cada rol. Botones de 196 × 38 en Century Gothic negrita 13, con fondo carbón `#191816`, texto crema y `SoftBevelBorder` elevado. **Cerrar sesión** usa texto amarillo sobre fondo `#2E260C`. Replica ese borde en los demás formularios.
