package cotiinformatica.repositories;

import cotiinformatica.entities.Atendimento;
import cotiinformatica.factories.ConnectionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class AtendimentoRepository {

    public void salvar(Atendimento atendimento) {
        var connectionFactory = new ConnectionFactory();

        try (var connection = connectionFactory.openConnection()) {

            var statement = connection.prepareStatement("""
                INSERT INTO atendimentos
                (id, data_hora, pergunta, resposta)
                VALUES (?, ?, ?, ?)
            """);

            statement.setObject(1, atendimento.getId());
            statement.setObject(2, atendimento.getDataHora());
            statement.setObject(2, atendimento.getPergunta());
            statement.setObject(3, atendimento.getResposta());

            statement.executeUpdate();

        } catch (Exception e) {
            System.out.println(
                    "Falha ao salvar no banco de dados: " + e.getMessage()
            );
        }
    }
}