# DoaMatch

Sistema de gerenciamento e distribuição de doações, projetado para conectar doadores e instituições, otimizar a alocação de recursos e garantir transparência e rastreabilidade nas operações.

## Visão do projeto

O DoaMatch busca simplificar a gestão de doações por meio da centralização de informações, identificação de necessidades e distribuição estratégica dos recursos disponíveis.

A proposta é evoluir continuamente para uma solução escalável, capaz de atender diferentes instituições, contextos operacionais e critérios de distribuição.

**Status:** em desenvolvimento.

## Funcionalidades previstas

- Gerenciamento de doadores e instituições.
- Registro e acompanhamento de doações.
- Gerenciamento de estoque e necessidades.
- Distribuição de recursos por critérios configuráveis.
- Rastreabilidade das entregas.
- Relatórios e indicadores operacionais.
- Validação e integridade dos dados.

## Tecnologias

- Java 21 (LTS).
- Java Collections Framework.
- Git e GitHub.

## Arquitetura

O projeto adota uma arquitetura orientada a objetos, priorizando modularidade, separação de responsabilidades, extensibilidade e manutenção do código.

A versão inicial contempla:

- Modelagem de entidades de domínio.
- Encapsulamento das regras de negócio.
- Estratégias de distribuição intercambiáveis.
- Tratamento de exceções.
- Armazenamento de dados em memória.
- Interface de linha de comando (CLI).

## Roadmap

- [ ] Gerenciamento de doadores.
- [ ] Gerenciamento de instituições e solicitações.
- [ ] Gerenciamento de doações e estoque.
- [ ] Motor de distribuição de recursos.
- [ ] Estratégias configuráveis de distribuição.
- [ ] Relatórios e indicadores.
- [ ] Validação e tratamento de falhas.
- [ ] Testes automatizados e documentação técnica.

## Regras de negócio

- Garantir identificadores únicos e quantidades positivas.
- Vincular doações e solicitações a cadastros existentes.
- Distribuir recursos conforme a compatibilidade com as necessidades registradas.
- Permitir priorização por urgência, ordem de chegada ou menor necessidade pendente.
- Resolver empates pela ordem de registro das solicitações.
- Permitir entregas parciais, respeitando o estoque e as necessidades.
- Garantir a rastreabilidade das distribuições.
- Impedir duplicidades e inconsistências de saldo.

## Cenário de validação

Cenário simulado para validação do motor de distribuição utilizando critérios de urgência.

| Indicador | Resultado esperado |
|---|---:|
| Unidades recebidas | 46 |
| Unidades distribuídas | 41 |
| Estoque restante | 5 |
| Unidades pendentes | 12 |
| Instituições beneficiadas | 4 |
| Aproveitamento das doações | 89,13% |

Os indicadores representam resultados esperados para os testes de validação, ainda não confirmados pela aplicação.

## Como executar

### Pré-requisitos

- JDK 21 ou superior.
- Git.

Clone o repositório e abra o projeto em uma IDE compatível com Java.

As instruções de execução serão disponibilizadas conforme a evolução das funcionalidades.

## Evolução do projeto

O DoaMatch segue uma proposta de desenvolvimento incremental, com foco em confiabilidade, eficiência operacional e qualidade de software.

Entre as possibilidades de expansão estão:

- Persistência em banco de dados.
- API REST.
- Interface web.
- Autenticação e controle de acesso.
- Indicadores de impacto social.
- Integração com plataformas externas.

## Observações do autor

O DoaMatch é um projeto pessoal que desenvolvo inicialmente como parte do meu aprofundamento na linguagem Java e em engenharia de software.

Pretendo evoluir o projeto conforme meu progresso técnico, incorporando novas tecnologias, padrões de arquitetura, boas práticas de desenvolvimento e funcionalidades.

O código, a arquitetura e a documentação serão atualizados progressivamente, acompanhando a maturidade do projeto e minha evolução como desenvolvedor.

## Licença

MIT License.
