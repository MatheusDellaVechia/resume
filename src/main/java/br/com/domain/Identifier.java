package br.com.domain;

public abstract class Identifier {
    
    private Long value;
    
    public Identifier(Long value) {
        this.value = value;
    }

    public static Long newValue() {
        return -1L;
    }

    public Long getValue() {
        return value;
    }

}
