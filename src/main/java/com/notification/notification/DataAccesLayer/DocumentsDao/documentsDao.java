package com.notification.notification.DataAccesLayer.DocumentsDao;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class documentsDao {
    int documentid;
    @NotBlank(message = "El nombre del documento es obligatorio")
    String documentname;
    @NotBlank(message = "La descripción es obligatoria")
    String description;
    boolean ismandatory = true;
    String faculty;

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public int getDocumentid() {
        return documentid;
    }

    public void setDocumentid(int documentid) {
        this.documentid = documentid;
    }

    public String getDocumentname() {
        return documentname;
    }

    public void setDocumentname(String documentname) {
        this.documentname = documentname;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isIsmandatory() {
        return ismandatory;
    }

    public void setIsmandatory(boolean ismandatory) {
        this.ismandatory = ismandatory;
    }
}
