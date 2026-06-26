package desafio.itau.springboot.controller;

import desafio.itau.springboot.dto.Transaction;
import desafio.itau.springboot.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/transacao")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Void> createTransaction(@Valid @RequestBody Transaction transaction) {
        if(transaction.dataHora().isAfter(OffsetDateTime.now()) || transaction.valor() <= 0){
            return ResponseEntity.unprocessableContent().build();
        }

        transactionService.addTransaction(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteTransactions() {
        transactionService.clearTransactions();
        return ResponseEntity.ok().build();
    }
}
