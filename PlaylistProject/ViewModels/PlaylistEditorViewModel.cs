using System.Collections.Generic;
using System.Threading.Tasks;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;

namespace PlaylistProject.ViewModels
{
    public partial class PlaylistEditorViewModel : ObservableObject, IQueryAttributable
    {
        private readonly Data.PlaylistRepository _repo;

        [ObservableProperty] int id;
        [ObservableProperty] string title;
        [ObservableProperty] string description;

        public IAsyncRelayCommand SaveCommand { get; }

        public PlaylistEditorViewModel(Data.PlaylistRepository repo)
        {
            _repo = repo;
            SaveCommand = new AsyncRelayCommand(SaveAsync);
        }

        public void ApplyQueryAttributes(IDictionary<string, object> query)
        {
            if (query != null && query.TryGetValue("playlistId", out var idObj) && int.TryParse(idObj?.ToString(), out var pid))
            {
                var p = _repo.GetPlaylistByID(pid);
                if (p != null)
                {
                    Id = p.Id;
                    Title = p.Title;
                    Description = p.Description;
                }
            }
        }

        private async Task SaveAsync()
        {
            if (Id == 0)
            {
                var p = new Models.Playlist { Title = Title, Description = Description };
                _repo.AddPlaylist(p);
            }
            else
            {
                var p = new Models.Playlist { Id = Id, Title = Title, Description = Description };
                _repo.UpdatePlaylist(p);
            }

            await Shell.Current.GoToAsync("..");
        }
    }
}