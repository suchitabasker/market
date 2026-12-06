package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.util.StringJoiner;

@Entity
@Table(name = "market_index")
public class MarketIndexEntity {
    @Id
    @SequenceGenerator(name = "webuser_idwebuser_seq", sequenceName = "expiry_dates_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "webuser_idwebuser_seq")
    @Column(name = "sid")
    private Long sId;

    @Column(name = "name")
    private String name;
    @Column(name = "short_name")
    private String shortName;
    @Column(name = "description")
    private String description;
    @Column(name = "long_name")
    private String longName;
    @Column(name = "sector")
    private String sector;

    public Long getsId() {
        return sId;
    }

    public void setsId(Long sId) {
        this.sId = sId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLongName() {
        return longName;
    }

    public void setLongName(String longName) {
        this.longName = longName;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", MarketIndexEntity.class.getSimpleName() + "[", "]")
                .add("id=" + sId)
                .add("name='" + name + "'")
                .add("shortName='" + shortName + "'")
                .add("description='" + description + "'")
                .add("longName='" + longName + "'")
                .add("sector='" + sector + "'")
                .toString();
    }
}
