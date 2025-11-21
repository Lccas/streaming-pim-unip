using System.Collections.ObjectModel;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.Input;

namespace PlaylistProject.ViewModels
{
    public partial class PlaylistsViewModel : ObservableObject
    {
        private readonly Data.PlaylistRepository _repo;

        public ObservableCollection<Models.Playlist> Playlists { get; } = new();

        public IRelayCommand NewCommand { get; }
        public IAsyncRelayCommand<Models.Playlist> EditCommand { get; }
        public IAsyncRelayCommand<Models.Playlist> DeleteCommand { get; }

        public PlaylistsViewModel(Data.PlaylistRepository repo)
        {
            _repo = repo;
            NewCommand = new RelayCommand(OnNew);
            EditCommand = new AsyncRelayCommand<Models.Playlist>(OnEditAsync);
            DeleteCommand = new AsyncRelayCommand<Models.Playlist>(OnDeleteAsync);
            Load();
        }

        private void Load()
        {
            Playlists.Clear();
            var list = _repo.GetAllPlaylists();
            foreach (var p in list) Playlists.Add(p);
        }

        private void OnNew()
        {
            // navegar para editor sem id
            Shell.Current.GoToAsync(nameof(Views.PlaylistEditorPage));
        }

        private async Task OnEditAsync(Models.Playlist p)
        {
            if (p == null) return;
            await Shell.Current.GoToAsync($"{nameof(Views.PlaylistEditorPage)}?playlistId={p.Id}");
        }

        private async Task OnDeleteAsync(Models.Playlist p)
        {
            if (p == null) return;
            _repo.DeletePlaylist(p.Id);
            Playlists.Remove(p);
            await Task.CompletedTask;
        }
    }
}