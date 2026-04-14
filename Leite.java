public class Leite extends BebidaDecorator{
    // Acréscimo de Leite à Bebida adiciona 2 reais ao preço
    
    public Leite(Bebida bebida){
        super(bebida);
    }

    @ Override
    public float getPreco(){
        return super.getPreco() + 2;
    }
}
