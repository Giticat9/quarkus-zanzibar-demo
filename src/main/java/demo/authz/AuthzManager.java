package demo.authz;

import com.authzed.api.v1.*;
import demo.authz.models.ObjectRef;
import demo.authz.models.Permission;
import demo.authz.models.SubjectRef;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class AuthzManager {
    @Inject
    AuthzClient client;

    public boolean checkPermission(
            ObjectRef resource,
            Permission permission,
            SubjectRef subject
    ) {
        CheckPermissionRequest checkPermissionRequest = CheckPermissionRequest
                .newBuilder()
                .setResource(
                        ObjectReference
                                .newBuilder()
                                .setObjectType(resource.type())
                                .setObjectId(resource.id())
                )
                .setPermission(permission.name())
                .setSubject(
                        SubjectReference
                                .newBuilder()
                                .setObject(
                                        ObjectReference
                                                .newBuilder()
                                                .setObjectType(subject.type())
                                                .setObjectId(subject.id())
                                )
                )
                .build();

        CheckPermissionResponse checkPermissionResponse = client
                .getPermissionsStub()
                .checkPermission(checkPermissionRequest);

        return checkPermissionResponse
                .getPermissionship() == CheckPermissionResponse.Permissionship.PERMISSIONSHIP_HAS_PERMISSION;
    }

    public ZedToken writeRelationship(
            ObjectRef resource,
            String relation,
            SubjectRef subject
    ) {
        Relationship relationship = Relationship
                .newBuilder()
                .setResource(
                        ObjectReference
                                .newBuilder()
                                .setObjectType(resource.type())
                                .setObjectId(resource.id())
                )
                .setRelation(relation)
                .setSubject(
                        SubjectReference
                                .newBuilder()
                                .setObject(
                                        ObjectReference
                                                .newBuilder()
                                                .setObjectType(subject.type())
                                                .setObjectId(subject.id())
                                )
                )
                .build();

        WriteRelationshipsRequest writeRelationshipsRequest = WriteRelationshipsRequest
                .newBuilder()
                .addUpdates(
                        RelationshipUpdate
                                .newBuilder()
                                .setOperation(
                                        RelationshipUpdate.Operation.OPERATION_CREATE
                                )
                                .setRelationship(relationship)
                )
                .build();

        return client
                .getPermissionsStub()
                .writeRelationships(writeRelationshipsRequest)
                .getWrittenAt();
    }

    public ZedToken deleteRelationship(
            ObjectRef resource,
            String relation,
            SubjectRef subject
    ) {
        RelationshipFilter relationshipFilter = RelationshipFilter
                .newBuilder()
                .setResourceType(resource.type())
                .setOptionalResourceId(resource.id())
                .setOptionalRelation(relation)
                .setOptionalSubjectFilter(
                        SubjectFilter
                                .newBuilder()
                                .setSubjectType(subject.type())
                                .setOptionalSubjectId(subject.id())
                )
                .build();

        DeleteRelationshipsRequest deleteRelationshipsRequest = DeleteRelationshipsRequest
                .newBuilder()
                .setRelationshipFilter(relationshipFilter)
                .build();

        return client
                .getPermissionsStub()
                .deleteRelationships(deleteRelationshipsRequest)
                .getDeletedAt();
    }

    public List<String> lookupResources(
            String resourceType,
            Permission permission,
            SubjectRef subject
    ) {
        LookupResourcesRequest lookupResourcesRequest = LookupResourcesRequest
                .newBuilder()
                .setResourceObjectType(resourceType)
                .setPermission(permission.name())
                .setSubject(
                        SubjectReference
                                .newBuilder()
                                .setObject(
                                        ObjectReference
                                                .newBuilder()
                                                .setObjectType(subject.type())
                                                .setObjectId(subject.id())
                                )
                )
                .build();

        List<String> result = new ArrayList<>();
        client
                .getPermissionsStub()
                .lookupResources(lookupResourcesRequest)
                .forEachRemaining(lookup -> result.add(lookup.getResourceObjectId()));

        return result;
    }
}
