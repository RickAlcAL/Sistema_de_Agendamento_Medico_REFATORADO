# Sistema de Agendamento Médico

Este é um sistema de terminal desenvolvido em Java para gerenciar o fluxo de agendamento de consultas entre pacientes e médicos especialistas.

## 🛠️ Tecnologias e Conceitos
* **Linguagem:** Java
* **Paradigma:** Orientação a Objetos (POO)
* **Estruturas de Dados:** Arrays nativos para persistência em memória
* **Controle de Fluxo:** Enums (`OpcaoMenu`, `Especialidade`, `StatusAgendamento`) e blocos `switch-case`

## 🚀 Funcionalidades
* **Autenticação Simples:** Validação de acesso utilizando o CPF e nome do paciente.
* **Filtro por Especialidade:** Busca automatizada de médicos com base na especialização desejada.
* **Reserva de Horários:** Exibição dinâmica da agenda do médico e bloqueio do horário após o agendamento concluído.
