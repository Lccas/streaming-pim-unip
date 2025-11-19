using System.Collections.Generic;
namespace StreamingPIM.Modelagem.Models
{
    public class Criador
    {
        public int Id { get; set; }
        public string Nome { get; set; } = string.Empty;
        public List<Conteudo> Conteudos { get; set; } = new();

    }
}
