using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using StreamingPIM.Modelagem.Models;
namespace StreamingPIM.Modelagem.Repositories
{
    public interface IPlaylistRepository
{
        List<Playlist> GetAllPlaylists();
        Playlist? GetPlaylistByID(int id);
        void AddPlaylist (Playlist playlist);
        void UpdatePlaylist (Playlist playlist);
        void DeletePlaylist (int id);

    }
}
