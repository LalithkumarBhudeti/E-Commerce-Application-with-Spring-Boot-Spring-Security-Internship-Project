package com.lalith.ecom.exceptions;

import jakarta.validation.Valid;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String fieldName;
    String fileId;
    Long fieldId;

    public ResourceNotFoundException(String resourceName, String fieldName, String fileId) {
        super(String.format("%s not found with %s : '%s'", resourceName, fieldName, fileId));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fileId = fileId;
    }
    public ResourceNotFoundException(String fieldName, String resourceName, Long fieldId) {
        super(String.format("%s not found with %s : '%d'", resourceName, fieldName, fieldId));

        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldId = fieldId;
    }

}
