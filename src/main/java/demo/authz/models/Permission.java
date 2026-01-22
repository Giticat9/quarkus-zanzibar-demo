package demo.authz.models;

public record Permission(String name) {
    public static Permission of(String name) {
        return new Permission(name);
    }
}
