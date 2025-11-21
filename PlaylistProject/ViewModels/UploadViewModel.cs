using System.IO;
using System.Threading.Tasks;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Storage;
using Microsoft.Maui.Controls;

namespace PlaylistProject.ViewModels
{
    public partial class UploadViewModel : ObservableObject
    {
        private readonly Services.FileService _fileService;
        private readonly Data.PlaylistRepository _repo;

        [ObservableProperty] string title;
        [ObservableProperty] string description;
        [ObservableProperty] string selectedFileName;
        [ObservableProperty] bool isBusy;

        public IAsyncRelayCommand PickFileCommand { get; }
        public IAsyncRelayCommand UploadCommand { get; }

        private string _pickedFilePath;

        public UploadViewModel(Services.FileService fileService, Data.PlaylistRepository repo)
        {
            _fileService = fileService;
            _repo = repo;
            PickFileCommand = new AsyncRelayCommand(PickFileAsync);
            UploadCommand = new AsyncRelayCommand(UploadAsync);
        }

        private async Task PickFileAsync()
        {
            var result = await FilePicker.Default.PickAsync();
            if (result != null)
            {
                SelectedFileName = result.FileName;
                // copiar para app storage
                using var stream = await result.OpenReadAsync();
                _pickedFilePath = await _fileService.SaveFileAsync(stream, result.FileName);
            }
        }

        private async Task UploadAsync()
        {
            if (string.IsNullOrEmpty(Title) || string.IsNullOrEmpty(_pickedFilePath)) return;
            IsBusy = true;
            try
            {
                // criar registro simples (pode ser UploadItem ou vincular a Playlist)
                var playlist = new Models.Playlist { Title = Title, Description = Description };
                _repo.AddPlaylist(playlist); // ou salvar UploadItem em outro repositório

                // Mostrar confirmação ao usuário
                await Shell.Current.DisplayAlertAsync("Sucesso", "Item salvo com sucesso", "OK");

                // Navegar de volta para o Flyout Playlists (rota absoluta)
                await Shell.Current.GoToAsync("//playlists");
            }
            finally
            {
                IsBusy = false;
            }
        }
    }
}