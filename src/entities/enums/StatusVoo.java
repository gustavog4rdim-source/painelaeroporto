package entities.enums;

public enum StatusVoo {
	
	//Atualizar método de avancarStatus em caso de alterações do Enum
    PREVISTO("PREVISTO"),
    CONFIRMADO("CONFIRMADO"),
    EMBARQUE_EM_CURSO("EMBARQUE EM CURSO"),
    EMBARQUE_ENCERRADO("EMBARQUE ENCERRADO"),
    DECOLOU("DECOLOU");
	
	private final String descricao;
	
	StatusVoo(String descricao){
		
		this.descricao = descricao;
	}
	
	public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
    
}