public class Salario {
    // Método principal: é o ponto de início da execução do programa.
    public static void main(String[] args) throws Exception {
        // Nome do funcionário usado no exemplo.
        String nome = "Lucas";

        // Valor de referência usado nos cálculos.
        double salarioMinimo = 1621.00; // Salário mínimo atual

        // Percentuais escritos em forma decimal: 0.20 = 20%, 0.25 = 25% e 0.10 = 10%.
        double piso = 0.20; // 20% do salário mínimo
        double horasExtras = 0.25; // 25% do salário mínimo
        double ajudadeCusto = 0.10; // 10% do salário mínimo

        // Soma o salário mínimo, o piso e as horas extras; depois desconta a ajuda de custo.
        double salarioUsual = salarioMinimo + (piso * salarioMinimo) + (horasExtras * salarioMinimo) - (ajudadeCusto * salarioMinimo);

        // Exibe o valor de cada parcela com duas casas decimais.
        System.out.println("Salário mínimo: R$ " + String.format("%.2f", salarioMinimo));
        System.out.println("Piso salarial: R$ " + String.format("%.2f", piso * salarioMinimo));
        System.out.println("Horas extras: R$ " + String.format("%.2f", horasExtras * salarioMinimo));
        System.out.println("Ajuda de custo: R$ " + String.format("%.2f", ajudadeCusto * salarioMinimo));

        // Mostra o salário calculado e identifica o funcionário.
        System.out.println("Salário usual: R$ " + String.format("%.2f", salarioUsual));
        System.out.println("Nome do funcionário: " + nome + " - Salário usual: R$ " + String.format("%.2f", salarioUsual));
   }
}
