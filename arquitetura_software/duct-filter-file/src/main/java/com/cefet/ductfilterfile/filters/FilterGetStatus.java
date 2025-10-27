package filters;

public class FilterGetStatus {
    
    public static StatusEnum getStatus(double avarege){
        if(avarege < 6.0) return StatusEnum.REPROVADO;
        return StatusEnum.APROVADO; 
    }
}
