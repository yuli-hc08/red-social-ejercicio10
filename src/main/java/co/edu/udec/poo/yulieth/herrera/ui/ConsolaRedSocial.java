package co.edu.udec.poo.yulieth.herrera.ui;

import co.edu.udec.poo.yulieth.herrera.domain.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsolaRedSocial {
    private final Scanner scanner = new Scanner(System.in);
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Grupo> grupos = new ArrayList<>();
    private final List<Articulo> articulos = new ArrayList<>();
    private final List<Comentario> comentarios = new ArrayList<>();
    private final List<Noticia> noticias = new ArrayList<>();
    private final List<MensajePrivado> mensajes = new ArrayList<>();

    public void iniciar() {
        cargarDatosIniciales();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");
            switch (opcion) {
                case 1 -> registrarUsuarioConPerfil();
                case 2 -> crearGrupo();
                case 3 -> publicarArticulo();
                case 4 -> comentarArticulo();
                case 5 -> publicarNoticia();
                case 6 -> enviarMensajePrivado();
                case 7 -> consultarTodo();
                case 0 -> System.out.println("Saliendo de la aplicacion...");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n=== RED SOCIAL - EJERCICIO 10 ===");
        System.out.println("1. Registrar usuario y perfil");
        System.out.println("2. Crear grupo");
        System.out.println("3. Publicar articulo en grupo");
        System.out.println("4. Comentar articulo");
        System.out.println("5. Publicar noticia");
        System.out.println("6. Enviar mensaje privado");
        System.out.println("7. Consultar objetos registrados");
        System.out.println("0. Salir");
    }

    private void cargarDatosIniciales() {
        PerfilUsuario perfilBase = new PerfilUsuario();
        perfilBase.setCiudad("Cartagena");
        perfilBase.setPais("Colombia");
        perfilBase.setFechaNacimiento(LocalDate.of(2002, 5, 14));
        perfilBase.setIntereses("Java, POO, lectura");

        Usuario base = new Usuario();
        base.setNick("yulieth");
        base.setContrasena("1234");
        base.setCorreoElectronico("yulieth@correo.edu.co");
        base.setCorreoVerificado(true);
        base.setActivo(true);
        base.setPerfil(perfilBase);
        usuarios.add(base);

        Grupo grupoBase = new Grupo("POO y Java", "Comunidad de practica de programacion orientada a objetos", base);
        grupos.add(grupoBase);
    }

    private void registrarUsuarioConPerfil() {
        System.out.println("\n-- Nuevo Usuario --");
        String nick = leerTexto("Nick: ");
        String contrasena = leerTexto("Contrasena: ");
        String correo = leerTexto("Correo electronico: ");
        String telefono = leerTexto("Telefono movil (opcional, enter para omitir): ");

        Usuario usuario = new Usuario();
        usuario.setNick(nick);
        usuario.setContrasena(contrasena);
        usuario.setCorreoElectronico(correo);
        if (!telefono.isBlank()) {
            usuario.setTelefonoMovil(telefono);
        }
        usuario.setCorreoVerificado(true);
        usuario.setActivo(true);

        PerfilUsuario perfil = new PerfilUsuario();
        perfil.setCiudad(leerTexto("Ciudad: "));
        perfil.setPais(leerTexto("Pais: "));
        perfil.setIntereses(leerTexto("Intereses: "));
        usuario.setPerfil(perfil);

        usuarios.add(usuario);
        System.out.println("Usuario '" + usuario.getNick() + "' registrado correctamente.");
    }

    private void crearGrupo() {
        if (usuarios.isEmpty()) {
            System.out.println("Primero registra al menos un usuario.");
            return;
        }
        System.out.println("\n-- Nuevo Grupo --");
        Usuario creador = seleccionarUsuario("Selecciona el indice del creador:");
        if (creador == null) return;

        String nombre = leerTexto("Nombre del grupo: ");
        String descripcion = leerTexto("Descripcion: ");

        Grupo grupo = new Grupo(nombre, descripcion, creador);
        grupos.add(grupo);
        System.out.println("Grupo '" + grupo.getNombre() + "' creado.");
    }

    private void publicarArticulo() {
        if (usuarios.isEmpty() || grupos.isEmpty()) {
            System.out.println("Necesitas al menos un usuario y un grupo.");
            return;
        }
        System.out.println("\n-- Nuevo Articulo --");
        Usuario autor = seleccionarUsuario("Selecciona el indice del autor:");
        Grupo grupo = seleccionarGrupo("Selecciona el indice del grupo:");
        if (autor == null || grupo == null) return;

        String titulo = leerTexto("Titulo: ");
        String contenido = leerTexto("Contenido: ");

        Articulo articulo = new Articulo(titulo, contenido, autor, grupo);
        articulo.setEstadoEditorial(EstadoEditorial.APROBADO);
        articulos.add(articulo);
        System.out.println("Articulo '" + articulo.getTitulo() + "' publicado en '" + grupo.getNombre() + "'.");
    }

    private void comentarArticulo() {
        if (usuarios.isEmpty() || articulos.isEmpty()) {
            System.out.println("Necesitas al menos un usuario y un articulo publicado.");
            return;
        }
        System.out.println("\n-- Nuevo Comentario --");
        Usuario autor = seleccionarUsuario("Selecciona el indice del comentarista:");
        Articulo articulo = seleccionarArticulo("Selecciona el indice del articulo:");
        if (autor == null || articulo == null) return;

        String texto = leerTexto("Texto del comentario: ");
        Comentario comentario = new Comentario(texto, autor, articulo);
        comentarios.add(comentario);
        System.out.println("Comentario agregado.");
    }

    private void publicarNoticia() {
        if (usuarios.isEmpty()) {
            System.out.println("Necesitas al menos un usuario.");
            return;
        }
        System.out.println("\n-- Nueva Noticia --");
        Usuario autor = seleccionarUsuario("Selecciona el indice del autor:");
        if (autor == null) return;

        String titulo = leerTexto("Titulo de la noticia: ");
        String contenido = leerTexto("Contenido: ");

        Noticia noticia = new Noticia(titulo, contenido, autor);
        noticia.setEstadoModeracion(EstadoModeracionNoticia.APROBADA);
        noticias.add(noticia);
        System.out.println("Noticia publicada con caducidad: " + noticia.getFechaCaducidad());
    }

    private void enviarMensajePrivado() {
        if (usuarios.size() < 2) {
            System.out.println("Necesitas al menos 2 usuarios registrados.");
            return;
        }
        System.out.println("\n-- Nuevo Mensaje Privado --");
        Usuario remitente = seleccionarUsuario("Selecciona el indice del remitente:");
        Usuario destinatario = seleccionarUsuario("Selecciona el indice del destinatario:");
        if (remitente == null || destinatario == null) return;

        String asunto = leerTexto("Asunto: ");
        String cuerpo = leerTexto("Mensaje: ");

        MensajePrivado mensaje = new MensajePrivado(asunto, cuerpo, remitente, destinatario);
        mensajes.add(mensaje);
        System.out.println("Mensaje enviado a @" + destinatario.getNick() + " (notificacion correo: " + mensaje.isNotificacionCorreoEnviada() + ").");
    }

    private void consultarTodo() {
        System.out.println("\n=== RESUMEN DE OBJETOS EN MEMORIA ===");
        System.out.println("Usuarios (" + usuarios.size() + "):");
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            String ciudad = (u.getPerfil() != null && u.getPerfil().getCiudad() != null) ? u.getPerfil().getCiudad() : "Sin perfil";
            System.out.println("  [" + i + "] @" + u.getNick() + " | Correo: " + u.getCorreoElectronico() + " | Ciudad: " + ciudad);
        }

        System.out.println("Grupos (" + grupos.size() + "):");
        for (int i = 0; i < grupos.size(); i++) {
            Grupo g = grupos.get(i);
            System.out.println("  [" + i + "] " + g.getNombre() + " | Miembros: " + g.getMiembros().size() + " | Articulos: " + g.getArticulos().size());
        }

        System.out.println("Articulos (" + articulos.size() + "):");
        for (int i = 0; i < articulos.size(); i++) {
            Articulo a = articulos.get(i);
            String nombreAutor = (a.getAutor() != null) ? a.getAutor().getNick() : "N/A";
            System.out.println("  [" + i + "] " + a.getTitulo() + " | Autor: @" + nombreAutor + " | Estado: " + a.getEstadoEditorial());
        }

        System.out.println("Comentarios (" + comentarios.size() + "): " + comentarios.size() + " registrados.");
        System.out.println("Noticias (" + noticias.size() + "): " + noticias.size() + " publicadas.");
        System.out.println("Mensajes privados (" + mensajes.size() + "): " + mensajes.size() + " enviados.");
    }

    private Usuario seleccionarUsuario(String mensaje) {
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println("  [" + i + "] @" + usuarios.get(i).getNick());
        }
        int idx = leerEntero(mensaje + " ");
        if (idx < 0 || idx >= usuarios.size()) {
            System.out.println("Indice invalido.");
            return null;
        }
        return usuarios.get(idx);
    }

    private Grupo seleccionarGrupo(String mensaje) {
        for (int i = 0; i < grupos.size(); i++) {
            System.out.println("  [" + i + "] " + grupos.get(i).getNombre());
        }
        int idx = leerEntero(mensaje + " ");
        if (idx < 0 || idx >= grupos.size()) {
            System.out.println("Indice invalido.");
            return null;
        }
        return grupos.get(idx);
    }

    private Articulo seleccionarArticulo(String mensaje) {
        for (int i = 0; i < articulos.size(); i++) {
            System.out.println("  [" + i + "] " + articulos.get(i).getTitulo());
        }
        int idx = leerEntero(mensaje + " ");
        if (idx < 0 || idx >= articulos.size()) {
            System.out.println("Indice invalido.");
            return null;
        }
        return articulos.get(idx);
    }

    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linea = scanner.nextLine();
            try {
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero.");
            }
        }
    }
}