
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB() {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3306/uc11?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
        String user = "root";
        String password = "Pepeoliruby3."; 

        try {

            conn = DriverManager.getConnection(url, user, password);

            System.out.println("Conexão com o banco realizada com sucesso!");
        } catch (SQLException erro) {
            
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados:\n" + erro.getMessage());
            erro.printStackTrace();
        }

        return conn;
    }
}
