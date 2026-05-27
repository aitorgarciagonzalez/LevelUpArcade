package dao;

import model.Cliente;
import java.util.List;

public interface ClienteDAO {
    List<Cliente> findAll() throws Exception;
    void insert(Cliente c) throws Exception;
    void update(Cliente c) throws Exception;
    void delete(int id) throws Exception;
}
