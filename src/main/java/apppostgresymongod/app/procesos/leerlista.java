package apppostgresymongod.app.procesos;

public class leerlista<T> {
    private T dato;
    
    public leerlista(T dato){
        this.dato=dato;
    }
    
    public T getDato(){
        return dato;
    }   
}