# Anagram Creator (Java + Vavr)

Gera todos os anagramas (permutações) de um conjunto **distinto** de letras usando **Vavr**.
Ex.: `abc → abc, acb, bac, bca, cab, cba`.

## 💡 Por que Vavr?
Porque deixa o código **curto e legível**: `CharSeq.of(input).permutations().map(_.mkString)`.

**Trade-off (acoplamento):** ao adotar Vavr, você introduz uma **dependência** e um **estilo funcional** que acoplam o código à biblioteca. No meu dia a dia, considero esse acoplamento **justificável** pelo ganho de produtividade e expressividade. Para mitigar:
- **Não vazar tipos do Vavr** em contratos públicos (DTOs/Ports). Converta para tipos JDK nas bordas.
- **Encapsular** o uso de Vavr em serviços/adapters internos.
- Ter plano de fallback (JDK puro) caso a dependência precise ser removida.

> Em resumo: O **Vavr** introduz acoplamento, mas o **benefício de legibilidade e velocidade** costuma superar o custo — especialmente quando o uso é **encapsulado** e **disciplinado**.
---

## ⚙️ Requisitos
- Java 11+ (recomendado 17+)
- Vavr 0.10.x

**Maven**
```xml
<dependency>
  <groupId>io.vavr</groupId>
  <artifactId>vavr</artifactId>
  <version>0.10.4</version>
</dependency>
