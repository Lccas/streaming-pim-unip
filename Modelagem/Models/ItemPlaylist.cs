using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace StreamingPIM.Modelagem.Models
{
    public class ItemPlaylist
    {
        public int PlaylistId { get; set}
        public Playlist? Playlist { get; set; }
        public int ConteudoId { get; set; }
        public Conteudo? Conteudo { get; set; }
    }
}
