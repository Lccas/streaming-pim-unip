using StreamingPIM.Modelagem.Models;

namespace StreamingPIM.Modelagem.Repositories;

public class CriadorRepository : ICriadorRepository
{
    private static List<Criador> _criadores = new();
    private static int _nextId = 1;

    public List<Criador> GetAllCriadores()
    {
        return _criadores;
    }

    public Criador? GetCriadorByID(int id)
    {
        return _criadores.FirstOrDefault(c => c.Id == id);
    }

    public void AddCriador(Criador criador)
    {
        criador.Id = _nextId++;
        _criadores.Add(criador);
    }

    public void UpdateCriador(Criador criador)
    {
        var existing = GetCriadorByID(criador.Id);
        if (existing != null)
        {
            existing.Nome = criador.Nome;
        }
    }

    public void DeleteCriador(int id)
    {
        var criador = GetCriadorByID(id);
        if (criador != null)
        {
            _criadores.Remove(criador);
        }
    }
}

