using StreamingPIM.Modelagem.Models;

namespace StreamingPIM.Modelagem.Repositories;

public class PlaylistRepository : IPlaylistRepository
{
    private static List<Playlist> _playlists = new();
    private static int _nextId = 1;

    public List<Playlist> GetAllPlaylists()
    {
        return _playlists;
    }

    public Playlist? GetPlaylistByID(int id)
    {
        return _playlists.FirstOrDefault(p => p.Id == id);
    }

    public void AddPlaylist(Playlist playlist)
    {
        playlist.Id = _nextId++;
        _playlists.Add(playlist);
    }

    public void UpdatePlaylist(Playlist playlist)
    {
        var existing = GetPlaylistByID(playlist.Id);
        if (existing != null)
        {
            existing.Nome = playlist.Nome;
            existing.UsuarioId = playlist.UsuarioId;
            if (playlist.Items != null)
            {
                existing.Items = playlist.Items;
            }
        }
    }

    public void DeletePlaylist(int id)
    {
        var playlist = GetPlaylistByID(id);
        if (playlist != null)
        {
            _playlists.Remove(playlist);
        }
    }
}

