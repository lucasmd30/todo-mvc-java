package br.ufscar.dc.dsw1.dao;

import br.ufscar.dc.dsw1.model.Tarefa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO extends GenericDAO {

    public void insert(Tarefa tarefa) {

        String sql = "INSERT INTO Tarefa (descricao, usuario_id) VALUES (?, ?)";

        try {
            Connection conn = this.getConnection(); //objeto conn da classe Connection chama o método
            //getConnection da classe GenericDAO e liga com o banco


            PreparedStatement statement = conn.prepareStatement(sql); //Cria comando SQL pronto para execução


            statement.setString(1, tarefa.getDescricao()); // substitui os valores ? pelos valores
            statement.setLong(2, tarefa.getUsuarioId());   // desejados

            statement.executeUpdate();

            statement.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(Long id) {
        String sql = "DELETE FROM Tarefa WHERE id = ?";


        try {
            Connection conn = this.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setLong(1, id);
            statement.executeUpdate();
            statement.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Tarefa> listarTarefas(Long usuarioId) {

        String sql = "SELECT * FROM Tarefa WHERE usuario_id = ?";
        List<Tarefa> lista = new ArrayList<>();

        try {
            Connection conn = this.getConnection();

            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setLong(1, usuarioId);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Long id = rs.getLong("id");
                String descricao = rs.getString("descricao");
                Long userId = rs.getLong("usuario_id");

                Tarefa tarefa = new Tarefa(id, descricao, userId);

                lista.add(tarefa);
            }

            rs.close();
            statement.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}