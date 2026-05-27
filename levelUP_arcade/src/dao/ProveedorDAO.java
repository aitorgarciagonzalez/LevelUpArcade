package dao;

import model.Proveedor;
import java.util.List;

public interface ProveedorDAO {
    List<Proveedor> findAll() throws Exception;
}
