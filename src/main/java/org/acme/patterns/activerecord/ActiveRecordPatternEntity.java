package org.acme.patterns.activerecord;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table( name = "t_active_record_pattern" )
public class ActiveRecordPatternEntity extends PanacheEntity {

    @Column( name = "string_field", nullable = false )
    public String stringField;

    @Column( name = "big_decimal_field", nullable = false )
    public BigDecimal bigDecimalField;

    @Column( name = "timestamp_field", nullable = false )
    public LocalDateTime timestampField;

}
