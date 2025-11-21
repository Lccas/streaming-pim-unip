using Microsoft.Maui.Controls;

namespace PlaylistProject
{
    public partial class AppShell : Shell
    {
        public AppShell()
        {
            InitializeComponent();

            // Registrar rotas para páginas que não estão como ShellContent
            Routing.RegisterRoute(nameof(Views.PlaylistEditorPage), typeof(Views.PlaylistEditorPage));
            Routing.RegisterRoute(nameof(Views.MetricsPage), typeof(Views.MetricsPage));
        }
    }
}
