public class Car {

    // Atributos privados da classe (somente acessados dentro da classe)
    // Os atributos são declarados como 'private' seguindo o conceito de *encapsulamento*
    private String marca;
    private String modelo;
    private int ano;
    private int valorBase;

    // Construtor da classe: usado para criar um novo carro com valores iniciais
    Car(String marca, String modelo, int ano, int valorBase){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valorBase = valorBase;
    }

    // Calcula o valor final de venda (acréscimo de 10% sobre o valor base)
    public double valorVenda(){
        double valorFinal = (valorBase * 0.10) + valorBase;
        return valorFinal;
    }

    // Métodos "getters" (acessores) para obter os valores dos atributos
    public String getMarca(){
        return marca;
    }

    public String getModelo(){
        return modelo;
    }

    public int getAno(){
        return ano;
    }

    // Métodos "setters" (modificadores) para alterar os valores dos atributos
    public void setModelo (String modelo) {
        this.modelo = modelo;
    }

    public void setMarca (String marca){
        this.marca = marca;
    }

    public void setAno (int ano){
        this.ano = ano;
    }

}
