package com.sudip.devora.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class Project {

    Long id;

    String name;

    User user;
    Boolean isPublic = false;

    Instant createdAt;
    Instant updatedAt;

    Instant deletedAt;

}
