package com.brmtech.diodare.lab_dio_dareyou.model;

import com.brmtech.diodare.lab_dio_dareyou.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends CrudRepository<Cliente,Long> {

}