public class Main{
    public static void main(String args[]){

        // Criação de um objeto 'car' da classe Car, passando os valores iniciais
        // Marca: BMW, Modelo: X6, Ano: 2025, Valor base: 130.000
        Car car = new Car("BMW", "X6", 2025, 130_000);

        // Alterando os atributos do carro usando os métodos set (modificadores)
        car.setModelo("Kicks");
        car.setMarca("Nissan");
        car.setAno(2024);

        // Exibindo os dados atualizados do carro no terminal
        System.out.println(car.getMarca());
        System.out.println(car.getModelo());
        System.out.println(car.getAno());

        // Exibindo o valor de venda do carro (valor base + 10%)
        System.out.println("Valor de venda: R$: " + car.valorVenda());
    }
}