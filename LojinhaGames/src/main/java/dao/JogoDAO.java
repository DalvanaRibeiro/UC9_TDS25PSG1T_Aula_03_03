/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Jogo;
import util.ConnectionFactory;

// Importações do JDBC (Java Database Connectivity)
import java.sql.*;  // quando queremos importar muitas coisas usamos o *

// Importações para trabalhar com listas
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Professor
 */
public class JogoDAO {
    // ===========================
    // INSERIR (CREATE)
    // ========================
    public void inserir(Jogo j){
        // Comando SQL para inserir dados no banco
        // ? são parâmetros que serão preenchidos depois
        String sql = "INSERT INTO jogo(titulo, plataforma, preco, imagem_path) VALUES (?, ?, ?, ?)";
        // try-with-resources:
        // Abre a coonexão e fecha automaticamente depois
        try (Connection c = ConnectionFactory.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)){
                // Define os valores nos ? da query 
                ps.setString(1,j.getTitulo());
                ps.setString(2,j.getPlataforma());
                ps.setDouble(3,j.getPreco());
                ps.setString(4,j.getImagemPath());
                // Executa o INSERT no banco
                ps.executeLargeUpdate();
            
        } catch (Exception e) {
            // Caso dÊ erro, mostre  a mensagem
            throw new RuntimeException("Erro ao inserir: " + e.getMessage());
        }
    }
    //=========================
    // ATUALIZAR (UPDATE)
    // =======================
    public void atualizar( Jogo j){
        String sql = "UPDATE jogo SET titulo = ?, plataforma = ?, preco = ?, imagem_path = ? WHERE id = ?";
        
        try (Connection c = ConnectionFactory.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            
            
        } catch (Exception e) {
        }
    }
    
    
    
}
