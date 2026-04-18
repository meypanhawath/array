import java.util.Scanner;

public class MatrixCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        printLogo();

        while (running) {
            System.out.println("\n");
            System.out.println("                MATRIX CALCULATOR MENU                  ");
            System.out.println("========================================================");
            System.out.println("1. Addition (Matrix A and B must be same size)");
            System.out.println("2. Subtraction (Matrix A and B must be same size)");
            System.out.println("3. Multiplication (Matrix A [m x n] and B [n x p])");
            System.out.println("4. Transpose (Flip rows and columns)");
            System.out.println("5. Exit");
            System.out.print("Select operation: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1, 2 -> {
                    System.out.println("\nNote: For +/- both matrices must be the same [row x col].");
                    System.out.print("Enter row: ");
                    int row = input.nextInt();
                    System.out.print("Enter col: ");
                    int col = input.nextInt();

                    int[][] a = inputMatrixElement(input, "Matrix A", row, col);
                    int[][] b = inputMatrixElement(input, "Matrix B", row, col);

                    if (choice == 1) printMatrix(add(a, b));
                    else printMatrix(subtract(a, b));
                }
                case 3 -> {
                    System.out.println("\nNote: Matrix A [m x n] * Matrix B [n x p] results in [m x p].");
                    System.out.print("Enter rowA (m): ");
                    int rowA = input.nextInt();
                    System.out.print("Enter common dimension (n): ");
                    int n = input.nextInt();
                    System.out.print("Enter colB (p): ");
                    int colB = input.nextInt();

                    int[][] a = inputMatrixElement(input, "Matrix A", rowA, n);
                    int[][] b = inputMatrixElement(input, "Matrix B", n, colB);
                    printMatrix(multiply(a, b));
                }
                case 4 -> {
                    System.out.print("Enter row: ");
                    int row = input.nextInt();
                    System.out.print("Enter col: ");
                    int col = input.nextInt();
                    int[][] a = inputMatrixElement(input, "Matrix", row, col);
                    printMatrix(transpose(a));
                }
                case 5 -> {
                    System.out.println("Shutting down...");
                    running = false;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public static int[][] inputMatrixElement(Scanner input, String name, int row, int col) {
        int[][] matrix = new int[row][col];
        System.out.println("Input " + name + " (" + row + "x" + col + "):");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(name + "[" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        }
        return matrix;
    }

    public static int[][] add(int[][] a, int[][] b) {
        int[][] res = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                res[i][j] = a[i][j] + b[i][j];
        return res;
    }

    public static int[][] subtract(int[][] a, int[][] b) {
        int[][] res = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                res[i][j] = a[i][j] - b[i][j];
        return res;
    }

    public static int[][] multiply(int[][] a, int[][] b) {
        int[][] res = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < a[0].length; k++) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    public static int[][] transpose(int[][] a) {
        int[][] res = new int[a[0].length][a.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                res[j][i] = a[i][j];
        return res;
    }

    public static void printMatrix(int[][] matrix) {
        System.out.println("\nResult:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void printLogo() {
        System.out.println(" ██████   ██████            █████               ███                                           ");
        System.out.println("░░██████ ██████            ░░███               ░░░                                            ");
        System.out.println(" ░███░█████░███   ██████   ███████   ████████  ████  █████ █████                              ");
        System.out.println(" ░███░░███ ░███  ░░░░░███ ░░░███░   ░░███░░███░░███ ░░███ ░░███                               ");
        System.out.println(" ░███ ░░░  ░███   ███████   ░███     ░███ ░░░  ░███  ░░░█████░                                ");
        System.out.println(" ░███      ░███  ███░░███   ░███ ███ ░███      ░███   ███░░░███                               ");
        System.out.println(" █████     █████░░████████  ░░█████  █████     █████ █████ █████                              ");
        System.out.println("░░░░░     ░░░░░  ░░░░░░░░    ░░░░░  ░░░░░     ░░░░░ ░░░░░ ░░░░░                               ");
        System.out.println("                                                                                              ");
        System.out.println("   █████████            ████                      ████             █████                      ");
        System.out.println("  ███░░░░░███          ░░███                     ░░███            ░░███                       ");
        System.out.println(" ███     ░░░   ██████   ░███   ██████  █████ ████ ░███   ██████   ███████    ██████  ████████ ");
        System.out.println("░███          ░░░░░███  ░███  ███░░███░░███ ░███  ░███  ░░░░░███ ░░░███░    ███░░███░░███░░███");
        System.out.println("░███           ███████  ░███ ░███ ░░░  ░███ ░███  ░███   ███████   ░███    ░███ ░███ ░███ ░░░ ");
        System.out.println("░░███     ███ ███░░███  ░███ ░███  ███ ░███ ░███  ░███  ███░░███   ░███ ███░███ ░███ ░███     ");
        System.out.println(" ░░█████████ ░░████████ █████░░██████  ░░████████ █████░░████████  ░░█████ ░░██████  █████    ");
        System.out.println("  ░░░░░░░░░   ░░░░░░░░ ░░░░░  ░░░░░░    ░░░░░░░░ ░░░░░  ░░░░░░░░    ░░░░░   ░░░░░░  ░░░░░     ");
    }
}