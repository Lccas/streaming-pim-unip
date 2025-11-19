using StreamingPIM.Modelagem.Models;

namespace StreamingPIM.Modelagem.Repositories;

public interface IUsuarioRepository
{
    List<Usuario> GetAllUsuarios();
    Usuario? GetUsuarioByID(int id);
    Usuario? GetUsuarioByEmail(string email);
    void AddUsuario(Usuario usuario);
    void UpdateUsuario(Usuario usuario);
    void DeleteUsuario(int id);
}

