package br.capsula.capsuladotempoemail.service;

import br.capsula.capsuladotempoemail.model.CapsulaMensagem;
import br.capsula.capsuladotempoemail.repository.CapsulaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CapsulaService {

    @Autowired
    private CapsulaRepository capsulaRepository;

    @Autowired
    private JavaMailSender mailSender;


    public CapsulaMensagem criarCapsula(CapsulaMensagem capsula){

        capsula.setEnviado(false);
        return  capsulaRepository.save(capsula);

    }

    @Scheduled(fixedRate = 60000) // Irá verificar os envios a cada 1 minuto
    private void verificarEnvios(){

        List<CapsulaMensagem> mensagensEmailNaoEnviados = capsulaRepository.findByEnviadoFalseAndDataEnvioBefore(LocalDateTime.now());

        for (CapsulaMensagem capsula : mensagensEmailNaoEnviados){
            enviarEmail(capsula);
            capsula.setEnviado(true);
            capsulaRepository.save(capsula);
        }


    }

    public void enviarEmail(CapsulaMensagem capsula){

        SimpleMailMessage emailComCapsula = new SimpleMailMessage();

        emailComCapsula.setTo(capsula.getEmailDestinatario());
        emailComCapsula.setSubject("Capsula do tempo de: " + capsula.getNomeRemetente());
        emailComCapsula.setText(capsula.getMensagem());
        mailSender.send(emailComCapsula);

    }

}
