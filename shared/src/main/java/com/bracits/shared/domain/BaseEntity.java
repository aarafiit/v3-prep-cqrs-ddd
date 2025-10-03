package com.bracits.shared.domain;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.util.Date;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity<K> {

    @Column(columnDefinition = "timestamp")
    @CreationTimestamp
    private Date createdAt;

    @Column(columnDefinition = "timestamp")
    @UpdateTimestamp
    private Date updatedAt;

    @Column(columnDefinition = "timestamp")
    private Date deletedAt;

    @ColumnDefault("false")
    private Boolean deleted = Boolean.FALSE;

    @ColumnDefault("0")
    @Version
    private Long version;

    public Boolean getDeleted() {
        return deleted != null && deleted;
    }

    @PrePersist
    public void onCreate() {
        this.setDeleted(Boolean.FALSE);
        this.setVersion(0L);
    }


}
