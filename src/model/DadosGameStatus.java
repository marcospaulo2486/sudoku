package model;

public enum DadosGameStatus {

    NON_STARTED("não iniciado"),
    INCOMPLETE("incompleto"),
    COMPLETE("completo");
    private String label;

    DadosGameStatus(final String label){
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
