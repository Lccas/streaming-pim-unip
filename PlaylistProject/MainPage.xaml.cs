using Microsoft.Maui.Controls;

namespace PlaylistProject.Views
{
    public partial class MainPage : ContentPage
    {
        public MainPage(PlaylistProject.ViewModels.DashboardViewModel vm)
        {
            InitializeComponent();
            BindingContext = vm;
        }
    }
}