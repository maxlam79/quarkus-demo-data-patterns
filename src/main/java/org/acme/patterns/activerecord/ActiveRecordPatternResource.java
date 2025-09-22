package org.acme.patterns.activerecord;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Path( "/active-record-pattern" )
public class ActiveRecordPatternResource {

    @POST
    @Consumes( MediaType.APPLICATION_JSON )
    public Uni< Void > createRecord( ActiveRecordPatternPayload payload ) {
        return Panache.withTransaction( ( ) -> {
            ActiveRecordPatternEntity entity = new ActiveRecordPatternEntity( );
            entity.stringField = payload.stringField;
            entity.timestampField = LocalDateTime.parse( payload.timestampField, DateTimeFormatter.ISO_DATE_TIME );
            entity.bigDecimalField = BigDecimal.valueOf( payload.bigDecimalField );

            return entity.persistAndFlush( )
                    .replaceWithVoid( );
        } );
    }

    @PUT
    @Path( "/{id}" )
    @Consumes( MediaType.APPLICATION_JSON )
    public Uni< Void > updateRecord( long id,
                                     ActiveRecordPatternPayload payload ) {
        return Panache.withTransaction( ( ) -> ActiveRecordPatternEntity.< ActiveRecordPatternEntity >findById( id )
                .flatMap( entity -> {
                    entity.stringField = payload.stringField;
                    entity.timestampField = LocalDateTime.parse( payload.timestampField, DateTimeFormatter.ISO_DATE_TIME );
                    entity.bigDecimalField = BigDecimal.valueOf( payload.bigDecimalField );

                    return Uni.createFrom( ).voidItem( );
                } ) );
    }

    @DELETE
    @Path( "/{id}" )
    public Uni< Void > deleteRecord( long id ) {
        return Panache.withTransaction( ( ) -> ActiveRecordPatternEntity.deleteById( id )
                .replaceWithVoid( ) );
    }

    @GET
    @Produces( MediaType.APPLICATION_JSON )
    public Uni< List< ActiveRecordPatternEntity > > listAll( ) {
        return ActiveRecordPatternEntity.listAll( Sort.by( "id", Sort.Direction.Ascending ) );
    }
}
