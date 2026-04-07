# API — E-commerce

**Base URL:** `http://localhost:8080`  
**Header:** `Content-Type: application/json`

---

## Usuário

### Cadastrar
```
POST /usuarios
```
```json
{
  "nomeCompleto": "João Silva",
  "idade": 30,
  "endereco": {
    "rua": "Rua das Flores",
    "bairro": "Centro",
    "numeroCasa": 42,
    "cep": "12345-678"
  }
}
```

### Buscar por ID
```
GET /usuarios/{id}
```

### Listar todos
```
GET /usuarios
```

---

## Produto

### Cadastrar
```
POST /produtos
```
```json
{
  "nome": "Teclado Mecânico",
  "preco": 49.90,
  "qtd": 100
}
```

### Buscar por ID
```
GET /produtos/{id}
```

### Atualizar estoque
```
PATCH /produtos/{id}/estoque?quantidade=10
```
> Use valor negativo para saída de estoque.

---

## Pedido

### Criar
```
POST /pedidos
```
```json
{
  "frete": 15.90,
  "itens": [
    {
      "produto": { "id": 1 },
      "quantidade": 2,
      "precoUnitario": 49.90
    }
  ]
}
```

### Buscar por ID
```
GET /pedidos/{id}
```

### Listar todos
```
GET /pedidos
```

### Deletar
```
DELETE /pedidos/{id}
```

---

## Pagamento

```
POST /pagamentos/{pedidoId}
```

**Pix**
```json
{ "type": "pix", "chavePix": "joao@email.com", "qrCode": "00020126..." }
```

**Cartão**
```json
{ "type": "cartao", "bandeira": "VISA", "parcelas": 3 }
```

**Criptomoeda**
```json
{ "type": "cripto", "enderecoCarteira": "0xABC123...", "moedaTipo": "BTC" }
```

---

## Ordem de testes

```
1. POST /usuarios
2. POST /produtos
3. POST /pedidos
4. POST /pagamentos/{id}
```
