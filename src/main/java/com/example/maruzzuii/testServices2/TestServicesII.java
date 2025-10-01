package com.example.maruzzuii.testServices2;

import com.example.maruzzuii.Repository.TestRepository;
import com.example.maruzzuii.dto2.Creazione;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class TestServicesII {
    public TestRepository repo = new TestRepository() {
        @Override
        public void flush() {

        }

        @Override
        public <S extends Creazione> S saveAndFlush(S entity) {
            return null;
        }

        @Override
        public <S extends Creazione> List<S> saveAllAndFlush(Iterable<S> entities) {
            return null;
        }

        @Override
        public void deleteAllInBatch(Iterable<Creazione> entities) {

        }

        @Override
        public void deleteAllByIdInBatch(Iterable<Long> longs) {

        }

        @Override
        public void deleteAllInBatch() {

        }

        @Override
        public Creazione getOne(Long aLong) {
            return null;
        }

        @Override
        public Creazione getById(Long aLong) {
            return null;
        }

        @Override
        public Creazione getReferenceById(Long aLong) {
            return null;
        }

        @Override
        public <S extends Creazione> List<S> findAll(Example<S> example) {
            return null;
        }

        @Override
        public <S extends Creazione> List<S> findAll(Example<S> example, Sort sort) {
            return null;
        }

        @Override
        public <S extends Creazione> List<S> saveAll(Iterable<S> entities) {
            return null;
        }

        @Override
        public List<Creazione> findAll() {
            return null;
        }

        @Override
        public List<Creazione> findAllById(Iterable<Long> longs) {
            return null;
        }

        @Override
        public <S extends Creazione> S save(S entity) {
            return null;
        }

        @Override
        public Optional<Creazione> findById(Long aLong) {
            return Optional.empty();
        }

        @Override
        public boolean existsById(Long aLong) {
            return false;
        }

        @Override
        public long count() {
            return 0;
        }

        @Override
        public void deleteById(Long aLong) {

        }

        @Override
        public void delete(Creazione entity) {

        }

        @Override
        public void deleteAllById(Iterable<? extends Long> longs) {

        }

        @Override
        public void deleteAll(Iterable<? extends Creazione> entities) {

        }

        @Override
        public void deleteAll() {

        }

        @Override
        public List<Creazione> findAll(Sort sort) {
            return null;
        }

        @Override
        public Page<Creazione> findAll(Pageable pageable) {
            return null;
        }

        @Override
        public <S extends Creazione> Optional<S> findOne(Example<S> example) {
            return Optional.empty();
        }

        @Override
        public <S extends Creazione> Page<S> findAll(Example<S> example, Pageable pageable) {
            return null;
        }

        @Override
        public <S extends Creazione> long count(Example<S> example) {
            return 0;
        }

        @Override
        public <S extends Creazione> boolean exists(Example<S> example) {
            return false;
        }

        @Override
        public <S extends Creazione, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
            return null;
        }
    };

public Creazione rework (Creazione old){

    Creazione nuovo = new Creazione();
    nuovo.setAnnotazione();
    nuovo.setIde(old.getIde());
    nuovo.setValore(old.getValore());
    repo.save(nuovo);

    return nuovo;

}
public  void eliminare (Creazione eli)
{
    eli = null;
    repo.delete(eli);

}


}
