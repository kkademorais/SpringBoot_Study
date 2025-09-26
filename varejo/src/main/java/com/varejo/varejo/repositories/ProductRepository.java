package com.varejo.varejo.repositories;

import com.varejo.varejo.domain.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// <T1,T2>
        //T1 = Classe do objeto a ser mapeado
        //T2 = Classe do ID

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
