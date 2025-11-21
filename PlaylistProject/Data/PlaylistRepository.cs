using System.Collections.Generic;
using System.Linq;

namespace PlaylistProject.Data
{
    public class PlaylistRepository
    {
        private readonly List<Models.Playlist> _playlists = new();
        private int _nextId = 1;

        public PlaylistRepository(string dbPath)
        {
            // dbPath accepted for compatibility; this simple implementation uses in-memory storage.
        }

        public List<Models.Playlist> GetAllPlaylists() => _playlists.ToList();

        public Models.Playlist? GetPlaylistByID(int id) => _playlists.FirstOrDefault(p => p.Id == id);

        public void AddPlaylist(Models.Playlist p)
        {
            p.Id = _nextId++;
            _playlists.Add(p);
        }

        public void UpdatePlaylist(Models.Playlist p)
        {
            var existing = GetPlaylistByID(p.Id);
            if (existing != null)
            {
                existing.Title = p.Title;
                existing.Description = p.Description;
            }
        }

        public void DeletePlaylist(int id)
        {
            var existing = GetPlaylistByID(id);
            if (existing != null) _playlists.Remove(existing);
        }
    }
}
