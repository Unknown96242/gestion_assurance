package org.ghost.gestion_assurance.enumaration;

public enum AssuranceEnum {
    Habitat("Assurance Habitation"),
    Auto("Assurance Auto");

    public final String label;

    AssuranceEnum(String label) {
        this.label = label;
    }

}
