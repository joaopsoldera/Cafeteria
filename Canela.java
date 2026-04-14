public class Canela extends BebidaDecorator{
    // Acréscimo de Canela à Bebida adiciona 2 reais ao preço

    public Canela(Bebida bebida){
        super(bebida);
    }

    @ Override
    public float getPreco(){
        return super.getPreco() + 2;
    }
}
