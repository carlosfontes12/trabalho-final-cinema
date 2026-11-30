package Funcoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class BibliotecaFicheiros {

    /** Função que conta o número de colunas do ficheiro
     *
     * @param caminho para o ficheiro
     * @param separador usado
     * @return número de colunas da primeira linha
     * @throws FileNotFoundException quando não encontra o ficheiro
     */
    public static int contarColunasFicheiro(String caminho, String separador) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String cabecalho = sc.nextLine();
        String[] cabecalhoSeparado = cabecalho.split(separador);
        sc.close();

        return cabecalhoSeparado.length;
    }

    /** Função que lê o conteúdo de um ficheiro para uma matriz, excluindo
     * cabeçalho
     *
     * @param caminho Caminho para o ficheiro
     * @param separador caracter que separa as colunas
     * @return Matriz (String) c/ o conteúdo do ficheiro
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static String[][] lerFicheiroParaMatriz(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarLinhasFicheiro(caminho);
        int numeroColunasFicheiro = contarColunasFicheiro(caminho, separador);

        String[][] matriz = new String[numeroLinhasFicheiro - 1][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        // Avançar cabeçalho
        sc.nextLine();

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matriz[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        sc.close();
        return matriz;
    }

    /** Função que imprime uma matriz
     *
     * @param matriz Matriz a ser impressa
     */
    public static void imprimirMatriz(String[][] matriz) {

        // Impressão da matriz
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[0].length; coluna++) {
                System.out.print(matriz[linha][coluna] + "\t | ");
            }
            System.out.println();
        }
    }

    /** Função que imprime um ficheiro
     *
     * @param caminho Caminho para o ficheiro a ser impresso (com extensão:
     * .txt, .csv, etc)
     * @throws FileNotFoundException O ficheiro não existe
     */
    public static void imprimirFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
        sc.close();
    }

    /** Função que escreve, num ficheiro
     *
     * @param caminho Caminho para o ficheiro a ser escrito
     * @param conteudo Conteúdo que queremos escrever
     * @throws FileNotFoundException Se o ficheiro existir apaga e escreve de
     * novo | Se o ficheiro não existir, cria um novo
     */
    public static void escreverFicheiro(String caminho, String conteudo) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        PrintWriter pw = new PrintWriter(ficheiro);

        pw.println(conteudo);

        pw.close();
    }

    /** Função que copia o conteúdo de um ficheiro para outro ficheiro
     *
     * @param caminhoOriginal Caminho do ficheiro original (que contém a
     * informação)
     * @param caminhoCopia Caminho do ficheiro cópia (onde queremos colocar a
     * informação)
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static void copiarFicheiro(String caminhoOriginal, String caminhoCopia) throws FileNotFoundException {

        File ficheiroOriginal = new File(caminhoOriginal);
        Scanner sc = new Scanner(ficheiroOriginal);

        File ficheiroCopia = new File(caminhoCopia);
        PrintWriter pw = new PrintWriter(ficheiroCopia);

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            pw.println(linhaAtual);
        }

        pw.close();
        sc.close();

    }

    /** Soma todos os números inteiros de um ficheiro.
     *
     * @param caminho Caminho para o ficheiro
     * @return a soma dos números do ficheiro
     * @throws FileNotFoundException quando não encontra o ficheiro
     */
    public static int somarNumerosFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int total = 0;

        while (sc.hasNextInt()) {
            int numeroAtual = sc.nextInt();
            total += numeroAtual;
        }

        sc.close();
        return total;

    }

    /** Função para contar linhas de um ficheiro
     *
     * @param caminho do ficheiro
     * @return o número de linhas do ficheiro
     * @throws FileNotFoundException quando não encontra o ficheiro
     */
    public static int contarLinhasFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas = 0;

        while (sc.hasNextLine()) {
            numeroLinhas++;
            sc.nextLine();
        }

        sc.close();
        return numeroLinhas;

    }

    /** Conta as palavras de um ficheiro.
     *
     * @param caminho Caminho para o ficheiro
     * @return o número de palavras do ficheiro
     * @throws FileNotFoundException quando não encontra o ficheiro
     */
    public static int contarPalavrasFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroPalavras = 0;

        while (sc.hasNext()) {
            numeroPalavras++;
            sc.next();
        }

        sc.close();
        return numeroPalavras;

    }

    /** Lê um ficheiro sem cabeçalho (ex.: salas) para uma matriz, incluindo
     * todas as linhas.
     *
     * @param caminho do ficheiro CSV
     * @param separador utilizado no ficheiro CSV
     * @return matriz com todas as linhas do ficheiro
     * @throws FileNotFoundException quando não encontra o ficheiro
     */
    public static String[][] lerFicheiroParaMatrizSemCabecalho(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarLinhasFicheiro(caminho);
        int numeroColunasFicheiro = contarColunasFicheiro(caminho, separador);

        String[][] matriz = new String[numeroLinhasFicheiro][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matriz[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        sc.close();
        return matriz;
    }

    /** Escreve uma matriz de strings num ficheiro CSV utilizando o separador
     * especificado.
     *
     * @param caminho caminho do ficheiro CSV onde a matriz será escrita
     * @param matriz matriz de strings a ser escrita no ficheiro CSV
     * @param separador separador a ser utilizado no ficheiro CSV
     * @throws FileNotFoundException se não for possível criar ou escrever o ficheiro
     */
    public static void escreverMatriz(String caminho, String[][] matriz, String separador) throws FileNotFoundException {

        PrintWriter pw = new PrintWriter(caminho);
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                pw.print(matriz[i][j]);
                if (j < matriz[i].length - 1) {
                    pw.print(separador);
                }
            }
            pw.println();
        }
        pw.close();
    }

}
