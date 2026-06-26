package desafio.itau.springboot.controller;

import desafio.itau.springboot.dto.Statistics;
import desafio.itau.springboot.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/statistica")
public class StatisticsController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping
    public ResponseEntity<Statistics> getStatistics(){
        DoubleSummaryStatistics stats = transactionService.getStatistics();
        return ResponseEntity.ok(new Statistics(stats));
    }
}
