using System.Collections.ObjectModel;
using System.Linq;
using System.Threading.Tasks;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;

namespace PlaylistProject.ViewModels
{
    public partial class DashboardViewModel : ObservableObject
    {
        private readonly Data.PlaylistRepository _repo;
        private readonly Services.MetricsService _metrics;

        [ObservableProperty]
        private int totalViews;

        [ObservableProperty]
        private int playlistsCount;

        public ObservableCollection<Models.UploadItem> RecentUploads { get; } = new();

        public IAsyncRelayCommand RefreshCommand { get; }
        public async Task LoadAsync()
        {
            // Exemplo simples: repositório síncrono pode ser chamado em Task.Run se necessário
            var playlists = _repo.GetAllPlaylists();
            PlaylistsCount = playlists.Count;
            // Busca métricas (aqui uso .Result apenas para exemplo síncrono; adapte para async)
            TotalViews = playlists.Sum(p => _metrics.GetMetrics(p.Id).Result.Views);

            RecentUploads.Clear();
            // Popular RecentUploads com dados simulados ou reais
            await Task.CompletedTask;
        }

        public IAsyncRelayCommand NavigateToPlaylistsCommand { get; }

        private async Task NavigateToPlaylistsAsync()
        {
            try
            {
                // Navega para o FlyoutItem 'playlists' (rota absoluta evita criação via reflexão)
                await Shell.Current.GoToAsync("//playlists");
            }
            catch (System.Exception ex)
            {
                System.Diagnostics.Debug.WriteLine($"Navigation error: {ex}");
            }
        }

        public DashboardViewModel(Data.PlaylistRepository repo, Services.MetricsService metrics)
        {
            _repo = repo;
            _metrics = metrics;
            RefreshCommand = new AsyncRelayCommand(LoadAsync);
            NavigateToPlaylistsCommand = new AsyncRelayCommand(NavigateToPlaylistsAsync);
        }
    }

}