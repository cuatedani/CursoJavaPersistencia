package services;

import persistence.entity.Autor;
import persistence.entity.Mensaje;
import persistence.repository.MensajeRepository;
import java.util.List;

public class MensajeService {
    MensajeRepository repository = new MensajeRepository();

    public List<Mensaje> listarMensajes(Autor autor){
        return repository.getByAutor(autor);
    }

    public boolean crearMensaje(Autor autor, String mensaje){
        return  repository.create(autor, mensaje);
    }

    public Mensaje getOneMensaje(int idMensaje){
        return repository.getById(idMensaje);
    }

    public boolean updateMensaje(int idMensaje, String nuevoMensaje){
        Mensaje actual = getOneMensaje(idMensaje);
        if(actual != null){
            return  repository.update(actual, nuevoMensaje);
        }else {
            System.out.println("No se encontro el mensaje a editar");
            return false;
        }
    }

    public boolean deleteMensaje(int idMensaje){
        Mensaje actual = getOneMensaje(idMensaje);
        if(actual != null){
            return  repository.delete(actual);
        }else {
            System.out.println("No se encontro el mensaje a eliminar");
            return false;
        }
    }
}
