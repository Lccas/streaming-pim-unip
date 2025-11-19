using System.Collections.Generic;

namespace StreamingPIM.Modelagem.Models;

public class Usuario
{
    public int Id { get; set; }
    public string Nome { get; set; } = string.Empty;
    public string Email { get; set; } = string.Empty;
    public string Senha { get; set; } = string.Empty;
    public List<Playlist> Playlists { get; set; } = new();
}

