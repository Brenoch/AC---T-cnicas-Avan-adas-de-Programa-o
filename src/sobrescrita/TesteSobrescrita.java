package sobrescrita;

public class TesteSobrescrita {

    public static void main(String[] args) {
        Animal meuAnimal1 = new Cachorro();
        Animal meuAnimal2 = new Gato();

        meuAnimal1.emitirSom();
        meuAnimal2.emitirSom();

    }
}
