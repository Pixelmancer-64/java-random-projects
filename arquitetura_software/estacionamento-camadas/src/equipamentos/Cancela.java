package equipamentos;

import validacao.AngleOutOfBoundException;

public class Cancela {

    private Double angulo = 0.0;

    public void abrir(){
        this.angulo += 90.0;
    }

    public void fechar() throws AngleOutOfBoundException{

        if(this.angulo == 0.0) throw new AngleOutOfBoundException("Catraca já está fechada"); 
        if(this.angulo - 90.0 < 0.0) throw new AngleOutOfBoundException("O ângulo atual da cancela não permite a ação fechar.");

        this.angulo = 0.0;
    }


}
