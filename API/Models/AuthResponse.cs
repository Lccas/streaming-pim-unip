namespace StreamingPIM.Modelagem.Models;

public class AuthResponse
{
    public bool Sucesso { get; set; }
    public string Mensagem { get; set; } = string.Empty;
    public Usuario? Usuario { get; set; }
    public string? Token { get; set; }
}

