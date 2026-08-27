package az.turaz.domain;

/** ADMIN - her seye icaze var, istifadeciler daxil. EDITOR - yalniz kontent. */
public enum Role {
    ADMIN,
    EDITOR;

    public String authority() {
        return "ROLE_" + name();
    }
}
