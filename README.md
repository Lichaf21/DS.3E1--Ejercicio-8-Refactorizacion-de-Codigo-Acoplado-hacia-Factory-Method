# DS.3E1--Ejercicio-8-Refactorizacion-de-Codigo-Acoplado-hacia-Factory-Method

**Explicación y Razonamiento de la Solución:**

&gt; **Razonamiento:** Para eliminar los bloques condicionales anidados (`if/else` o `switch`) distribuidos en la aplicación heredada y aplicar Inversión de Control (IoC), se refactoriza hacia el patrón **Factory Method**:

* **Interfaz de Producto (** **CompresorArchivo** **):** Estandariza la operación de compresión de archivos sin exponer detalles técnicos al cliente.
* **Productos Concretos (** **CompresorZIP** **,** **CompresorTAR** **,** **CompresorGZ** **):** Contienen el algoritmo especializado de cada formato de compresión.
* **Creador Abstracto (** **FabricaCompresor** **):** Reemplaza las bifurcaciones condicionales rígidas del código heredado definiendo el método de fábrica y la invocación polimórfica de compresión.
* **Creadores Concretos:** Separan la lógica de selección de la lógica de compresión propiamente dicha, garantizando el principio de responsabilidad única (SRP).

* <img width="1280" height="270" alt="captura" src="https://github.com/user-attachments/assets/dd02ca4a-dd71-4ecb-9d64-eb6090fded06" />
