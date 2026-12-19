# Verificador de Conectividade IP

Projeto desenvolvido em Java para verificar a conectividade de endereços IP utilizando o comando `ping` do Linux.

## Objetivo

Desenvolver uma ferramenta simples para testar se um endereço IP responde a solicitações de rede, praticando programação orientada a objetos, redes de computadores e integração entre Java e Linux.

## Tecnologias utilizadas

- Java
- Linux
- ProcessBuilder
- ICMP (Internet Control Message Protocol)

## Funcionamento

A ferramenta recebe endereços IP e executa o comando `ping` por meio da classe `ProcessBuilder`.

Etapas da execução:

1. Recebe um endereço IP.
2. Prepara o comando `ping`.
3. Executa o comando no Linux.
4. Aguarda a conclusão do processo.
5. Analisa o código de saída.
6. Retorna `true` ou `false`.

## Estrutura do projeto

| Arquivo | Responsabilidade |
|---|---|
| `Main.java` | Ponto de entrada da aplicação. |
| `Ip.java` | Representa um endereço IP e sua versão. |
| `Alvo.java` | Armazena os endereços IP que serão verificados. |
| `IpScanner.java` | Executa a verificação de conectividade. |

## Como executar

É necessário ter Java instalado e o comando `ping` disponível no Linux.

Compile os arquivos:

```bash
javac *.java
```

Execute:

```bash
java Main
```

## Limitações atuais

- Verifica apenas a conectividade por meio do `ping`.
- Não realiza varredura de portas.
- Não identifica serviços ou sistemas operacionais.
- Um dispositivo pode estar ativo e não responder ao ICMP devido a configurações de firewall.

## Melhorias futuras

- Capturar e exibir a saída completa do comando `ping`.
- Melhorar o tratamento de erros.
- Implementar verificação de portas.
- Desenvolver novos recursos de diagnóstico de rede.

## Finalidade

Projeto educacional desenvolvido para praticar Java, orientação a objetos, redes de computadores e integração com o sistema operacional Linux.

