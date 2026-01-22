package demo.authz;

import io.smallrye.config.ConfigMapping;

@ConfigMapping(prefix = "authzed")
public interface AuthzConfig {
    String url();

    String token();

    boolean insecure();
}
