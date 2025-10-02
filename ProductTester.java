import java.util.Scanner;
public class ProductTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int maxSize;

        do {
            System.out.print("Insira o número de produtos que gostaria de adicionar: ");
            System.out.println("Insira “0” (zero) se não quiser adicionar mais produtos: ");
            
            if (scanner.hasNextInt()) {
                maxSize = scanner.nextInt();
                if (maxSize < 0) {
                    System.out.println("Valor incorreto inserido");
                }
            } else {
                scanner.nextLine(); 
                maxSize = -1; 
                System.out.println("Valor incorreto inserido");
            }
            
            scanner.nextLine();
            
        } while (maxSize < 0);

        if (maxSize == 0) {
            System.out.println("Não há produtos!");
            scanner.close();
            return;
        }

        else {
            System.out.println("Você escolheu adicionar " + maxSize + " produtos.");

            Produto[] Produtos = new Produto[maxSize];

            for (int i = 0; i < maxSize; i++) {
                scanner.nextLine();

                System.out.println("\n--- Entrada para o produto " + (i + 1) + " ---");
                int tempNumber;
                String tempName;
                int tempQty;
                double tempPrice;

                System.out.print("Digite o número do item: ");
                tempNumber = scanner.nextInt();
                scanner.nextLine(); 

                System.out.print("Digite o nome do produto: ");
                tempName = scanner.nextLine();

                System.out.print("Digite a quantidade em estoque: ");
                tempQty = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Digite o preço por unidade: ");
                tempPrice = scanner.nextDouble();
                scanner.nextLine();

                Produtos[i] = new Produto(tempNumber, tempName, tempQty, tempPrice);
                if (i == 0) {
                    Produtos[i].setAtivo(false);
                }
            }

            System.out.println("\n--- Lista de todos os produtos no array ---");
            for (Produto p : Produtos) {
                System.out.println(p);
            }
        }

        scanner.close();
    }
}