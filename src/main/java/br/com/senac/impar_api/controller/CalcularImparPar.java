package br.com.senac.impar_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prova")
@CrossOrigin
public class CalcularImparPar {

    @GetMapping("/validarNumero")
    public ResponseEntity<ResultadoNumero> parImpar(
            @RequestParam double numero){

        double resto = (numero % 2);
        String resultado;

        if (resto == 0) {
            resultado = "Par";
        } else {
            resultado = "Impar";
        }

        ResultadoNumero resposta = new ResultadoNumero();
        resposta.setRestoDivisao(resto);
        resposta.setImparPar(resultado);

        return ResponseEntity.ok(resposta);
    }
}
