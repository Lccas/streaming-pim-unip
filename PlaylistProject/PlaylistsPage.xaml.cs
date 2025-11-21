using Microsoft.Maui.Controls;
using System;

namespace PlaylistProject.Views
{
    public partial class PlaylistsPage : ContentPage
    {
        public PlaylistsPage(PlaylistProject.ViewModels.PlaylistsViewModel vm)
        {
            InitializeComponent();
            BindingContext = vm;
        }

        private async void OnUploadClicked(object sender, EventArgs e)
        {
            try
            {
                await Shell.Current.GoToAsync("//upload");
            }
            catch (Exception ex)
            {
                System.Diagnostics.Debug.WriteLine($"Navigation error to upload: {ex}");
            }
        }
    }
}