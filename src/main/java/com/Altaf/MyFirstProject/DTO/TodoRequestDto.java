package com.Altaf.MyFirstProject.DTO;

public class TodoRequestDto {
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    private String name;
    private Boolean status;
}
