| Qué se guarda | Cómo entra | Cómo sale | Estructura | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales | Configuración | Retirada lógica (no incluida en el núcleo) | Lista | Cola: buscar un código no debe consumir elementos. |
| Unidades de un canal | Al final al reponer | Al principio al vender | Cola | Pila: vendería primero las nuevas. |
| Monedas de cada tubo | Al confirmar o cargar | Por la cima al devolver cambio | Pila | Cola: no importa la antigüedad de las monedas. |
| Monedas pendientes | Al insertar | Por la cima al cancelar o confirmar | Pila | Cola: no permite recuperar primero la última moneda sin recorrerla. |
| Tubos | Configuración inicial | No se retiran durante el uso | Lista | Pila: dificulta localizar una denominación sin modificar el contenido. |
| Recaudación | Excedentes al confirmar | Vaciado de mantenimiento (fuera del núcleo) | Pila | Cola: no se necesita orden cronológico. |
| Resultado de tarjeta | Simulación de autorización | Se consume al decidir la venta | Estado enumerado (dato, no colección) | Pila: solo interesa un resultado por intento. |
| Historial | Al final tras cada venta | Consulta cronológica sin retirar | Lista | Pila: invierte el orden cronológico. |
| Menú | Al configurar canales | Consulta jerárquica | Árbol | Lista plana: no refleja la relación categoría-producto. |