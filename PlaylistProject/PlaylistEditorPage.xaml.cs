using Microsoft.Maui.Controls;

namespace PlaylistProject.Views
{
    public partial class PlaylistEditorPage : ContentPage
    {
        public PlaylistEditorPage(PlaylistProject.ViewModels.PlaylistEditorViewModel vm)
        {
            InitializeComponent();
            BindingContext = vm;
        }
    }
}