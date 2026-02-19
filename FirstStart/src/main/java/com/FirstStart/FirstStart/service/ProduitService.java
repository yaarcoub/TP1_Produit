package com.FirstStart.FirstStart.service;


import com.FirstStart.FirstStart.Model.Produit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.FirstStart.FirstStart.reposetory.ProduitRepo;

import java.util.List;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepo produitRepo;


    public List<Produit> getAllProduit(){

        return  produitRepo.findAll() ;
    }

    public Produit getProduitParId(long id){
        return produitRepo.findById(id).orElseThrow(()->{throw  new RuntimeException("Produit Not Exist");});
    }


    public Produit addProduit(Produit personne){
        if(personne.getName() == null)throw new RuntimeException("Input Not Valid ( Produit Name is Important  ");
        return  produitRepo.save(personne);
    }



    public Produit updateProduit(long id , Produit produit){
         Produit produit1 = getProduitParId(id);

        if (produit.getName() !=null){
            produit1.setName(produit.getName());
        }

       if (produit.getPrice() > 0){
            produit1.setPrice(produit.getPrice());
       }

        return  produitRepo.save(produit1) ;
    }


    public  void deleteProduit(Produit produit){
        produitRepo.delete(produit);
    }

}
