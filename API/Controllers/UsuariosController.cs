using Microsoft.AspNetCore.Mvc;
using StreamingPIM.Modelagem.Models;
using StreamingPIM.Modelagem.Repositories;

namespace StreamingPIM.Modelagem.Controllers;

[ApiController]
[Route("api/[controller]")]
public class UsuariosController : ControllerBase
{
    private readonly IUsuarioRepository _repository;

    public UsuariosController(IUsuarioRepository repository)
    {
        _repository = repository;
    }

    [HttpGet]
    public ActionResult<List<Usuario>> GetAll()
    {
        var usuarios = _repository.GetAllUsuarios();
        foreach (var usuario in usuarios)
        {
            usuario.Senha = string.Empty;
        }
        return Ok(usuarios);
    }

    [HttpGet("{id}")]
    public ActionResult<Usuario> GetById(int id)
    {
        var usuario = _repository.GetUsuarioByID(id);
        if (usuario == null)
            return NotFound();
        usuario.Senha = string.Empty;
        return Ok(usuario);
    }

    [HttpPost]
    public ActionResult<Usuario> Create(Usuario usuario)
    {
        if (usuario.Playlists != null)
        {
            foreach (var playlist in usuario.Playlists)
            {
                playlist.Usuario = null;
                if (playlist.Items != null)
                {
                    foreach (var item in playlist.Items)
                    {
                        item.Playlist = null;
                        item.Conteudo = null;
                    }
                }
            }
        }
        
        _repository.AddUsuario(usuario);
        return CreatedAtAction(nameof(GetById), new { id = usuario.Id }, usuario);
    }

    [HttpPut("{id}")]
    public IActionResult Update(int id, Usuario usuario)
    {
        if (id != usuario.Id)
            return BadRequest();
        
        var existing = _repository.GetUsuarioByID(id);
        if (existing == null)
            return NotFound();
        
        if (usuario.Playlists != null)
        {
            foreach (var playlist in usuario.Playlists)
            {
                playlist.Usuario = null;
                if (playlist.Items != null)
                {
                    foreach (var item in playlist.Items)
                    {
                        item.Playlist = null;
                        item.Conteudo = null;
                    }
                }
            }
        }
        
        _repository.UpdateUsuario(usuario);
        return NoContent();
    }

    [HttpDelete("{id}")]
    public IActionResult Delete(int id)
    {
        var usuario = _repository.GetUsuarioByID(id);
        if (usuario == null)
            return NotFound();
        
        _repository.DeleteUsuario(id);
        return NoContent();
    }
}

