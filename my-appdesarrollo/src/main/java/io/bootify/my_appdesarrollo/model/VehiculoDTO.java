package io.bootify.my_appdesarrollo.model;

import jakarta.validation.constraints.Size;


public class VehiculoDTO {

    private Long id;

    @Size(max = 10)
    private String placa;

    private Long conductor;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(final String placa) {
        this.placa = placa;
    }

    public Long getConductor() {
        return conductor;
    }

    public void setConductor(final Long conductor) {
        this.conductor = conductor;
    }

}
