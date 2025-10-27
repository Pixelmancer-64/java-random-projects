package controlador;

import equipamentos.Cancela;
import equipamentos.Semaforo;
import equipamentos.Sirene;

public class ControladorVeicular {
    
    private Cancela cancela;
    private Semaforo semaforo_interno;
    private Semaforo semaforo_externo;
    private Sirene sirene;


    public ControladorVeicular(){
        this.cancela = new Cancela();
        this.semaforo_externo = new Semaforo();
        this.semaforo_interno = new Semaforo();
        this.sirene = new Sirene();


    }

    public void entrada(){

    }

    public void saida(){

    }

    public void encerramento(){

    }
}
