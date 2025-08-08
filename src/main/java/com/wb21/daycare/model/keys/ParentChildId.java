package com.wb21.daycare.model.keys;

import java.io.Serializable;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParentChildId implements Serializable {
    private Long parent;
    private Long child;
}
