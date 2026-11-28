import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main

    public static void main(String[] args) throws FileNotFoundException  {
        Scanner sc = new Scanner(new File("dados.txt"));

        String[] pessoas = lerNomes(sc);

        String[] redes = lerNomes(sc);

        int[][] tempos = lerTempos(sc, pessoas.length, redes.length);

        mostrarTabela(pessoas, redes, tempos);

        mostrarUtilizacaoDiaria(pessoas, tempos);

        System.out.println();

        mostrarUtilizadoresMaisAtivos(redes, pessoas, tempos);

        System.out.println();

        mostrarMediaGeral(tempos);

        System.out.println();

        mostrarAcimaDaMedia(pessoas, tempos);

        System.out.println();

        mostrarRedeSocialMaisUsada(pessoas, redes, tempos);

        System.out.println();

        mostrarPercentagemDeUso(pessoas, redes, tempos);

        System.out.println();

        mostrarPerfilDeUtilizador(pessoas, tempos);

        System.out.println();

        mostrarUsoDeRedeSocial(pessoas,redes,tempos);

        System.out.println();

        mostrarMaisEquilibrados(pessoas,tempos);
        sc.close();
    }


    public static String[] lerNomes(Scanner ler) {
        String linha = ler.nextLine();
        String[] nomes = linha.split(",");

        for (int i = 0; i < nomes.length; i++) {
            nomes[i] = nomes[i].trim();
        }

        return nomes;
    }

    //ler a matriz com os minutos (uma linha por pessoa, uma coluna por rede)

    public static int[][] lerTempos(Scanner ler, int numeroPessoas, int numeroRedes) {
        int[][] tempos = new int[numeroPessoas][numeroRedes];
        for (int j = 0; j < numeroPessoas; j++) {
            for (int k = 0; k < numeroRedes; k++) {
                tempos[j][k] = ler.nextInt();
            }
        }

        return tempos;

    }

    public static void mostrarTabela(String[] pessoas, String[] redes, int[][] tempos) {

        System.out.println("b) Social Media Usage (minutes/day)");
        System.out.printf("%-22s", "");

        for (int k = 0; k < redes.length; k++) {
            System.out.printf("%-12s", redes[k]);
        }
        System.out.println();

        for (int j = 0; j < pessoas.length; j++) {
            System.out.printf("%-12s", pessoas[j]);
            for (int k = 0; k < redes.length; k++) {
                System.out.printf("%12d", tempos[j][k]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void mostrarUtilizacaoDiaria(String[] pessoas, int[][] tempos) {

        System.out.println("c) Daily Usage");

        for (int l = 0; l < pessoas.length; l++) {

            int soma = 0;

            for (int m = 0; m < tempos[l].length; m++) {

                soma = soma + tempos[l][m];
            }

            double media = (double) soma / tempos[l].length;

            System.out.printf("%-13s:   %d min (%5.1f min average/network)%n", pessoas[l], soma, media);
        }

    }

    public static void mostrarUtilizadoresMaisAtivos(String[] redes, String[] pessoas, int[][] tempos) {

        System.out.println("d) Most active users");

        for (int n = 0; n < redes.length; n++) {

            int maior = tempos[0][n];

            for (int i = 1; i < pessoas.length; i++) {

                if (tempos[i][n] > maior) {

                    maior = tempos[i][n];
                }

            }

            System.out.printf("%-13s: ", redes[n]);

            for (int o = 0; o < pessoas.length; o++) {
                if (tempos[o][n] == maior) {
                    System.out.printf("\"%s\" ", pessoas[o]);
                }
            }

            System.out.println();
        }
    }

    public static double mostrarMediaGeral(int[][] tempos) {
        int soma = 0;
        int contador = 0;

        for (int i1 = 0; i1 < tempos.length; i1++) {
            for (int j1 = 0; j1 < tempos[i1].length; j1++) {
                soma += tempos[i1][j1];
                contador++;
            }

        }

        return (double) soma / contador;
    }

   public static void mostrarAcimaDaMedia(String[] pessoas, int[][] tempos) {
        System.out.println("e) Users consistently above average");

        int numRedes = tempos[0].length;
        double[] mediasRedes = new double[numRedes];

        for (int j = 0; j < numRedes; j++) {
            int somaRede = 0;
            for (int i = 0; i < pessoas.length; i++) {
                somaRede += tempos[i][j];
            }
            mediasRedes[j] = (double) somaRede / pessoas.length;
        }

        int contador = 0;
        for (int i = 0; i < pessoas.length; i++) {
            boolean acimaEmTodas = true;
            for (int j = 0; j < numRedes; j++) {
                if (tempos[i][j] <= mediasRedes[j]) {
                    acimaEmTodas = false;
                }
            }
            if (acimaEmTodas) {
                System.out.printf("\"%s\"%n", pessoas[i]);
                contador++;
            }
        }

        if (contador == 0) {
            System.out.println("none");
        }
    }

    public static void mostrarRedeSocialMaisUsada(String[] pessoas, String[] redes, int[][] tempos) {

        System.out.println("f) Most used social network");

        for (int i2 = 0; i2 < pessoas.length; i2++) {

            int a = tempos[i2][0];

            for (int j2 = 1; j2 < redes.length; j2++) {
                if (tempos[i2][j2] > a) {
                    a = tempos[i2][j2];
                }
            }

            System.out.printf("%-12s: ", pessoas[i2]);

            for (int j2 = 0; j2 < redes.length; j2++) {
                if (tempos[i2][j2] == a) {
                    System.out.printf("[%s] ", redes[j2]);
                }
            }

            System.out.println();
        }
    }

    public static void mostrarPercentagemDeUso(String[] pessoas, String[] redes, int[][] tempos) {

        System.out.println("g) Percentage of use");

        System.out.printf("%-10s", "");

        for (int j3 = 0; j3 < redes.length; j3++) {
            System.out.printf("%12s", redes[j3]);
        }

        System.out.println();

        for (int i3 = 0; i3 < pessoas.length; i3++) {

            int soma = 0;

            for (int j3 = 0; j3 < redes.length; j3++) {
                soma += tempos[i3][j3];
            }

            System.out.printf("%-10s", pessoas[i3]);

            for (int j3 = 0; j3 < redes.length; j3++) {

                if (tempos[i3][j3] != 0) {
                    double percentagem = (double) tempos[i3][j3] / soma * 100;
                    System.out.printf("%11.2f%%", percentagem);
                } else {
                    System.out.printf("%12s", "");
                }
            }

            System.out.println();
        }
    }

    public static void mostrarPerfilDeUtilizador(String[] pessoas, int[][] tempos) {
        System.out.println("h) Users profile");

        String[][] nomes = new String[4][pessoas.length];
        int[] quantidade = new int[4];
        int[] perfilpessoa = new int[pessoas.length];

        for (int i4 = 0; i4 < pessoas.length; i4++) {
            int total = 0;

            for (int j4 = 0; j4 < tempos[i4].length; j4++) {
                total += tempos[i4][j4];
            }

            if (total < 90) {
                nomes[0][0] = pessoas[i4];
                quantidade[0]++;
                perfilpessoa[i4] = 0;
            } else if (total <= 180) {
                nomes[1][1] = pessoas[i4];
                quantidade[1]++;
                perfilpessoa[i4] = 1;
            } else if (total <= 300) {
                nomes[2][2] = pessoas[i4];
                quantidade[2]++;
                perfilpessoa[i4] = 2;
            } else {
                nomes[3][3] = pessoas[i4];
                quantidade[3]++;
                perfilpessoa[i4] = 3;
            }
        }

        System.out.printf("%-15s%-14s%-16s%s%n", "Moderate", "Regular", "Intensive", "Very Intensive");

        System.out.println("--------------|-------------|---------------|-----------------");

        int maior = quantidade[0];

        for (int i5 = 1; i5 < quantidade.length; i5++) {
            if (quantidade[i5] > maior) {
                maior = quantidade[i5];
            }
        }

        for (int i6 = 0; i6 < pessoas.length; i6++) {
            for (int j6 = 0; j6 < 4; j6++) {
                if (perfilpessoa[i6] == j6) {
                    System.out.printf("%-15s", pessoas[i6]);
                } else {
                    System.out.printf("%-15s", "");
                }
            }
            System.out.println();
        }
    }

    public static void mostrarUsoDeRedeSocial(String[] pessoas, String[] redes, int[][] tempos) {
        System.out.println("i) Use of social networks.");

        int[] soma = new int[redes.length];
        int[] utilizadores = new int[redes.length];
        String[] redesOrdenadas = new String[redes.length];

        int total = 0;

        for (int j = 0; j < redes.length; j++) {
            redesOrdenadas[j] = redes[j];
        }

        for (int i = 0; i < pessoas.length; i++) {
            for (int j = 0; j < redes.length; j++) {
                soma[j] += tempos[i][j];
                total += tempos[i][j];

                if (tempos[i][j] > 0) {
                    utilizadores[j]++;
                }
            }
        }

        for (int i = 0; i < redes.length - 1; i++) {
            for (int j = i + 1; j < redes.length; j++) {

                boolean trocar = false;

                if (soma[j] > soma[i]) {
                    trocar = true;
                } else if (soma[j] == soma[i]) {
                    if (utilizadores[j] > utilizadores[i]) {
                        trocar = true;
                    } else if (utilizadores[j] == utilizadores[i]
                            && redesOrdenadas[j].compareTo(redesOrdenadas[i]) < 0) {
                        trocar = true;
                    }
                }

                if (trocar) {
                    int aux = soma[i];
                    soma[i] = soma[j];
                    soma[j] = aux;

                    aux = utilizadores[i];
                    utilizadores[i] = utilizadores[j];
                    utilizadores[j] = aux;

                    String auxNome = redesOrdenadas[i];
                    redesOrdenadas[i] = redesOrdenadas[j];
                    redesOrdenadas[j] = auxNome;
                }
            }
        }

        for (int i = 0; i < redes.length; i++) {
            double percentagem = (double) soma[i] / total * 100;
            int estrelas = (int) Math.round(percentagem / 5);

            System.out.printf("%-12s |", redesOrdenadas[i]);

            for (int j = 0; j < estrelas; j++) {
                System.out.print("*");
            }

            System.out.printf(" %6.2f%%%n", percentagem);
        }

        System.out.println("             +----+----+----+----+");
        System.out.println("             %    25   50   75   100");
    }

    public static int calcularDiferenca(int[] linha) {
        int max = linha[0];
        int min = linha[0];

        for (int i = 1; i < linha.length; i++) {
            if (linha[i] > max) {
                max = linha[i];
            }
            if (linha[i] < min) {
                min = linha[i];
            }
        }
        int diferenca = max-min;
        return diferenca;
    }

    public static void mostrarMaisEquilibrados(String[] pessoas, int[][] tempos) {
        int[] diferencas = new int[tempos.length];
        int menor = Integer.MAX_VALUE;

        for (int p = 0; p < tempos.length; p++) {
            diferencas[p] = calcularDiferenca(tempos[p]);
            if (diferencas[p] < menor) {
                menor = diferencas[p];
            }
        }

        System.out.println("j) Most balanced users");
        System.out.print("{");

        boolean primeiro = true;
        for (int p = 0; p < pessoas.length; p++) {
            if (diferencas[p] == menor) {
                if (!primeiro) {
                    System.out.print(", ");
                }
                System.out.print("\"" + pessoas[p] + "\"");
                primeiro = false;
            }
        }
        System.out.println("}");
    }

}
