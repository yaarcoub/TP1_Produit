package com.FirstStart.FirstStart.Controller;

import com.FirstStart.FirstStart.Model.Produit;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.FirstStart.FirstStart.service.ProduitService;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProduitController {


    @Autowired
    private ProduitService personService;

    @GetMapping
    public ResponseEntity<List<Produit>> getAppProduit(){

        return new ResponseEntity<>(
                personService.getAllProduit(),
                HttpStatus.OK
        );
    }


    @GetMapping("{id}")
    public  ResponseEntity<Produit> getProduitById(@PathVariable("id") long id){
        return new ResponseEntity<>(
                personService.getProduitParId(id),
                HttpStatus.OK
        );
    }


    @PostMapping()
    public ResponseEntity<Produit> addProduit(@RequestBody Produit produit){
        return  ResponseEntity.status(
                HttpStatus.CREATED
        ).body(personService.addProduit(produit));}


    @PutMapping("{id}")
    public  ResponseEntity<Produit> getProduitById(@PathVariable("id") long id , @RequestBody Produit produit){
        return new ResponseEntity<>(
                personService.updateProduit(id , produit),
                HttpStatus.OK
        );
    }

}
