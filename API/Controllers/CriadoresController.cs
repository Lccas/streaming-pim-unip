using Microsoft.AspNetCore.Mvc;
using StreamingPIM.Modelagem.Models;
using StreamingPIM.Modelagem.Repositories;
using System.Linq;

namespace StreamingPIM.Modelagem.Controllers;

[ApiController]
[Route("api/[controller]")]
public class CriadoresController : ControllerBase
{
    private readonly ICriadorRepository _repository;
    private readonly IConteudoRepository _conteudoRepository;

    public CriadoresController(ICriadorRepository repository, IConteudoRepository conteudoRepository)
    {
        _repository = repository;
        _conteudoRepository = conteudoRepository;
    }

    [HttpGet]
    public ActionResult<List<Criador>> GetAll()
    {
        var criadores = _repository.GetAllCriadores();
        var todosConteudos = _conteudoRepository.GetAllConteudos();
        
        foreach (var criador in criadores)
        {
            var conteudosDoCriador = todosConteudos.Where(c => c.CriadorId == criador.Id).ToList();
            foreach (var conteudo in conteudosDoCriador)
            {
                conteudo.Criador = null;
            }
            criador.Conteudos = conteudosDoCriador;
        }
        
        return Ok(criadores);
    }

    [HttpGet("{id}")]
    public ActionResult<Criador> GetById(int id)
    {
        var criador = _repository.GetCriadorByID(id);
        if (criador == null)
            return NotFound();
        
        var todosConteudos = _conteudoRepository.GetAllConteudos();
        var conteudosDoCriador = todosConteudos.Where(c => c.CriadorId == criador.Id).ToList();
        foreach (var conteudo in conteudosDoCriador)
        {
            conteudo.Criador = null;
        }
        criador.Conteudos = conteudosDoCriador;
        
        return Ok(criador);
    }

    [HttpPost]
    public ActionResult<Criador> Create(Criador criador)
    {
        criador.Conteudos = new();
        
        _repository.AddCriador(criador);
        
        return CreatedAtAction(nameof(GetById), new { id = criador.Id }, criador);
    }

    [HttpPut("{id}")]
    public IActionResult Update(int id, Criador criador)
    {
        if (id != criador.Id)
            return BadRequest();
        
        var existing = _repository.GetCriadorByID(id);
        if (existing == null)
            return NotFound();
        
        if (criador.Conteudos != null)
        {
            foreach (var conteudo in criador.Conteudos)
            {
                conteudo.Criador = null;
                if (conteudo.Items != null)
                {
                    foreach (var item in conteudo.Items)
                    {
                        item.Playlist = null;
                        item.Conteudo = null;
                    }
                }
            }
        }
        
        _repository.UpdateCriador(criador);
        return NoContent();
    }

    [HttpDelete("{id}")]
    public IActionResult Delete(int id)
    {
        var criador = _repository.GetCriadorByID(id);
        if (criador == null)
            return NotFound();
        
        _repository.DeleteCriador(id);
        return NoContent();
    }
}

