package domain;

import persistence.entity.Autor;
import persistence.entity.Mensaje;
import services.AutorService;
import services.MensajeService;
import util.ScannerUtils;

import java.util.List;

public class Main {
    public static void main(String[] args){
        ScannerUtils scanner = new ScannerUtils();
        AutorService autorService = new AutorService();
        MensajeService mensajeService = new MensajeService();

        Autor currentAutor;

        int resLogin;
        do {
            resLogin = scanner.capturarInt
                    ("MENU: \n1.- Iniciar Sesion \n0.- Salir");
            switch (resLogin){
                case 1:
                    String autorName = scanner.capturarTexto("Ingresa tu nombre de Usuario");
                    currentAutor = autorService.Login(autorName);
                    if(currentAutor == null){
                        System.out.println("Usuario Invalido");
                    }else {
                        System.out.println("¡Bienvenido " + currentAutor.getNombre() + "!");
                        int respuesta;
                        List<Mensaje> mensajes;
                        do{
                            respuesta = scanner.capturarInt
                                    ("MENU: \n1.- Ver Mensajes \n2.- Crear Mensaje \n3.- Editar Mensaje \n4.- Borrar Mensaje \n0.- Salir");
                            switch (respuesta){
                                case 1:
                                    mensajes = mensajeService.listarMensajes(currentAutor);
                                    mensajes.forEach(m -> {
                                        System.out.println("ID: " + m.getMensaje());
                                        System.out.println(m.getMensaje());
                                        System.out.println(m.getFechaMensaje());
                                    });
                                    break;
                                case 2:
                                    String mensaje = scanner.capturarTexto("Escribe el nuevo mensaje:");
                                    if(mensajeService.crearMensaje(currentAutor, mensaje)){
                                        System.out.println("Mensaje creado correctamente");
                                    }else {
                                        System.out.println("Error al crear el mensaje");
                                    }
                                    break;
                                case 3:
                                    mensajes = mensajeService.listarMensajes(currentAutor);
                                    mensajes.forEach(m -> {
                                        System.out.println("ID: " + m.getMensaje());
                                        System.out.println(m.getMensaje());
                                        System.out.println(m.getFechaMensaje());
                                    });
                                    int idEdit = scanner.capturarInt("Selecciona el ID del mensaje a editar:");
                                    String edit = scanner.capturarTexto("Escribe el mensaje actualizado:");
                                    if(mensajeService.updateMensaje(idEdit, edit)){
                                        System.out.println("Mensaje Actualizado Correctamente");
                                    }
                                    break;
                                case 4:
                                    mensajes = mensajeService.listarMensajes(currentAutor);
                                    mensajes.forEach(m -> {
                                        System.out.println("ID: " + m.getMensaje());
                                        System.out.println(m.getMensaje());
                                        System.out.println(m.getFechaMensaje());
                                    });
                                    int idDelete = scanner.capturarInt("Selecciona el ID del mensaje a eliminar:");
                                    if(mensajeService.deleteMensaje(idDelete)){
                                        System.out.println("Mensaje Eliminado Correctamente");
                                    }
                                    break;
                                default:
                                    System.out.println("Opcion Invalida");
                                    break;
                            }
                        } while (respuesta != 0);
                        System.out.println("Hasta la proxima");
                    }
                    break;
                default:
                    System.out.println("Opcion Invalida");
                    break;
            }
        }while (resLogin != 0);

    }
}
