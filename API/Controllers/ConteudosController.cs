using Microsoft.AspNetCore.Mvc;
using StreamingPIM.Modelagem.Models;
using StreamingPIM.Modelagem.Repositories;

namespace StreamingPIM.Modelagem.Controllers;

[ApiController]
[Route("api/[controller]")]
public class ConteudosController : ControllerBase
{
    private readonly IConteudoRepository _repository;
    private readonly ICriadorRepository _criadorRepository;

    public ConteudosController(IConteudoRepository repository, ICriadorRepository criadorRepository)
    {
        _repository = repository;
        _criadorRepository = criadorRepository;
    }

    [HttpGet]
    public ActionResult<List<Conteudo>> GetAll()
    {
        var conteudos = _repository.GetAllConteudos();
        foreach (var conteudo in conteudos)
        {
            if (conteudo.CriadorId > 0)
            {
                conteudo.Criador = _criadorRepository.GetCriadorByID(conteudo.CriadorId);
            }
        }
        return Ok(conteudos);
    }

    [HttpGet("{id}")]
    public ActionResult<Conteudo> GetById(int id)
    {
        var conteudo = _repository.GetConteudoByID(id);
        if (conteudo == null)
            return NotFound();
        
        if (conteudo.CriadorId > 0)
        {
            conteudo.Criador = _criadorRepository.GetCriadorByID(conteudo.CriadorId);
        }
        
        return Ok(conteudo);
    }

    [HttpPost]
    public ActionResult<Conteudo> Create(Conteudo conteudo)
    {
        conteudo.Criador = null;
        conteudo.Items = new();
        
        _repository.AddConteudo(conteudo);
        
        if (conteudo.CriadorId > 0)
        {
            conteudo.Criador = _criadorRepository.GetCriadorByID(conteudo.CriadorId);
        }
        
        return CreatedAtAction(nameof(GetById), new { id = conteudo.Id }, conteudo);
    }

    [HttpPut("{id}")]
    public IActionResult Update(int id, Conteudo conteudo)
    {
        if (id != conteudo.Id)
            return BadRequest();
        
        var existing = _repository.GetConteudoByID(id);
        if (existing == null)
            return NotFound();
        
        conteudo.Criador = null;
        if (conteudo.Items != null)
        {
            foreach (var item in conteudo.Items)
            {
                item.Playlist = null;
                item.Conteudo = null;
            }
        }
        
        _repository.UpdateConteudo(conteudo);
        return NoContent();
    }

    [HttpDelete("{id}")]
    public IActionResult Delete(int id)
    {
        var conteudo = _repository.GetConteudoByID(id);
        if (conteudo == null)
            return NotFound();
        
        _repository.DeleteConteudo(id);
        return NoContent();
    }
}

