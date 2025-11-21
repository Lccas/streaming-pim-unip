using Microsoft.Maui.Controls;

namespace PlaylistProject.Views
{
    public partial class MetricsPage : ContentPage
    {
        public MetricsPage(PlaylistProject.ViewModels.MetricsViewModel vm)
        {
            InitializeComponent();
            BindingContext = vm;
        }
    }
}