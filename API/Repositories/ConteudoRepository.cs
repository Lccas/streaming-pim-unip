using StreamingPIM.Modelagem.Models;

namespace StreamingPIM.Modelagem.Repositories;

public class ConteudoRepository : IConteudoRepository
{
    private static List<Conteudo> _conteudos = new();
    private static int _nextId = 1;

    public List<Conteudo> GetAllConteudos()
    {
        return _conteudos;
    }

    public Conteudo? GetConteudoByID(int id)
    {
        return _conteudos.FirstOrDefault(c => c.Id == id);
    }

    public void AddConteudo(Conteudo conteudo)
    {
        conteudo.Id = _nextId++;
        _conteudos.Add(conteudo);
    }

    public void UpdateConteudo(Conteudo conteudo)
    {
        var existing = GetConteudoByID(conteudo.Id);
        if (existing != null)
        {
            existing.Titulo = conteudo.Titulo;
            existing.Tipo = conteudo.Tipo;
            existing.CriadorId = conteudo.CriadorId;
            existing.VideoUrl = conteudo.VideoUrl;
        }
    }

    public void DeleteConteudo(int id)
    {
        var conteudo = GetConteudoByID(id);
        if (conteudo != null)
        {
            _conteudos.Remove(conteudo);
        }
    }
}

