package org.acme.repository;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.ws.rs.core.Response;
import org.acme.patterns.repository.RepoPatternEntity;
import org.acme.patterns.repository.RepoPatternPayload;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class RepoPatternTest {

    @Test
    void testCreateRecord( ) {
        RepoPatternPayload payload = new RepoPatternPayload( );
        payload.stringField = "Test String";
        payload.bigDecimalField = 123.45;
        payload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        given( )
                .contentType( ContentType.JSON )
                .body( payload )
                .when( )
                .post( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );
    }

    @Test
    void testListAllRecords( ) {
        // Create multiple records
        RepoPatternPayload payload1 = new RepoPatternPayload( );
        payload1.stringField = "Test List 1";
        payload1.bigDecimalField = 678.90;
        payload1.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        RepoPatternPayload payload2 = new RepoPatternPayload( );
        payload2.stringField = "Test List 2";
        payload2.bigDecimalField = 456.78;
        payload2.timestampField = LocalDateTime.now( ).minusHours( 1 ).format( DateTimeFormatter.ISO_DATE_TIME );

        RepoPatternPayload payload3 = new RepoPatternPayload( );
        payload3.stringField = "Test List 3";
        payload3.bigDecimalField = 234.56;
        payload3.timestampField = LocalDateTime.now( ).minusHours( 2 ).format( DateTimeFormatter.ISO_DATE_TIME );

        // Post all records
        given( )
                .contentType( ContentType.JSON )
                .body( payload1 )
                .when( )
                .post( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        given( )
                .contentType( ContentType.JSON )
                .body( payload2 )
                .when( )
                .post( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        given( )
                .contentType( ContentType.JSON )
                .body( payload3 )
                .when( )
                .post( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        // Verify list
        given( )
                .when( )
                .get( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.OK.getStatusCode( ) )
                .body( "size()", greaterThanOrEqualTo( 3 ) )
                .body( "stringField", hasItems( "Test List 1", "Test List 2", "Test List 3" ) )
                .body( "[0].stringField", notNullValue( ) )
                .body( "[0].bigDecimalField", notNullValue( ) )
                .body( "[0].timestampField", notNullValue( ) );
    }

    @Test
    void testUpdateRecord( ) {
        // First create a record
        RepoPatternPayload createPayload = new RepoPatternPayload( );
        createPayload.stringField = "Initial String";
        createPayload.bigDecimalField = 100.00;
        createPayload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        String location = given( )
                .contentType( ContentType.JSON )
                .body( createPayload )
                .when( )
                .post( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) )
                .extract( ).header( "Location" );

        // Extract ID from location if needed or query list to get ID
        RepoPatternEntity[] entities = given( )
                .when( )
                .get( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.OK.getStatusCode( ) )
                .extract( ).as( RepoPatternEntity[].class );

        Long id = entities[ 0 ].getId( );

        // Update the record
        RepoPatternPayload updatePayload = new RepoPatternPayload( );
        updatePayload.stringField = "Updated String";
        updatePayload.bigDecimalField = 200.00;
        updatePayload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        given( )
                .contentType( ContentType.JSON )
                .body( updatePayload )
                .when( )
                .put( "/repo-pattern/" + id )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );
    }

    @Test
    void testDeleteRecord( ) {
        // First create a record
        RepoPatternPayload payload = new RepoPatternPayload( );
        payload.stringField = "To Delete";
        payload.bigDecimalField = 50.00;
        payload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        given( )
                .contentType( ContentType.JSON )
                .body( payload )
                .when( )
                .post( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        // Get ID of created record
        RepoPatternEntity[] entities = given( )
                .when( )
                .get( "/repo-pattern" )
                .then( )
                .statusCode( Response.Status.OK.getStatusCode( ) )
                .extract( ).as( RepoPatternEntity[].class );

        Long id = entities[ 0 ].getId( );

        // Delete the record
        given( )
                .when( )
                .delete( "/repo-pattern/" + id )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );
    }
}
