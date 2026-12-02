# Fase 1: observaciones e hipótesis


- Se ven códigos de selección y productos que pueden agotarse. Se supone que cada canal contiene un solo producto y que la reposición se hace por detrás; por ello, sale primero la unidad que llevaba más tiempo dentro.
- Al introducir una moneda, el saldo visible aumenta si la máquina la acepta. Cancelar devuelve el pago pendiente.
- Un código inválido o un canal agotado no debería hacer desaparecer el saldo. Si no puede formarse el cambio, esta solución rechaza la venta y devuelve el pago.
- Se supone un monedero con tubos separados por valor y con capacidad limitada. Una moneda que no cabe se devuelve inmediatamente y no se suma al saldo.

El funcionamiento interno real puede variar; las decisiones que convierten estas hipótesis en reglas del programa están justificadas en [modelo.md](./modelo.md).