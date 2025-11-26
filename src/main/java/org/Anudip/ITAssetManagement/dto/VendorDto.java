package org.Anudip.ITAssetManagement.dto;

import jakarta.validation.constraints.NotBlank;

public class VendorDto {
	private Long id;

    @NotBlank
    private String name;
    private String contact;
    private String email;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}


