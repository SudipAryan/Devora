package com.sudip.devora.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class Plan {

    Long id;

    String name;

    String stripPriceId;
    Integer maxProjects;
    Integer maxTokensParDay;
    Integer maxPreviews;  // max number of previews allowed per plan
    Boolean unlimitedAi; // Unlimited Access to LLM, Ignore the maxTokensParDay limit

    Boolean active;
}
