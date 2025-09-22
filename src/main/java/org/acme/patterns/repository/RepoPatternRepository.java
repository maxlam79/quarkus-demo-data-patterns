package org.acme.patterns.repository;

import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RepoPatternRepository implements PanacheRepository< RepoPatternEntity > {
}
