package demo.authz.models;

public record SubjectRef(
        String type,
        String id
) {
    public static SubjectRef of(String type, String id) {
        return new SubjectRef(type, id);
    }
}
