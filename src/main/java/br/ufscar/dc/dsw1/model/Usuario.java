package br.ufscar.dc.dsw1.model;

public class Usuario {
    private Long id;
    private String nome;
    private String login;
    private String senha;
    private String papel;

    //Construtor para INSERT
    public Usuario(String nome, String login, String senha, String papel){
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.papel = papel;
    }

    //Construtor para Select(com id)
    public Usuario (Long id, String nome, String login, String senha, String papel){
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.papel = papel;
    }

    //Getters
    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getLogin(){
        return login;
    }

    public String getSenha(){
        return senha;
    }

    public String getPapel() {
        return papel;
    }

    //Setters
    public void setId(Long id){
        this.id = id;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setLogin(String login){
        this.login = login;
    }

    public void setSenha(String senha){
    }

    public void setPapel(String papel) {

    }
}
