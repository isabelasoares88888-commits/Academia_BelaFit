import java.util.Scanner;

public class Academia_BelaFit {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        System.out.println("Seja Bem Vindo! BelaFit melhor academia da região: ");
        System.out.println("Qual é o seu nome?");
        String nome = entrada.next();
        System.out.println("Qual sua data de nascimento?");
        String data = entrada.next();
        System.out.println("Qual o seu CPF?");
        Long cpf = entrada.nextLong();
        System.out.println("Qual seu numero de telefone?");
        String telefone = entrada.next();
        System.out.println("Qual o seu E-mail?");
        String email = entrada.next();
        System.out.println("Digite uma senha");
        String senha = entrada.next();
        System.out.println("Qual a sua idade?");
        byte idade = entrada.nextByte();
        System.out.println("Qual o seu peso?");
        byte peso = entrada.nextByte();
        System.out.println("Qua a sua altura?");
        float altura = entrada.nextFloat();
        System.out.println("Qual o plano escolhido?");
        String plano = entrada.next();
        System.out.println("Tem algum problema de saúde?");
        String saúde = entrada.next();
        System.out.println("Qual o seu objetivo?");
        String objetivo = entrada.next();
        System.out.println("Já treinou alguma vez? Se sim, quantas vezes por dia vc treinava?");
        String treinou = entrada.next();
        System.out.println("Quanto tempo de sono você tem?");
        byte sono = entrada.nextByte();
        System.out.println("Faz algum exercicio no dia?");
        String exercicio = entrada.next();
        System.out.println("Faz uma avaliação");
        String avaliação = entrada.next();
        System.out.println("Como vc chegou a nos?");
        String chegou = entrada.next();
        System.out.println("o que vc mais gostou da nossa academia?");
        String gostou = entrada.next();
        System.out.println("como esta sua motivação?");
        String motivação = entrada.next();
        System.out.println("Obrigada por se inscrever em nossa academia, ficamos gratas por isso.");
        System.out.println("------------");
        System.out.println("Nome: " + nome);
        System.out.println("Data: " + data);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("E-MAIL: " + email);
        System.out.println("Senha: " + senha);
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Altura: " + altura);
        System.out.println("Plano: " + plano);
        System.out.println("Saúde: " + saúde);
        System.out.println("Objetivo: " + objetivo);
        System.out.println("Treinou: " + treinou);
        System.out.println("Sono: " + sono);
        System.out.println("Exercicio: " + exercicio);
        System.out.println("Avaliação: " + avaliação);
        System.out.println("Chegou: " + chegou);
        System.out.println("Gostou: " + gostou);
        System.out.println("Motivação: " + motivação);
        
    }
}