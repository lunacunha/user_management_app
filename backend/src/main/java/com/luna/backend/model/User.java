package com.luna.backend.model;

public class User {
    private int id;
    private String name;
    private String email;

    public User() {}

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // equals(): verifica se dois objetos representam o mesmo user
    @Override
    public boolean equals(Object obj) {
        if (this == obj) { // para ver se sao o mesmo objeto em memoria
            return true;
        }
        if (!(obj instanceof User)) { // para ver se o obj recebido é do tipo User
            return false; // tambem devolve false se for null
        }
        User user = (User) obj; // faz o casting para poder aceder ao atributos de User
        return this.id == user.id; // compara os ids dos dois users
    }

    // hashCode(): devolve um valor numérico que permite localizar objetos em collections como HashSet e HashMap
    @Override
    public int hashCode() {
        return this.id;
    }

    // toString(): devolve uma representação textual do objeto e dos seus atributos
    @Override
    public String toString() {
        return "user: " + id + ", " + name + ", " + email;
    }
}



