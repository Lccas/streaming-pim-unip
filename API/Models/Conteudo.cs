using System.Collections.Generic;

namespace StreamingPIM.Modelagem.Models;

public class Conteudo
{
    public int Id { get; set; }
    public string Titulo { get; set; } = string.Empty;
    public string Tipo { get; set; } = string.Empty;
    public int CriadorId { get; set; }
    public Criador? Criador { get; set; }
    public string VideoUrl { get; set; } = string.Empty;
    public List<ItemPlaylist> Items { get; set; } = new();
}

