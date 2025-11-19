using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

using StreamingPIM.Modelagem.Models;
using StreamingPIM.Modelagem.Repositories;
namespace StreamingPIM.Modelagem.Repositories
{
    public class PlaylistRepository : IPlaylistRepository
    {
        public List<Playlist> GetAllPlaylists()
        {
            return new List<Playlist>();
        }
        public Playlist? GetPlaylistByID(int id)
        {
            return null;
        }
        public void AddPlaylist(Playlist playlist)
        {

        }
        public void UpdatePlaylist(Playlist playlist)
        {

        }
        public void DeletePlaylist(int id)
        {

        }

    }
}
