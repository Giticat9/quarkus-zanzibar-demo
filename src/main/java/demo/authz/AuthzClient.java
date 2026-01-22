package demo.authz;

import com.authzed.api.v1.PermissionsServiceGrpc;
import com.authzed.api.v1.SchemaServiceGrpc;
import com.authzed.grpcutil.BearerToken;
import io.grpc.CallCredentials;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuthzClient {
    private final PermissionsServiceGrpc.PermissionsServiceBlockingStub permissionsStub;
    private final SchemaServiceGrpc.SchemaServiceBlockingStub schemaStub;

    public AuthzClient(AuthzConfig config) {
        ManagedChannelBuilder<?> builder = ManagedChannelBuilder.forTarget(config.url());
        if (config.insecure()) {
            builder.usePlaintext();
        }

        ManagedChannel channel = builder.build();
        CallCredentials credentials = new BearerToken(config.token());

        permissionsStub = PermissionsServiceGrpc
                .newBlockingStub(channel)
                .withCallCredentials(credentials);

        schemaStub = SchemaServiceGrpc
                .newBlockingStub(channel)
                .withCallCredentials(credentials);
    }

    public PermissionsServiceGrpc.PermissionsServiceBlockingStub getPermissionsStub() {
        return this.permissionsStub;
    }

    public SchemaServiceGrpc.SchemaServiceBlockingStub getSchemaStub() {
        return this.schemaStub;
    }
}
