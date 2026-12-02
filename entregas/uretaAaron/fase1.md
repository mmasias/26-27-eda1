```
USUARIO
  │
  ├─ Inserta monedas ──► [ZONA TEMPORAL / SALDO]
  │                          │
  ├─ CANCELAR ◄──────────────┘  devuelve lo insertado
  │
  └─ Introduce CÓDIGO
        │
        ▼
  ¿Código válido + stock + saldo suficiente?
     │NO                         │SÍ
     ▼                           ▼
  Aviso, mantiene saldo     ¿Hay cambio posible?
                               │NO          │SÍ
                               ▼            ▼
                          Cancela y     1. Sale la unidad más antigua
                          devuelve         (por delante)
                                        2. Monedas insertadas → tubos
                                           (o hucha si el tubo está lleno)
                                        3. Se entrega el cambio
```