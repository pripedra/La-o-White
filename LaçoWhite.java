Exercício 1


int contador = 100;

while (contador <= 200) {
    System.out.println(contador);
    contador++;
}

Exercício 2

Scanner sc = new Scanner(System.in);

int contador = 1;
int pares = 0;
int impares = 0;
int num;

while (contador <= 10) {
    System.out.print("Digite o " + contador + "º número: ");
    num = sc.nextInt();

    if (num % 2 == 0) {
        pares++;
    } else {
        impares++;
    }

    contador++;
}

System.out.println("Total de pares: " + pares);
System.out.println("Total de ímpares: " + impares);

Exercício 3

Scanner sc = new Scanner(System.in);

System.out.print("Digite um número: ");
int limite = sc.nextInt();

int valor = 1;

while (valor <= limite) {
    System.out.print(valor + " ");
    valor *= 2;
}

Exercício 4

int n = 10;

do {
    System.out.println("A metade de " + n + " é " + (n / 2.0));
    n++;
} while (n <= 20);

Exercício 5

int i = 1;

do {
    System.out.println("5 x " + i + " = " + (5 * i));
    i++;
} while (i <= 10);

Exercício 6

Scanner sc = new Scanner(System.in);

int contador = 1;
int num;
int menor;

// leitura do primeiro número
System.out.print("Digite o 1º número: ");
menor = sc.nextInt();

while (contador < 10) {
    System.out.print("Digite o " + (contador + 1) + "º número: ");
    num = sc.nextInt();

    if (num < menor) {
        menor = num;
    }

    contador++;
}

System.out.println("O menor número digitado é: " + menor);

Exercício 7

Scanner sc = new Scanner(System.in);

int contador = 1;
int saudaveis = 0;
double altura, peso, imc;

while (contador <= 10) {
    System.out.print("Altura da pessoa " + contador + ": ");
    altura = sc.nextDouble();

    System.out.print("Peso da pessoa " + contador + ": ");
    peso = sc.nextDouble();

    imc = peso / (altura * altura);

    if (imc >= 18.5 && imc <= 24.9) {
        saudaveis++;
    }

    contador++;
}

System.out.println("Pessoas com IMC entre 18,5 e 24,9: " + saudaveis);

Exercício 8

Scanner sc = new Scanner(System.in);

double nota1, nota2, media;

for (int i = 1; i <= 5; i++) {

    // nota 1
    do {
        System.out.print("Digite a primeira nota do aluno " + i + ": ");
        nota1 = sc.nextDouble();
    } while (nota1 < 0 || nota1 > 10);

    // nota 2
    do {
        System.out.print("Digite a segunda nota do aluno " + i + ": ");
        nota2 = sc.nextDouble();
    } while (nota2 < 0 || nota2 > 10);

    media = (nota1 + nota2) / 2;

    System.out.println("Média do aluno " + i + ": " + media);
}

Exercício 9

    System.out.print("Código do produto: ");
    codigo = sc.nextInt();

    System.out.print("Quantidade: ");
    quantidade = sc.nextInt();

    switch (codigo) {
        case 100: totalProduto = quantidade * 1.20; break;
        case 101: totalProduto = quantidade * 1.30; break;
        case 102: totalProduto = quantidade * 1.50; break;
        case 103: totalProduto = quantidade * 1.20; break;
        case 104: totalProduto = quantidade * 1.30; break;
        case 105: totalProduto = quantidade * 1.00; break;
        default:
            System.out.println("Código inválido!");
            continue;  
    }

    System.out.println("Total do produto: R$ " + totalProduto);

    totalGeral += totalProduto;

    System.out.print("Deseja comprar mais? (1 = sim / 0 = não): ");
    continuar = sc.nextInt();
}

System.out.println("Valor total da compra: R$ " + totalGeral);