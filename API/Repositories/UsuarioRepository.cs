using StreamingPIM.Modelagem.Models;

namespace StreamingPIM.Modelagem.Repositories;

public class UsuarioRepository : IUsuarioRepository
{
    private static List<Usuario> _usuarios = new();
    private static int _nextId = 1;

    public List<Usuario> GetAllUsuarios()
    {
        return _usuarios;
    }

    public Usuario? GetUsuarioByID(int id)
    {
        return _usuarios.FirstOrDefault(u => u.Id == id);
    }

    public Usuario? GetUsuarioByEmail(string email)
    {
        return _usuarios.FirstOrDefault(u => u.Email.Equals(email, StringComparison.OrdinalIgnoreCase));
    }

    public void AddUsuario(Usuario usuario)
    {
        usuario.Id = _nextId++;
        _usuarios.Add(usuario);
    }

    public void UpdateUsuario(Usuario usuario)
    {
        var existing = GetUsuarioByID(usuario.Id);
        if (existing != null)
        {
            existing.Nome = usuario.Nome;
            existing.Email = usuario.Email;
            if (!string.IsNullOrEmpty(usuario.Senha))
            {
                existing.Senha = usuario.Senha;
            }
        }
    }

    public void DeleteUsuario(int id)
    {
        var usuario = GetUsuarioByID(id);
        if (usuario != null)
        {
            _usuarios.Remove(usuario);
        }
    }
}

