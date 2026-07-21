/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import java.util.ArrayList;
import model.Cliente;
import model.Pessoa;

/**
 *
 * @author chris
 */
public interface iAgend {
        public void salvarClientes(ArrayList<Pessoa> listaClientes);
        public ArrayList<Cliente> carregarClientes();
    
}
