public class BebidaDecorator implements Bebida{
    
    protected Bebida bebida;

    public BebidaDecorator(Bebida bebida){
        this.bebida = bebida;
    }

    public float getPreco(){
        return this.bebida.getPreco();
    }
}
