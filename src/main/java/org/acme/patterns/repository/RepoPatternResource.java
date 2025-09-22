package org.acme.patterns.repository;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Path( "/repo-pattern" )
public class RepoPatternResource {

    @Inject
    RepoPatternRepository repoPatternRepository;

    @POST
    @Consumes( MediaType.APPLICATION_JSON )
    public Uni< Void > createRecord( RepoPatternPayload payload ) {
        return Panache.withTransaction( ( ) -> {
            RepoPatternEntity entity = new RepoPatternEntity( );
            entity.setStringField( payload.stringField );
            entity.setTimestampField( LocalDateTime.parse( payload.timestampField, DateTimeFormatter.ISO_DATE_TIME ) );
            entity.setBigDecimalField( BigDecimal.valueOf( payload.bigDecimalField ) );

            return repoPatternRepository.persistAndFlush( entity )
                    .replaceWithVoid( );
        } );
    }

    @PUT
    @Path( "/{id}" )
    @Consumes( MediaType.APPLICATION_JSON )
    public Uni< Void > updateRecord( long id,
                                     RepoPatternPayload payload ) {
        return Panache.withTransaction( ( ) -> repoPatternRepository.findById( id )
                .flatMap( entity -> {
                    entity.setStringField( payload.stringField );
                    entity.setTimestampField( LocalDateTime.parse( payload.timestampField, DateTimeFormatter.ISO_DATE_TIME ) );
                    entity.setBigDecimalField( BigDecimal.valueOf( payload.bigDecimalField ) );

                    return Uni.createFrom( ).voidItem( );
                } ) );
    }

    @DELETE
    @Path( "/{id}" )
    public Uni< Void > deleteRecord( long id ) {
        return Panache.withTransaction( ( ) -> repoPatternRepository.deleteById( id )
                .replaceWithVoid( ) );
    }

    @GET
    @Produces( MediaType.APPLICATION_JSON )
    public Uni< List< RepoPatternEntity > > listAll( ) {
        return repoPatternRepository.listAll( Sort.by( "id", Sort.Direction.Ascending ) );
    }

}
