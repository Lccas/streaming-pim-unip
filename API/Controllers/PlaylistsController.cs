using Microsoft.AspNetCore.Mvc;
using StreamingPIM.Modelagem.Models;
using StreamingPIM.Modelagem.Repositories;

namespace StreamingPIM.Modelagem.Controllers;

[ApiController]
[Route("api/[controller]")]
public class PlaylistsController : ControllerBase
{
    private readonly IPlaylistRepository _repository;
    private readonly IConteudoRepository _conteudoRepository;
    private readonly ICriadorRepository _criadorRepository;

    public PlaylistsController(IPlaylistRepository repository, IConteudoRepository conteudoRepository, ICriadorRepository criadorRepository)
    {
        _repository = repository;
        _conteudoRepository = conteudoRepository;
        _criadorRepository = criadorRepository;
    }

    [HttpGet]
    public ActionResult<List<Playlist>> GetAll()
    {
        var playlists = _repository.GetAllPlaylists();
        foreach (var playlist in playlists)
        {
            if (playlist.Items != null)
            {
                foreach (var item in playlist.Items)
                {
                    if (item.ConteudoId > 0)
                    {
                        var conteudo = _conteudoRepository.GetConteudoByID(item.ConteudoId);
                        if (conteudo != null)
                        {
                            if (conteudo.CriadorId > 0)
                            {
                                var criador = _criadorRepository.GetCriadorByID(conteudo.CriadorId);
                                if (criador != null)
                                {
                                    criador.Conteudos = new();
                                    conteudo.Criador = criador;
                                }
                            }
                            conteudo.Items = new();
                            item.Conteudo = conteudo;
                        }
                    }
                    item.Playlist = null;
                }
            }
        }
        return Ok(playlists);
    }

    [HttpGet("{id}")]
    public ActionResult<Playlist> GetById(int id)
    {
        var playlist = _repository.GetPlaylistByID(id);
        if (playlist == null)
            return NotFound();
        
        if (playlist.Items != null)
        {
            foreach (var item in playlist.Items)
            {
                if (item.ConteudoId > 0)
                {
                    var conteudo = _conteudoRepository.GetConteudoByID(item.ConteudoId);
                    if (conteudo != null)
                    {
                        if (conteudo.CriadorId > 0)
                        {
                            var criador = _criadorRepository.GetCriadorByID(conteudo.CriadorId);
                            if (criador != null)
                            {
                                criador.Conteudos = new();
                                conteudo.Criador = criador;
                            }
                        }
                        conteudo.Items = new();
                        item.Conteudo = conteudo;
                    }
                }
                item.Playlist = null; // Evitar ciclo
            }
        }
        
        return Ok(playlist);
    }

    [HttpPost]
    public ActionResult<Playlist> Create(Playlist playlist)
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
        
        _repository.AddPlaylist(playlist);
        return CreatedAtAction(nameof(GetById), new { id = playlist.Id }, playlist);
    }

    [HttpPut("{id}")]
    public IActionResult Update(int id, Playlist playlist)
    {
        if (id != playlist.Id)
            return BadRequest();
        
        var existing = _repository.GetPlaylistByID(id);
        if (existing == null)
            return NotFound();
        
        playlist.Usuario = null;
        if (playlist.Items != null)
        {
            foreach (var item in playlist.Items)
            {
                item.Playlist = null;
                item.Conteudo = null;
            }
        }
        
        _repository.UpdatePlaylist(playlist);
        return NoContent();
    }

    [HttpDelete("{id}")]
    public IActionResult Delete(int id)
    {
        var playlist = _repository.GetPlaylistByID(id);
        if (playlist == null)
            return NotFound();
        
        _repository.DeletePlaylist(id);
        return NoContent();
    }
}

