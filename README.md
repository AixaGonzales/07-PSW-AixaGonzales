# 07_PSW_AixaGonzales

## Actividad 1: Pruebas de Estudiante (`EstudianteTest`)

### 1. Métodos Probados y Casos de Prueba

#### A. `calcularPromedio()`
| Caso | Notas | Resultado Esperado |
| :--- | :--- | :--- |
| Caso 1 | 15, 14, 16 | 15.0 |
| Caso 2 | 10, 12, 14 | 12.0 |
| Caso 3 | 20, 18, 16 | 18.0 |

#### B. `estaAprobado()`
| Caso | Promedio | Resultado Esperado |
| :--- | :--- | :--- |
| Caso 4 | 15.0 | `true` (Aprobado) |
| Caso 5 | 13.0 (Límite) | `true` (Aprobado) |
| Caso 6 | 12.0 | `false` (Desaprobado) |
| Caso 7 | 05.0 | `false` (Desaprobado) |
| **Caso 8 (Reto)** | **12.99** | **`false` (Desaprobado)** |

* **Justificación del Caso 8 (Reto):**  
  Se propuso probar el valor frontera decimal **12.99** para garantizar que la regla de aprobación ($\ge 13.0$) respete estrictamente la precisión de decimales sin aplicar redondeos automáticos ni truncamientos que puedan aprobar indebidamente a un estudiante con nota inferior a 13.

---

## Actividad 2: Método de Descuentos (`Descuento`)

### Método a probar:
```java
public double calcularPrecioFinal(double precio, double descuento) {
    return precio - (precio * descuento / 100);
}
```

### Tabla de Casos y Resultados:

| Caso | Precio | Descuento | Resultado Esperado / Obtenido |
| :--- | :--- | :--- | :--- |
| Caso 1 | $100.0 | 10% | $90.0 |
| Caso 2 | $200.0 | 20% | $160.0 |
| Caso 3 | $50.0 | 0% | $50.0 |
| Caso 4 | $500.0 | 50% | $250.0 |
| **Caso 5 (Adicional)** | **$5000.0** | **40%** | **$3000.0** |

* **Justificación del 5.º Caso:**  
  Se eligió probar una compra de valor elevado ($5000) con un porcentaje de descuento significativo (40%) para validar la exactitud del cálculo en montos altos sin errores de precisión.