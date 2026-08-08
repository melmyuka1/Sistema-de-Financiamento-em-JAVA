public class Financiamento {
//objetos, ou seja atributos que guardam as caracteristicas de um financiamento
    private double valorImovel;
    private double valorFinanciamento;

   
    public Financiamento(double valorImovel, double valorFinanciamento) {
       
        if (valorImovel <= 0) {
           //'puxa' as variaveis e em seguida valida se o valor inserido para elas é valido
            throw new IllegalArgumentException("O valor do imóvel deve ser maior que zero.");
        }
        
        
        //guarda os valores do imovel e financiamento, adicionado-os ao objeto
        //. O this serve para dizer 'ei, estou me referindo ao atributo DESSA classe
        // e não à variável que acabei de receber com o mesmo nome
        this.valorImovel = valorImovel;
        this.valorFinanciamento = valorFinanciamento;
    }

    //retorna o valor do imovel
    public double getValorImovel() {
        return this.valorImovel;
    }
    //ambos usando metodo de acesso, que retorna o valor do atributo privado 
//rertona o valor do financiamento
    public double getValorFinanciamento() {
        return this.valorFinanciamento;
    }
}