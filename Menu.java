import java.util.Scanner;

public class Menu {
    private final Scanner scanner;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void exibirMenuPrincipal() {
        int escolhaNumber = 0;
        do {
            System.out.println("\nMuito prazer, " + Main.usuario + "!");
            System.out.println("Como posso te ajudar hoje?");
            System.out.println("1 - Informações sobre medicamentos");
            System.out.println("2 - Como armazenar ou descartar remédios");
            System.out.println("3 - Dicas de cuidados com a saúde");
            System.out.println("4 - Outros assuntos");
            System.out.print("Digite sua escolha (1-4): ");
            String escolha = scanner.nextLine();
            escolhaNumber = validNumber(escolha);
        } while (escolhaNumber < 1 || escolhaNumber > 4);

        switch (escolhaNumber) {
            case 1:
                exibirInformacoesSobreMedicamentos();
                break;
            case 2:
                exibirArmazenamentoRemedios();
                break;
            case 3:
                exibirCuidadosSaude();
                break;
            case 4:
                exibirOutrosAssuntos();
                break;
            default:
                throw new AssertionError("Opção inválida");
        }
    }

private void exibirInformacoesSobreMedicamentos() {
System.out.println("\nEscolha uma opção:");
System.out.println("1 - Como tomar um medicamento corretamente");
System.out.println("2 - Diferença entre genérico e similar");
System.out.println("3 - O que fazer se esquecer de tomar o remédio");
System.out.println("4 - Voltar ao menu principal");
System.out.print("Escolha sua opção: ");
String escolha = scanner.nextLine();
switch (escolha) {
case "1":
System.out.println("Tome o remédio na dose e horário certos, com água,conforme orientação médica ou da bula..");
break;
case "2":
System.out.println("Genérico tem o mesmo princípio ativo e efeito do original. Já o similar é parecido, mas pode ter diferenças na embalagem ou formato.");
break;
case "3":
System.out.println("Se esquecer, tome assim que lembrar, mas se estiver perto da próxima dose, pule a esquecida e siga o tratamento normalmente.");
break;
case "4":
exibirMenuPrincipal();
break;
default:

System.out.println("Opção inválida.");
break;
}
}

private void exibirArmazenamentoRemedios() {
System.out.println("Guarde em local seco e arejado, longe do alcance de crianças. Faça o descarte em farmácias que recolhem medicamentos vencidos.");
}

private void exibirCuidadosSaude() {
System.out.println("Mantenha uma alimentação equilibrada, beba água, durma bem e pratique atividades físicas regularmente.");
}

private void exibirOutrosAssuntos() {
System.out.println(" Para outras dúvidas, entre em contato com o farmacêutico.");
}

    private int validNumber(String escolha) {
        int result;
        try {
            result = Integer.parseInt(escolha);
        } catch (NumberFormatException e) {
            result = 0; // Se não for número, retorna 0
        }
        return result;
    }
}