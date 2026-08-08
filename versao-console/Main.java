import java.util.ArrayList;

public class Main {
//metodo princial, ou seja roda o programa como um todo partindo daqui, como um startpoint 
    public static void main(String[] args) {

      
        ArrayList<Financiamento> financiamentos = new ArrayList<>();

       //financiamentos inseridos manualmente
        financiamentos.add(new Financiamento(200000.0, 220000.0));
        financiamentos.add(new Financiamento(300000.0, 380000.0));
        financiamentos.add(new Financiamento(150000.0, 155000.0));
        financiamentos.add(new Financiamento(250000.0, 275000.0));

        double totalImoveis = 0.0;
        double totalFinanciamentos = 0.0;
//exibe os detalhes de financiamento no console
        System.out.println("--- Detalhes dos Financiamentos ---");

//torna os valores usando um loop que passa por cada objeto
        for (Financiamento f : financiamentos) {
            
            totalImoveis = totalImoveis + f.getValorImovel();
            totalFinanciamentos = totalFinanciamentos + f.getValorFinanciamento();
//mostra as interações que foram aplicada abteriormente no console
            System.out.println(
                "Financiamento – valor do imóvel: R$ " + f.getValorImovel() +
                ", valor do financiamento: R$ " + f.getValorFinanciamento()
            );
        }
//gracinha pra deixar bonitinho no console :p
        System.out.println("-------------------------------------");

       // Exibe o valor TOTAL 
        System.out.println("Total de todos os imóveis: R$ " + totalImoveis);
        System.out.println("Total de todos os financiamentos: R$ " + totalFinanciamentos);
    }
}