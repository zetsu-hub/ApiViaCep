package com.emanuel.ApiProcurandoCep.Repository;

import com.emanuel.ApiProcurandoCep.Interface.Cep;
import com.emanuel.ApiProcurandoCep.Interface.Enderecos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CepRepository extends JpaRepository<Cep, Long> {

}
