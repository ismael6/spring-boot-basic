package edu.school.test.restapijpa.mapper;

public interface Mapper<D, M> {

    public M domainToModel(D d);

    public D modelToDomain(M m);
}
