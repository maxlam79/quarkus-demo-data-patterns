package org.acme.patterns.repository;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table( name = "t_repo_pattern" )
public class RepoPatternEntity {

    @Id
    @Column( name = "id" )
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    @Column( name = "string_field", nullable = false )
    private String stringField;

    @Column( name = "big_decimal_field", nullable = false )
    private BigDecimal bigDecimalField;

    @Column( name = "timestamp_field", nullable = false )
    private LocalDateTime timestampField;

    public Long getId( ) {
        return id;
    }

    public void setId( Long id ) {
        this.id = id;
    }

    public String getStringField( ) {
        return stringField;
    }

    public void setStringField( String stringField ) {
        this.stringField = stringField;
    }

    public BigDecimal getBigDecimalField( ) {
        return bigDecimalField;
    }

    public void setBigDecimalField( BigDecimal bigDecimalField ) {
        this.bigDecimalField = bigDecimalField;
    }

    public LocalDateTime getTimestampField( ) {
        return timestampField;
    }

    public void setTimestampField( LocalDateTime timestampField ) {
        this.timestampField = timestampField;
    }

    @Override
    public boolean equals( Object o ) {
        if ( o == null || getClass( ) != o.getClass( ) ) return false;
        RepoPatternEntity entity = ( RepoPatternEntity ) o;
        return Objects.equals( getId( ), entity.getId( ) );
    }

    @Override
    public int hashCode( ) {
        return Objects.hashCode( getId( ) );
    }
}
