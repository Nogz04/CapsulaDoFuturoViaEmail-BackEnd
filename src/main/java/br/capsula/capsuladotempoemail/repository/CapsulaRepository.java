package br.capsula.capsuladotempoemail.repository;

import br.capsula.capsuladotempoemail.model.CapsulaMensagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface CapsulaRepository extends JpaRepository<CapsulaMensagem, Long> {

    // Busca todas as capsulas que ainda não foram enviadas (enviado = false) e cuja dataEnvio é
    // anterior ao parâmetro 'dataAtual', ou seja, que a data já passou e deve ser enviado imediatamente.

    List<CapsulaMensagem> findByEnviadoFalseAndDataEnvioBefore(LocalDateTime dataAtual);

    // Esse metodo é derivado do JPA, ele é do tipo CapsulaMensagem, logo, retorna dados da classe CapsulaMensagem.
    // Sendo assim, utiliza-se findByEnviadoFalseAndDataEnvioBefore que é um metodo com uma lógica pronta para banco de dados MySQL, ele está fazendo o seguinte:

    //findByEnviadoFalseAndDataEnvioBefore =   //  SELECT * FROM capsulas
                                               //  WHERE enviado = false
                                               //  AND data_envio < :dataAtual


}
