package com.example.contabilidadbackend.repo;




import com.example.contabilidadbackend.domain.PcgeAccount;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface PcgeAccountRepo extends JpaRepository<PcgeAccount, Long> {

    Optional<PcgeAccount> findByCode(String code);

    @Query("SELECT p FROM PcgeAccount p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%',:q,'%')) OR p.code LIKE CONCAT(:q,'%')")
    List<PcgeAccount> search(@Param("q") String q);

    List<PcgeAccount> findByParentCodeOrderByCode(String parentCode);
}


