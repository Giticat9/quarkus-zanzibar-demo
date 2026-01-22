package demo;

import demo.authz.AuthzManager;
import demo.authz.models.ObjectRef;
import demo.authz.models.Permission;
import demo.authz.models.SubjectRef;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/demo")
public class DemoController {
    @Inject
    AuthzManager authzManager;

    @POST
    @Path("/set-permission")
    public Object setPermission() {
        return authzManager.checkPermission(
                ObjectRef.of("post", "roadmap"),
                Permission.of("editor"),
                SubjectRef.of("user", "ben")
        );
    }
}
