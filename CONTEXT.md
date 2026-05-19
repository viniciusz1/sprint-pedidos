# Pedidos de Loja

Contexto para entrada e controle de pedidos feitos por clientes de uma loja.

## Language

**Pedido**:
Registro de uma compra solicitada por um **Cliente** e composta por um ou mais **Itens do Pedido**.
_Avoid_: Compra, transacao

**Item do Pedido**:
Linha de um **Pedido** que representa a quantidade de um **Produto** e o preco praticado no momento da entrada do pedido.
_Avoid_: Item, linha

**Produto**:
Mercadoria vendida pela loja com preco atual para novos pedidos.
_Avoid_: Artigo, SKU

**Cliente**:
Pessoa identificada por email que realiza pedidos na loja.
_Avoid_: Comprador, usuario

## Relationships

- Um **Cliente** pode ter zero ou mais **Pedidos**
- Um **Pedido** pertence a exatamente um **Cliente**
- Um **Pedido** possui um ou mais **Itens do Pedido**
- Um **Item do Pedido** se refere a exatamente um **Produto**
- Um **Produto** pode aparecer em zero ou mais **Itens do Pedido**

## Example dialogue

> **Dev:** "Se o preco do **Produto** mudar depois, recalculamos o **Pedido** antigo?"
> **Domain expert:** "Nao. O **Item do Pedido** preserva o preco usado quando o **Pedido** entrou."

## Flagged ambiguities

- "Cliente" e "usuario" sao conceitos distintos; neste contexto, **Cliente** e quem realiza pedidos.
