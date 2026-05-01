# 💧 Water Filter — Sistema de Análise de Qualidade da Água

Sistema orientado a objetos em Java para classificação e geração de relatórios
de amostras de água. Preparado para integração futura com front-end (REST API / JSON).

---

## 📁 Estrutura do Projeto

```
src/main/java/waterfilter/
├── Main.java                          ← Ponto de entrada
├── enums/
│   └── NivelPoluicao.java             ← Enum: LIMPA | SEMI_POLUIDA | MUITO_POLUIDA
├── model/
│   └── AmostraAgua.java               ← Entidade com métricas e classificação automática
├── service/
│   └── AnalisadorAgua.java            ← Lógica de análise + DTO ResultadoAnalise
└── report/
    └── GeradorRelatorio.java          ← Gerador de relatório textual
```

---

## 🔬 Métricas e Critérios de Classificação

Cada parâmetro contribui com até **25 pontos** (total: 100):

| Parâmetro              | ✅ Limpa (25 pts) | ⚠️ Semi (12 pts) | 🚨 Crítica (0 pts) |
|------------------------|------------------|------------------|--------------------|
| pH                     | 6.5 – 8.5        | 5.5–6.5 / 8.5–9.5| < 5.5 ou > 9.5     |
| Turbidez (NTU)         | ≤ 1              | 1 – 10           | > 10               |
| Oxigênio Dissolvido OD | ≥ 6 mg/L         | 2 – 6 mg/L       | < 2 mg/L           |
| DBO                    | ≤ 3 mg/L         | 3 – 10 mg/L      | > 10 mg/L          |

**Score final:**
- `≥ 75` → **LIMPA**
- `40 – 74` → **SEMIPOLUÍDA**
- `< 40` → **MUITO POLUÍDA**

---

## ▶️ Como Compilar e Executar

```bash
# Compilar (requer JDK 21+)
javac -d out $(find src -name "*.java")

# Executar
java -cp out waterfilter.Main
```

---

## 🔌 Preparação para Front-End

O `ResultadoAnalise` é um **Java Record** — fácil de serializar para JSON com
bibliotecas como Jackson ou Gson:

```java
// Exemplo futuro com Jackson
ObjectMapper mapper = new ObjectMapper();
String json = mapper.writeValueAsString(resultado);
```

O `AnalisadorAgua.analisar()` pode ser exposto diretamente como endpoint REST:

```java
// Exemplo com Spring Boot (futuro)
@PostMapping("/analisar")
public ResultadoAnalise analisar(@RequestBody AmostraAgua amostra) {
    return analisador.analisar(amostra);
}
```

---

## 📊 Exemplo de Saída (console)

```
════════════════════════════════════════════════════════
  RELATÓRIO DE QUALIDADE DA ÁGUA
════════════════════════════════════════════════════════

  ID da Amostra  : AM-003
  Local de Coleta: Córrego Industrial – Zona Norte

  ────────────────────────────────────────────────────
  PARÂMETROS MEDIDOS
  pH                      : 4.50  🚨 crítico
  Turbidez (NTU)          : 25.00  🚨 crítico
  Oxigênio Dissolvido (OD): 1.00 mg/L  🚨 crítico
  DBO                     : 18.00 mg/L  🚨 crítico

  CLASSIFICAÇÃO
  Score de Qualidade: 0 / 100
  Nível de Poluição : 🚨 Muito Poluída

  IMPACTO NA VIDA AQUÁTICA E MARINHA
  Colapso do ecossistema aquático. Mortandade em massa
  de peixes e invertebrados...

  AÇÕES RECOMENDADAS
  1. ⚠️  AÇÃO IMEDIATA: Interdição do ponto de coleta
  2. Notificação urgente ao IBAMA...
════════════════════════════════════════════════════════
```
