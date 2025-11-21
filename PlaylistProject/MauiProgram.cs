using Microsoft.Extensions.Logging;
using Microsoft.Maui;
using Microsoft.Maui.Hosting;
using System.IO;

namespace PlaylistProject;

public static class MauiProgram
{
	public static MauiApp CreateMauiApp()
	{
		var builder = MauiApp.CreateBuilder();
		builder
			.UseMauiApp<App>()
			.ConfigureFonts(fonts =>
			{
				fonts.AddFont("OpenSans-Regular.ttf", "OpenSansRegular");
				fonts.AddFont("OpenSans-Semibold.ttf", "OpenSansSemibold");
			});

			// Path do DB
            string dbPath = Path.Combine(FileSystem.AppDataDirectory, "playlists.db3");

			// Registrar repositório e serviços
            builder.Services.AddSingleton<Data.PlaylistRepository>(sp => new Data.PlaylistRepository(dbPath));
            builder.Services.AddSingleton<Services.FileService>();
            builder.Services.AddSingleton<Services.MetricsService>();

			// Registrar ViewModels
            builder.Services.AddTransient<ViewModels.DashboardViewModel>();
            builder.Services.AddTransient<ViewModels.PlaylistsViewModel>();
            builder.Services.AddTransient<ViewModels.UploadViewModel>();
            builder.Services.AddTransient<ViewModels.PlaylistEditorViewModel>();
            builder.Services.AddTransient<ViewModels.MetricsViewModel>();

			// Registrar Pages (para construção via DI quando Shell chama Routing.RegisterRoute)
            builder.Services.AddTransient<Views.MainPage>();
            builder.Services.AddTransient<Views.PlaylistsPage>();
            builder.Services.AddTransient<Views.UploadPage>();
            builder.Services.AddTransient<Views.PlaylistEditorPage>();
            builder.Services.AddTransient<Views.MetricsPage>();

#if DEBUG
		builder.Logging.AddDebug();
#endif

		return builder.Build();
	}
}
