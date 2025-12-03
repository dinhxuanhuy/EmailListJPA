package com.murach.survey.model;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
public class User implements Serializable {

    private Long userId;
    private String email;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String hearAboutUs;
    private boolean receiveAnnouncements;
    private String communicationMethod;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    @Transient
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    @Transient
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    @Transient
    public String getHearAboutUs() {
        return hearAboutUs;
    }
    @Transient
    public void setHearAboutUs(String hearAboutUs) {
        this.hearAboutUs = hearAboutUs;
    }
    @Transient
    public boolean isReceiveAnnouncements() {
        return receiveAnnouncements;
    }
    @Transient
    public void setReceiveAnnouncements(boolean receiveAnnouncements) {
        this.receiveAnnouncements = receiveAnnouncements;
    }
    @Transient
    public String getCommunicationMethod() {
        return communicationMethod;
    }

    public void setCommunicationMethod(String communicationMethod) {
        this.communicationMethod = communicationMethod;
    }
}