public class Chantilly extends BebidaDecorator{
    // Acréscimo de Chantilly adiciona 5 reais ao preço.
    public Chantilly(Bebida bebida){
        super(bebida);
    }

    @ Override
    public float getPreco(){
        return super.getPreco() + 5;
    }
}
