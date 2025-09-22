package org.acme.activerecord;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.ws.rs.core.Response;
import org.acme.patterns.activerecord.ActiveRecordPatternEntity;
import org.acme.patterns.activerecord.ActiveRecordPatternPayload;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class ActiveRecordPatternTest {

    @Test
    void testCreateRecord( ) {
        ActiveRecordPatternPayload payload = new ActiveRecordPatternPayload( );
        payload.stringField = "Test String";
        payload.bigDecimalField = 123.45;
        payload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        given( )
                .contentType( ContentType.JSON )
                .body( payload )
                .when( )
                .post( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );
    }

    @Test
    void testListAllRecords( ) {
        // Create multiple records
        ActiveRecordPatternPayload payload1 = new ActiveRecordPatternPayload( );
        payload1.stringField = "Test List 1";
        payload1.bigDecimalField = 678.90;
        payload1.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        ActiveRecordPatternPayload payload2 = new ActiveRecordPatternPayload( );
        payload2.stringField = "Test List 2";
        payload2.bigDecimalField = 456.78;
        payload2.timestampField = LocalDateTime.now( ).minusHours( 1 ).format( DateTimeFormatter.ISO_DATE_TIME );

        ActiveRecordPatternPayload payload3 = new ActiveRecordPatternPayload( );
        payload3.stringField = "Test List 3";
        payload3.bigDecimalField = 234.56;
        payload3.timestampField = LocalDateTime.now( ).minusHours( 2 ).format( DateTimeFormatter.ISO_DATE_TIME );

        // Post all records
        given( )
                .contentType( ContentType.JSON )
                .body( payload1 )
                .when( )
                .post( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        given( )
                .contentType( ContentType.JSON )
                .body( payload2 )
                .when( )
                .post( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        given( )
                .contentType( ContentType.JSON )
                .body( payload3 )
                .when( )
                .post( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        // Verify list
        given( )
                .when( )
                .get( "/active-record-pattern" )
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
        ActiveRecordPatternPayload createPayload = new ActiveRecordPatternPayload( );
        createPayload.stringField = "Initial String";
        createPayload.bigDecimalField = 100.00;
        createPayload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        String location = given( )
                .contentType( ContentType.JSON )
                .body( createPayload )
                .when( )
                .post( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) )
                .extract( ).header( "Location" );

        // Extract ID from location if needed or query list to get ID
        ActiveRecordPatternEntity[] entities = given( )
                .when( )
                .get( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.OK.getStatusCode( ) )
                .extract( ).as( ActiveRecordPatternEntity[].class );

        Long id = entities[ 0 ].id;

        // Update the record
        ActiveRecordPatternPayload updatePayload = new ActiveRecordPatternPayload( );
        updatePayload.stringField = "Updated String";
        updatePayload.bigDecimalField = 200.00;
        updatePayload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        given( )
                .contentType( ContentType.JSON )
                .body( updatePayload )
                .when( )
                .put( "/active-record-pattern/" + id )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );
    }

    @Test
    void testDeleteRecord( ) {
        // First create a record
        ActiveRecordPatternPayload payload = new ActiveRecordPatternPayload( );
        payload.stringField = "To Delete";
        payload.bigDecimalField = 50.00;
        payload.timestampField = LocalDateTime.now( ).format( DateTimeFormatter.ISO_DATE_TIME );

        given( )
                .contentType( ContentType.JSON )
                .body( payload )
                .when( )
                .post( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );

        // Get ID of created record
        ActiveRecordPatternEntity[] entities = given( )
                .when( )
                .get( "/active-record-pattern" )
                .then( )
                .statusCode( Response.Status.OK.getStatusCode( ) )
                .extract( ).as( ActiveRecordPatternEntity[].class );

        Long id = entities[ 0 ].id;

        // Delete the record
        given( )
                .when( )
                .delete( "/active-record-pattern/" + id )
                .then( )
                .statusCode( Response.Status.NO_CONTENT.getStatusCode( ) );
    }
}