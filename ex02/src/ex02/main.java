package ex02;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/teste";
        String user = "ti2cc";
        String password = "ti2@cc";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            PessoaDAO dao = new PessoaDAO(conn);

            dao.inserir(new Pessoa(0, "João", 25));
            dao.inserir(new Pessoa(0, "Maria", 30));

            System.out.println("Lista inicial:");
            dao.listar().forEach(System.out::println);

            Pessoa p = new Pessoa(1, "João Silva", 26);
            dao.atualizar(p);

            dao.excluir(2);

            System.out.println("\nLista final:");
            dao.listar().forEach(System.out::println);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
