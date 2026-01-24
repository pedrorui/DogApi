package com.polaris.data.infrastructure;

import jakarta.inject.Named;
import jakarta.inject.Singleton;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;

@Singleton
public class JdbiProvider {
    private final Jdbi jdbi;

    public JdbiProvider(@Named("default") final Jdbi jdbi) {
        this.jdbi = jdbi;
        this.jdbi.installPlugin(new SqlObjectPlugin());
    }

    public Jdbi getJdbi() {
        return this.jdbi;
    }
}
