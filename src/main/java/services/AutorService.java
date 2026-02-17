package services;

import persistence.entity.Autor;
import persistence.repository.AutorRepository;

public class AutorService {
    AutorRepository repository = new AutorRepository();

    public Autor Login(String nombre){
        Autor current = repository.getOne(nombre);

        if(nombre != null){
            return current;
        }

        return null;
    }
}
