using Microsoft.Maui.Controls;

namespace PlaylistProject.Views
{
    public partial class UploadPage : ContentPage
    {
        public UploadPage(PlaylistProject.ViewModels.UploadViewModel vm)
        {
            InitializeComponent();
            BindingContext = vm;
        }
    }
}