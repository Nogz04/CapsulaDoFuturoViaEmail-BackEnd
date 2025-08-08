package br.capsula.capsuladotempoemail.controller;


import br.capsula.capsuladotempoemail.model.CapsulaMensagem;
import br.capsula.capsuladotempoemail.service.CapsulaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/capsulas")
@RequiredArgsConstructor
public class CapsulaController {

    @Autowired
    private CapsulaService capsulaService;

    @PostMapping
    public CapsulaMensagem criarCapsula(@RequestBody CapsulaMensagem capsula) {
        return capsulaService.criarCapsula(capsula);
    }

}
