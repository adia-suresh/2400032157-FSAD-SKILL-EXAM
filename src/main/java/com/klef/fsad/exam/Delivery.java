package com.klef.fsad.exam;

import jakarta.persistence.*;

@Entity
@Table(name="delivery_table")
public class Delivery 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="delivery_id")
    private int id;

    @Column(name="delivery_name")
    private String name;

    @Column(name="delivery_date")
    private String date;

    @Column(name="delivery_status")
    private String status;

    public Delivery() 
    {
        
    }

    public Delivery(String name, String date, String status) 
    {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public int getId() 
    {
        return id;
    }

    public void setId(int id) 
    {
        this.id = id;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getDate() 
    {
        return date;
    }

    public void setDate(String date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }
}