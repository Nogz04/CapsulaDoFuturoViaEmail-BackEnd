package br.capsula.capsuladotempoemail.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * @author matheus
 * @since 08/08/2025
 * @version 1.0
 */

@Entity
@Table(name = "capsulas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CapsulaMensagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Irá ser o nome de quem está enviando o email, o autor.
    private String nomeRemetente;

    @Column(length = 2000)
    private String mensagem; // Conteúdo da cápsula (mensagem para o futuro)

    // Será o email de quem receberá a mensagem no futuro
    private String emailDestinatario;

    // Data e hora programada para o email ser enviado com a mensagem
    private LocalDateTime dataEnvio;

    // Flag que irá indicar se o email já foi enviado ou não
    private boolean enviado;

}
