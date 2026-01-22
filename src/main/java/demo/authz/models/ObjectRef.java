package demo.authz.models;

public record ObjectRef(
        String type,
        String id
) {
    public static ObjectRef of(String type, String id) {
        return new ObjectRef(type, id);
    }
}
