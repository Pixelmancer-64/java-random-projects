package filters;

public enum StatusEnum {
    
    APROVADO("Aprovado"),
    REPROVADO("Reprovado");

    private final String text;

    StatusEnum(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

}
