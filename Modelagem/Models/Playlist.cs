using System.Collections.Generic;


namespace StreamingPIM.Modelagem.Models
{
   public class Playlist
    {
     public int Id { get; set; }
        public string Nome { get; set; } = string.Empty;
        public int UsuarioId { get; set; }
        public Usuario? Usuario { get; set; }
        public List<ItemPlaylist> Items { get; set; } = new();
        public Playlist() { }
    }
}
