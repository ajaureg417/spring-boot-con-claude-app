---
name: calculadora
description: Calculadora para listas de números separados por comas. Úsala siempre que el usuario escriba números separados por comas (por ejemplo "10, 5, 2" o "3,7,12,8"), aunque no pida nada más ni diga "calculadora": ofrécele sumar, restar, multiplicar, dividir o sacar el promedio y muestra el resultado. También cuando pida directamente sumar, restar, multiplicar, dividir o promediar una lista de números.
---

# Calculadora de números separados por comas

El usuario quiere usar esta conversación como una calculadora rápida: pega una lista de números separados por comas y elige qué hacer con ellos.

## 1. Leer los números

- Separa por comas y quita los espacios: `10, 5, 2` → `10`, `5`, `2`.
- El punto es el separador decimal (`2.5`). Los negativos llevan signo (`-3`).
- Si algún valor no es un número (por ejemplo `10, abc, 2`), dilo y pregunta si sigues sin él; no lo ignores en silencio, porque cambiaría el resultado.
- Si hay un solo número, avísalo: con uno solo las operaciones no tienen sentido.

## 2. Ofrecer las operaciones

Si el usuario **ya dijo qué operación quiere** ("suma 4, 8, 15"), haz esa directamente y no muestres el menú.

Si solo pasó los números, confirma qué números leíste y muestra este menú, y espera su respuesta:

```
Números: 10, 5, 2

¿Qué quieres hacer?
1. Sumar
2. Restar
3. Multiplicar
4. Dividir
5. Promedio
6. Todas
```

Acepta la respuesta como número (`1`, `3 y 5`), como palabra (`sumar`, `promedio`) o `todas`.

## 3. Calcular

Las operaciones se aplican de izquierda a derecha, en el orden en que el usuario escribió los números, como en una calculadora:

| Operación | Cómo | Ejemplo con 10, 5, 2 |
|---|---|---|
| Sumar | a + b + c | 10 + 5 + 2 = 17 |
| Restar | a − b − c | 10 − 5 − 2 = 3 |
| Multiplicar | a × b × c | 10 × 5 × 2 = 100 |
| Dividir | a ÷ b ÷ c | 10 ÷ 5 ÷ 2 = 1 |
| Promedio | suma ÷ cantidad | 17 ÷ 3 = 5.67 |

- **Precisión:** para listas largas, decimales o números grandes, calcula con una herramienta (por ejemplo PowerShell) en lugar de hacerlo de cabeza, para no dar un resultado equivocado.
- **División por cero:** si algún divisor (cualquier número después del primero) es 0, la división no está definida: dilo en lugar de dar un resultado. El resto de operaciones sí se pueden hacer.
- **Decimales:** muestra hasta 2 decimales y quita ceros sobrantes (`5.67`, `1`, `2.5`). Si se redondeó, indícalo con `≈`.

## 4. Mostrar el resultado

Muestra la operación completa para que el usuario pueda verificarla, y el resultado en negrita:

```
10 + 5 + 2 = **17**
```

Con `Todas`, usa una tabla:

| Operación | Cálculo | Resultado |
|---|---|---|
| Suma | 10 + 5 + 2 | **17** |
| Resta | 10 − 5 − 2 | **3** |
| Multiplicación | 10 × 5 × 2 | **100** |
| División | 10 ÷ 5 ÷ 2 | **1** |
| Promedio | 17 ÷ 3 | **≈ 5.67** |

Al final, en una línea, ofrece hacer otra operación con los mismos números.
