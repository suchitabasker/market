package com.market.datacollector.util.mapper;

public interface DataMapper<M, E> {
    E toEntity(M model);

    M toModel(E entity);
}
