package com.gerenciador.repository;

import com.gerenciador.model.Livro;
import com.gerenciador.repository.connection.DataBaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static com.gerenciador.repository.connection.DataBaseConnection.getConnection;

public class LivroRepository {



    public static void inserirLivro(Livro livro)  throws SQLException  {
        
        String sql = "INSERT INTO projeto.livro(titulo, status) VALUES (?, ?);";

        try(Connection conexao = DataBaseConnection.getConnection()) {
            PreparedStatement smtm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            smtm.setString(1, livro.getTitulo());
            smtm.setBoolean(2, livro.getStatus());
            int qntd =  smtm.executeUpdate();
            System.out.println( qntd + " livros inserido com sucesso");
            if(qntd> 0) {
                try(ResultSet rs = smtm.getGeneratedKeys();){
                    if(rs.next()) {
                        livro.setId(rs.getInt(1));
                    }
                }
            }
        }

    }

    public static void updateLivro(Livro livro, int id) throws SQLException {

        String sql = "UPDATE projeto.livro SET titulo=?, status=? WHERE id = ?;";

        try(Connection conexao = DataBaseConnection.getConnection()) {
            PreparedStatement smtm = conexao.prepareStatement(sql);

            smtm.setString(1, livro.getTitulo());
            smtm.setBoolean(2, livro.getStatus());
            smtm.setInt(3, id);

            System.out.println(smtm.executeUpdate());
        }
    }

    public static void deleteLivro(int id)  throws SQLException  {

        String sql = "DELETE FROM projeto.livro WHERE id = ?;";

        try(Connection conexao = DataBaseConnection.getConnection()) {
            PreparedStatement smtm = conexao.prepareStatement(sql);

            smtm.setInt(1, id);

            System.out.println(smtm.executeUpdate());
        }
    }

    public static List<Livro> reloadLivros() throws SQLException  {
        List<Livro> livros = new ArrayList<>();

        String sql = "SELECT * FROM projeto.livro;";

        try(Connection conexap = DataBaseConnection.getConnection()){
            PreparedStatement smtm = conexap.prepareStatement(sql);

            ResultSet rs = smtm.executeQuery();

            while(rs.next()) {
                Livro l = new Livro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setStatus(rs.getBoolean("status"));
                livros.add(l);
            }
            return livros;


        }
    }

    public static Livro getLivro(int id) throws SQLException {
        String sql = "SELECT * FROM projeto.livro WHERE id = ?;";
        try (Connection conexao = DataBaseConnection.getConnection()) {
            PreparedStatement smtm = conexao.prepareStatement(sql);
            smtm.setInt(1, id);
            ResultSet rs = smtm.executeQuery();
            if (rs.next()) {
                Livro l = new Livro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setStatus(rs.getBoolean("status"));

                return l;
            }

        }
        return null;
    }
}