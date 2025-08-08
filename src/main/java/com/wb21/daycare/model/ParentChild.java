package com.wb21.daycare.model;


import com.wb21.daycare.model.keys.ParentChildId;

import jakarta.persistence.*;
import lombok.*;


@IdClass(ParentChildId.class)
@Entity
@Table(name = "parent_child")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParentChild {

    @Id
    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Parent parent;

    @Id
    @ManyToOne
    @JoinColumn(name = "child_id")
    private Child child;

    private String note; // Optional
}
