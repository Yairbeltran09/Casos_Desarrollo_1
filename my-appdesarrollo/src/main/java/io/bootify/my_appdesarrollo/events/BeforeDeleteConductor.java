package io.bootify.my_appdesarrollo.events;


public class BeforeDeleteConductor {

    private Long id;

    public BeforeDeleteConductor(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

}
