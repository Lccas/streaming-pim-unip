using StreamingPIM.Modelagem.Models;

namespace StreamingPIM.Modelagem.Repositories;

public interface IConteudoRepository
{
    List<Conteudo> GetAllConteudos();
    Conteudo? GetConteudoByID(int id);
    void AddConteudo(Conteudo conteudo);
    void UpdateConteudo(Conteudo conteudo);
    void DeleteConteudo(int id);
}

