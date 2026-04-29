package br.ufscar.dc.dsw1.model;

public class Tarefa {
    private Long id;
    private String descricao;
    private Long usuarioId;

    //Construtor para INSERT (sem id)
    public Tarefa(String descricao, Long usuarioId) {
        this.descricao = descricao; //this descricao = atributo da classe; descricao = parametro do construtor;
                                    //entao essa linha significa que o atributo da classe recebe
                                    //o valor do parametro do construtor
        this.usuarioId = usuarioId;
    }

    //Construtor para SELECT (com id)
    public Tarefa(Long id, String descricao, Long usuarioId) {
        this.id = id;
        this.descricao = descricao;
        this.usuarioId = usuarioId;
    }

    //Getters
    public Long getId(){
        return id; //Nao precisa ser this.id porque aqui não há ambiguidade.
    }

    public String getDescricao(){
        return descricao;
    }

    public Long getUsuarioId(){
        return usuarioId;
    }

    //Setters
    public void setId(Long id){
        this.id = id;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public void setUsuarioId(Long usuarioId){
        this.usuarioId = usuarioId;
    }


}
