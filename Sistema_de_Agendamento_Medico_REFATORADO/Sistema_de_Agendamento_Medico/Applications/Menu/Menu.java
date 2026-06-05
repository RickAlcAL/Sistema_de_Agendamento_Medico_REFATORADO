package Sistema_de_Agendamento_Medico.Applications.Menu;

import Sistema_de_Agendamento_Medico.Entities.Consulta.Consulta;
import Sistema_de_Agendamento_Medico.Entities.Medico.Medico;
import Sistema_de_Agendamento_Medico.Entities.Enums.OpcaoMenu;
import Sistema_de_Agendamento_Medico.Entities.Enums.Especialidade;
import Sistema_de_Agendamento_Medico.Entities.Enums.StatusAgendamento;

import java.util.Scanner;

public class Menu {
    //Instanciando o Scanner e OBjeto Consulta, para usar em qualquer metodo que eu possa querer
    Scanner sc = new Scanner(System.in);
    Consulta clinica = new Consulta();

    // Menu para iniciar login ou sair do sistema
    public void menuInicial() {
        OpcaoMenu opcaoSelecionada; // Uso do Enum OpcaoMenu

        do {
            System.out.println(
                    "========================================="+
                            "\n Digite a opção que deseja"+
                            "\n1- Marcar consulta"+
                            "\n2- Sair"+
                            "\n========================================="
            );
            char resp = sc.next().charAt(0);
            opcaoSelecionada = OpcaoMenu.deCodigo(resp); // Converte o char para o Enum

            // Switch baseado no Enum deixa o código limpo e legível
            switch (opcaoSelecionada) {
                case MARCAR_CONSULTA:
                    login();
                    break;
                case SAIR:
                    System.out.println("fechando o programa");
                    break;
                default:
                    System.out.println("Digite uma resposta válida!");
                    break;
            }

        } while (opcaoSelecionada != OpcaoMenu.SAIR);
    }

    // Menu que contem o processo completo de login
    public void login() {
        System.out.println("Digite seu CPF: ");
        sc.nextLine(); // Consumir quebra de linha
        String cpf = sc.nextLine();
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        if (!clinica.verificadorCadastro(cpf, nome)) {
            System.out.println("Paciente não cadastrado!");
            return;
        }

        menuMarcacao();
    }

    // Menu que contem o processo completo para marcar consultas e exibir a consulta marcada
    public void menuMarcacao() {
        System.out.println("Digite a especialidade do médico que deseja se consultar: ");
        String especialidadeDigitada = sc.nextLine();

        // Uso do Enum Especialidade para validar a entrada por texto de forma segura
        if (!Especialidade.existe(especialidadeDigitada) || !clinica.verificarEspecialidade(especialidadeDigitada)) {
            System.out.println("Não possuímos médicos com esta especialidade, tente novamente!");
            return;
        }

        Medico medico = clinica.getMedicoAtual();
        System.out.println(
                "=========================================\n"+
                        "Digite o número correspondente ao horário você desejaria marcar\n"+
                        medico.exibicaoHorario()
        );
        int horario = sc.nextInt();

        // Uso do Enum StatusAgendamento para dar feedback ao usuário
        String resultadoAgendamento = medico.agendamentoHorario(horario - 1);

        if (resultadoAgendamento.contains("Não foi possivel")) {
            System.out.println(StatusAgendamento.ERRO_INDISPONIVEL.getMensagem());
        } else {
            System.out.println(StatusAgendamento.SUCESSO.getMensagem());
            System.out.println(resultadoAgendamento); // Printa os dados da consulta que seu método já gerava
        }
    }
}