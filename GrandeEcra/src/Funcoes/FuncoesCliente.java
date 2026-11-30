package Funcoes;

import static Funcoes.BibliotecaFicheiros.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class FuncoesCliente {

    /** Lê e imprime o ficheiro do cartaz.
     */
    public static void consultarCartaz() {
        File ficheiro = new File("GrandeEcra/GrandeEcra_Ficheiros/GrandeEcra_Cartaz.txt");
        try {
            Scanner sc = new Scanner(ficheiro);

            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                System.out.println(linha);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ocorreu um erro: ficheiro não encontrado");
        }
    }

    /** Pede o nome, o email e o contacto do cliente e mostra os dados.
     */
    public static void novoRegisto() {

        Scanner input = new Scanner(System.in);

        String nome;
        String email;
        String contacto;

        System.out.print("Introduza o nome: ");
        nome = input.nextLine();
        System.out.print("Introduza o email: ");
        email = input.nextLine();
        System.out.print("Introduza o contacto: ");
        contacto = input.nextLine();

        System.out.println("Cliente inserido com sucesso");
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Contacto: " + contacto);

    }

    /** Função para pesquisar filmes por género
     */
    public static void pesquisarFilme() {

        Scanner input = new Scanner(System.in);

        System.out.print("Qual o genero que deseja pesquisar: ");
        String generoProcurado = input.nextLine();

        try {
            File ficheiro = new File("GrandeEcra/GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv");
            Scanner sc = new Scanner(ficheiro);

            boolean encontrado = false;

            // avançar o cabeçalho do ficheiro
            sc.nextLine();

            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                String[] linhaSeparada = linha.split(";");
                if (linhaSeparada[2].equalsIgnoreCase(generoProcurado)) {
                    System.out.println("Titulo: " + linhaSeparada[1] + " | Realizador: " + linhaSeparada[3] + " | Ano: " + linhaSeparada[4] + " | Duração: " + linhaSeparada[5] + " | Idade Minima: " + linhaSeparada[6] + " | " + "Classificação: " + linhaSeparada[7]);
                    encontrado = true;
                }
            }
            if (!encontrado) {
                System.out.println("Não foram encontrados filmes para o género: " + generoProcurado);
            }
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("Ocorreu um erro: ficheiro não encontrado");
        }
    }

    /** Função para visualizar o mapa de uma sala
     */
    public static void visualizarMapaSala() {

        try {
            String nomeSala = escolherSala();
            String caminhoFicheiro = "GrandeEcra/GrandeEcra_Ficheiros/Sala_" + nomeSala + ".csv";

            String[][] matrizSala = lerFicheiroParaMatrizSemCabecalho(caminhoFicheiro, ";");
            mostrarMapa(nomeSala, matrizSala);
        } catch (FileNotFoundException e) {
            System.out.println("Ocorreu um erro: ficheiro não encontrado");
        }

    }

    /** Função para escolher sala
     *
     * @return nome da sala escolhida (Mar, Terra ou Sol)
     */
    public static String escolherSala() {

        Scanner input = new Scanner(System.in);

        int sala = -1;
        String nomeSala = "";

        do {
            System.out.println("\n1 - Sala Mar");
            System.out.println("2 - Sala Terra");
            System.out.println("3 - Sala Sol");

            System.out.print("Escolha a sala: ");
            try {
                sala = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Opção invalida, insira um número.");
                input.nextLine(); // limpar o buffer do scanner
                sala = -1;
            }
        } while (sala < 1 || sala > 3);

        switch (sala) {
            case 1:
                nomeSala = "Mar";
                break;
            case 2:
                nomeSala = "Terra";
                break;
            case 3:
                nomeSala = "Sol";
                break;
        }
        return nomeSala;
    }

    /** Função para mostrar o mapa da sala de cinema
     *
     * @param nomeSala nome da sala de cinema (Mar, Terra ou Sol)
     * @param matrizSala matriz que representa os lugares da sala (1 - ocupado,
     * 0 - livre)
     * @return número de lugares livres na sala
     */
    public static int mostrarMapa(String nomeSala, String[][] matrizSala) {

        int contadorLugaresOcupados = 0;
        int contadorLugaresLivres = 0;

        System.out.println("\nSala " + nomeSala + ":");
        System.out.println("Ecra");
        System.out.println("=============");
        System.out.println(" ");

        // Letras das filas da sala
        String[] linhaSala = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        System.out.print("  "); // Espaço para alinhar com as letras das filas
        // Imprimir números das colunas da sala
        for (int i = 0; i < matrizSala[0].length; i++) {
            System.out.print(" " + (i + 1) + " ");
        }
        System.out.println();
        for (int i = 0; i < matrizSala.length; i++) {
            System.out.print(linhaSala[i] + " ");
            for (int j = 0; j < matrizSala[i].length; j++) {
                if (matrizSala[i][j].equals("1")) {
                    System.out.print(" X ");
                    contadorLugaresOcupados++;
                } else {
                    System.out.print(" O ");
                    contadorLugaresLivres++;
                }
            }
            System.out.println(); // muda de linha no fim de cada fila
        }

        // estatísticas da sala (calculadas uma só vez, depois do mapa)
        System.out.println();
        double totalLugares = contadorLugaresOcupados + contadorLugaresLivres;
        double taxaOcupacao = (contadorLugaresOcupados / totalLugares) * 100;

        System.out.println("O - Disponível | X - Ocupado");
        System.out.println("Lotação: " + totalLugares + " | Disponiveis: " + contadorLugaresLivres + " | Ocupados: " + contadorLugaresOcupados);
        System.out.println("Taxa de ocupação: " + taxaOcupacao + "%");

        return contadorLugaresLivres;

    }

    /** Reserva um ou vários lugares numa sala e guarda a reserva no ficheiro.
     */
    public static void reservarBilhetes() {

        String[] linhaSala = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        Scanner sc = new Scanner(System.in);
        int quantidadeBilhetes = 0;

        String nomeSala = escolherSala();
        String caminhoFicheiro = "GrandeEcra/GrandeEcra_Ficheiros/Sala_" + nomeSala + ".csv";

        try {
            // ler a sala e mostrar o mapa
            String[][] matrizSala = lerFicheiroParaMatrizSemCabecalho(caminhoFicheiro, ";");
            int livres = mostrarMapa(nomeSala, matrizSala);

            if (livres == 0) {
                System.out.println("Não há lugares disponíveis na sala " + nomeSala);
            } else {
                System.out.println("Há " + livres + " lugares disponíveis na sala " + nomeSala);

                // pedir a quantidade
                do {
                    System.out.print("Quantidade de bilhetes: ");
                    try {
                        quantidadeBilhetes = sc.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Insira um número válido.");
                        sc.nextLine(); // limpar o buffer do scanner
                        quantidadeBilhetes = -1;

                    }
                } while (quantidadeBilhetes < 1 || quantidadeBilhetes > livres);

                String lugarReservados = "";
                // para cada bilhete, pedir a fila e o lugar até ser aceite
                for (int i = 0; i < quantidadeBilhetes; i++) {
                    System.out.println("Bilhete: " + (i + 1));
                    boolean lugarAceite = false;

                    do {
                        System.out.print("Introduza a fila: ");
                        String fila = sc.next();

                        int posicaoFila = -1;
                        // procurar a posição da fila no vetor das letras (-1 = não existe)
                        for (int j = 0; j < linhaSala.length; j++) {
                            if (linhaSala[j].equals(fila)) {
                                posicaoFila = j;
                            }
                        }
                        // pedir o lugar para cada bilhete
                        System.out.print("Introduza o lugar: ");
                        int lugar = sc.nextInt();
                        int posicaoLugar = lugar - 1;

                        // validar o lugar: não existe / ocupado / livre (marcar com "1")
                        if (posicaoFila == -1 || posicaoFila >= matrizSala.length
                                || posicaoLugar < 0 || posicaoLugar >= matrizSala[0].length) {
                            System.out.println("Lugar inválido.");
                        } else if (matrizSala[posicaoFila][posicaoLugar].equals("1")) {
                            System.out.println("Lugar indisponivel. Escolha outro lugar.");
                        } else {
                            matrizSala[posicaoFila][posicaoLugar] = "1";
                            System.out.println("Lugar selecionado.");
                            lugarAceite = true;
                            lugarReservados += linhaSala[posicaoFila] + (posicaoLugar + 1) + ", ";
                        }
                    } while (!lugarAceite);
                }
                // guardar a sala atualizada no ficheiro
                escreverMatriz(caminhoFicheiro, matrizSala, ";");
                System.out.println("***** Reserva concluída *****");
                System.out.println("Sala: " + nomeSala + " | Lugares: " + lugarReservados + " | Total: " + quantidadeBilhetes);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erro: Ficheiro da sala não encontrado.");
        }
    }

    /** Pede os dados do cliente, pontua cada filme e mostra os 3 mais
     * recomendados.
     */
    public static void recomendarFilmes() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduza a idade: ");
        int idade = sc.nextInt();
        System.out.print("Introduza o género preferido: ");
        sc.nextLine(); // consumir a quebra de linha pendente
        String genero = sc.nextLine();
        System.out.print("Introduza o tempo disponível (em minutos): ");
        int tempoDisponivel = sc.nextInt();
        System.out.print("Introduza o ano minimo de lançamento: ");
        int anoMinimo = sc.nextInt();

        try {
            String[][] filmes = lerFicheiroParaMatriz("GrandeEcra/GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv", ";");
            int[] pontos = new int[filmes.length];

            // calcular os pontos de cada filme (-1 = excluído pela idade)
            for (int i = 0; i < filmes.length; i++) {
                int ano = Integer.parseInt(filmes[i][4]);
                int duracao = Integer.parseInt(filmes[i][5]);
                int idadeMinima = Integer.parseInt(filmes[i][6]);
                double classificacao = Double.parseDouble(filmes[i][7]);

                if (idade < idadeMinima) {
                    pontos[i] = -1;
                } else {
                    if (filmes[i][2].equalsIgnoreCase(genero)) {
                        pontos[i] += 30;
                    }
                    if (duracao <= tempoDisponivel) {
                        pontos[i] += 20;
                    }
                    if (ano >= anoMinimo) {
                        pontos[i] += 10;
                    }
                    if (classificacao >= 8.0) {
                        pontos[i] += 20;
                    }
                    if (classificacao >= 9.0) {
                        pontos[i] += 10;
                    }
                }
            }
            boolean filmeEncontrado = false;
            for (int i = 0; i < 3; i++) {
                // começa a procura assumindo que o primeiro filme é o maior
                int maior = pontos[0];
                int posMaior = 0;

                // procura o maior entre os restantes filmes
                for (int j = 1; j < filmes.length; j++) {
                    if (pontos[j] > maior) {
                        maior = pontos[j];
                        posMaior = j;
                    }
                }
                if (maior != -1) {
                    System.out.println((i + 1) + ". " + filmes[posMaior][1] + " | " + filmes[posMaior][2] + " | " + filmes[posMaior][5] + " min" + " | " + filmes[posMaior][7] + " | " + pontos[posMaior] + " pontos");
                    pontos[posMaior] = -1;
                    filmeEncontrado = true;
                }
            }
            if (!filmeEncontrado) {
                System.out.println("Nenhum filme recomendado.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Erro: ficheiro dos filmes não encontrado.");
        }

    }

    /** Quiz de escolha múltipla: o utilizador escolhe a modalidade e responde a
     * perguntas aleatórias, sem repetir.
     */
    public static void quizFilmes() {

        Random rd = new Random();
        Scanner sc = new Scanner(System.in);

        int numeroPergunta = 0;
        String nomeModalidade = "";
        int op;

        do {
            System.out.println("\n1 - Curta-Metragem");
            System.out.println("2 - Longa-Metragem");
            System.out.println("3 - Saga completa");

            System.out.print("Escolha a modalidade: ");
            try {
                op = sc.nextInt();
            } catch (InputMismatchException e) {
                sc.nextLine(); // limpar o buffer do scanner
                op = -1;
            }
            switch (op) {
                case 1:
                    numeroPergunta = 5;
                    nomeModalidade = "Curta-Metragem";
                    System.out.println("***** Quiz Cinematografico - " + nomeModalidade);
                    break;
                case 2:
                    numeroPergunta = 10;
                    nomeModalidade = "Longa-Metragem";
                    System.out.println("***** Quiz Cinematografico - " + nomeModalidade);
                    break;
                case 3:
                    numeroPergunta = 20;
                    nomeModalidade = "Saga completa";
                    System.out.println("***** Quiz Cinematografico - " + nomeModalidade);
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (op < 1 || op > 3);
        try {
            String[][] todasPerguntas = lerFicheiroParaMatriz("GrandeEcra/GrandeEcra_Ficheiros/GrandeEcra_Quiz.csv", ";");
            boolean[] perguntasUsadas = new boolean[todasPerguntas.length];

            int corretas = 0;
            int incorretas = 0;
            for (int i = 0; i < numeroPergunta; i++) {
                // sortear uma pergunta que ainda não tenha saído
                int indexSorteado;
                do {
                    indexSorteado = rd.nextInt(todasPerguntas.length);
                } while (perguntasUsadas[indexSorteado]);
                perguntasUsadas[indexSorteado] = true;

                System.out.println("Pergunta " + (i + 1) + " de " + numeroPergunta + ": " + todasPerguntas[indexSorteado][0]);

                System.out.println("1. " + todasPerguntas[indexSorteado][1]);
                System.out.println("2. " + todasPerguntas[indexSorteado][2]);
                System.out.println("3. " + todasPerguntas[indexSorteado][3]);
                System.out.println("4. " + todasPerguntas[indexSorteado][4]);

                int resposta;

                do {
                    System.out.print("Resposta: ");
                    try {
                        resposta = sc.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Por favor, insira um número válido.");
                        sc.next(); // Limpa o buffer do scanner
                        resposta = -1; // Define uma resposta inválida para continuar o loop
                    }
                } while (resposta < 1 || resposta > 4);

                if (resposta == Integer.parseInt(todasPerguntas[indexSorteado][5])) {
                    System.out.println("Resposta correta!");
                    corretas++;
                } else {

                    System.out.println("Resposta incorreta. A resposta correta é: " + todasPerguntas[indexSorteado][5]);
                }
            }
            incorretas = numeroPergunta - corretas;
            double percentagem = (double)(corretas) / numeroPergunta * 100;
            System.out.println("***** QUIZ TERMINADO *****");
            System.out.println("Corretas: " + corretas + "/" + numeroPergunta + " | Incorretas: " + incorretas + "/" + numeroPergunta);
            System.out.println("Percentagem de sucesso: " + percentagem + "%");

            if (percentagem == 100) {
                System.out.println("Classificação:Óscar de Ouro");
            } else if (percentagem >= 75) {
                System.out.println("Classificação:Spielberg da freguesia");
            } else if (percentagem >= 50) {
                System.out.println("Classificação:Cinéfilo de bancada");
            } else if (percentagem >= 25) {
                System.out.println("Classificação:Só vê ao domingo à tarde");
            } else {
                System.out.println("Classificação:Só veio pelas pipocas");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Erro: ficheiro do quiz não encontrado.");
        }

    }

}
