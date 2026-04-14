public class CaldaChocolate extends BebidaDecorator{
    // Acrésimo de Calda de Chocolate à Bebida adiciona 5 reais ao preço.
    public CaldaChocolate(Bebida bebida){
        super(bebida);
    }

    @Override
    public float getPreco(){
        return super.getPreco() + 5;
    }
}
