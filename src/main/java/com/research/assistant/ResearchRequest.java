package com.research.assistant;

import lombok.Data;

@Data // add the relevant getter and setter
public class ResearchRequest {
    private String content;
    private String operation;

}
