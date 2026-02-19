package com.FirstStart.FirstStart.reposetory;

import com.FirstStart.FirstStart.Model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepo extends JpaRepository<Produit,Long> {


}
