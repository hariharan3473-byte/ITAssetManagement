package org.Anudip.ITAssetManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendors")

public class Vendor {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private String contact;
	    private String email;

	    public Vendor() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }
	    public String getContact() { return contact; }
	    public void setContact(String contact) { this.contact = contact; }
	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
	}

	


