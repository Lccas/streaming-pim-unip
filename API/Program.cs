using StreamingPIM.Modelagem.Repositories;
using StreamingPIM.Modelagem.Models;

var builder = WebApplication.CreateBuilder(args);

builder.Services.AddControllers()
    .AddJsonOptions(options =>
    {
        options.JsonSerializerOptions.ReferenceHandler = System.Text.Json.Serialization.ReferenceHandler.IgnoreCycles;
        options.JsonSerializerOptions.WriteIndented = true;
        options.JsonSerializerOptions.PropertyNamingPolicy = null;
    });

builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen(c =>
{
    c.SwaggerDoc("v1", new Microsoft.OpenApi.Models.OpenApiInfo 
    { 
        Title = "StreamingPIM API", 
        Version = "v1",
        Description = "API para gerenciamento de streaming"
    });
});

builder.Services.AddCors(options =>
{
    options.AddDefaultPolicy(builder =>
    {
        builder.AllowAnyOrigin()
               .AllowAnyMethod()
               .AllowAnyHeader();
    });
});

builder.Services.AddScoped<IUsuarioRepository, UsuarioRepository>();
builder.Services.AddScoped<IPlaylistRepository, PlaylistRepository>();
builder.Services.AddScoped<IConteudoRepository, ConteudoRepository>();
builder.Services.AddScoped<ICriadorRepository, CriadorRepository>();

var app = builder.Build();

InicializarDados(app.Services);

app.UseCors();
app.UseSwagger();
app.UseSwaggerUI(c =>
{
    c.SwaggerEndpoint("/swagger/v1/swagger.json", "StreamingPIM API V1");
    c.RoutePrefix = "swagger";
    c.DisplayRequestDuration();
});

if (!app.Environment.IsDevelopment())
{
    app.UseHttpsRedirection();
}

app.UseAuthorization();
app.MapControllers();

app.Run();

static void InicializarDados(IServiceProvider services)
{
    using var scope = services.CreateScope();
    var usuarioRepo = scope.ServiceProvider.GetRequiredService<IUsuarioRepository>();
    var criadorRepo = scope.ServiceProvider.GetRequiredService<ICriadorRepository>();
    var conteudoRepo = scope.ServiceProvider.GetRequiredService<IConteudoRepository>();
    var playlistRepo = scope.ServiceProvider.GetRequiredService<IPlaylistRepository>();

    var usuariosExistentes = usuarioRepo.GetAllUsuarios();
    if (usuariosExistentes.Any())
    {
        foreach (var usuario in usuariosExistentes)
        {
            if (string.IsNullOrEmpty(usuario.Senha))
            {
                usuario.Senha = BCrypt.Net.BCrypt.HashPassword("123456");
                usuarioRepo.UpdateUsuario(usuario);
            }
        }
        return;
    }

    var criador1 = new Criador { Nome = "Netflix Originals" };
    var criador2 = new Criador { Nome = "Disney+" };
    var criador3 = new Criador { Nome = "HBO Max" };
    var criador4 = new Criador { Nome = "Amazon Prime" };
    
    criadorRepo.AddCriador(criador1);
    criadorRepo.AddCriador(criador2);
    criadorRepo.AddCriador(criador3);
    criadorRepo.AddCriador(criador4);

    var conteudo1 = new Conteudo { Titulo = "Stranger Things", Tipo = "Série", CriadorId = criador1.Id, VideoUrl = "https://www.youtube.com/embed/U4sndXXtrtE" };
    var conteudo2 = new Conteudo { Titulo = "The Crown", Tipo = "Série", CriadorId = criador1.Id, VideoUrl = "https://www.youtube.com/embed/JWtnJjn6ng0" };
    var conteudo3 = new Conteudo { Titulo = "The Mandalorian", Tipo = "Série", CriadorId = criador2.Id, VideoUrl = "https://www.youtube.com/embed/aOC8E8z_ifw" };
    var conteudo4 = new Conteudo { Titulo = "WandaVision", Tipo = "Série", CriadorId = criador2.Id, VideoUrl = "https://www.youtube.com/embed/sj9J2ecsSpo" };
    var conteudo5 = new Conteudo { Titulo = "Game of Thrones", Tipo = "Série", CriadorId = criador3.Id, VideoUrl = "https://www.youtube.com/embed/KPLWWIOCOOQ" };
    var conteudo6 = new Conteudo { Titulo = "The Boys", Tipo = "Série", CriadorId = criador4.Id, VideoUrl = "https://www.youtube.com/embed/M1bhOaLV4FU" };
    var conteudo7 = new Conteudo { Titulo = "Inception", Tipo = "Filme", CriadorId = criador1.Id, VideoUrl = "https://www.youtube.com/embed/YoHD9XEInc0" };
    var conteudo8 = new Conteudo { Titulo = "Avengers: Endgame", Tipo = "Filme", CriadorId = criador2.Id, VideoUrl = "https://www.youtube.com/embed/TcMBFSGVi1c" };
    
    conteudoRepo.AddConteudo(conteudo1);
    conteudoRepo.AddConteudo(conteudo2);
    conteudoRepo.AddConteudo(conteudo3);
    conteudoRepo.AddConteudo(conteudo4);
    conteudoRepo.AddConteudo(conteudo5);
    conteudoRepo.AddConteudo(conteudo6);
    conteudoRepo.AddConteudo(conteudo7);
    conteudoRepo.AddConteudo(conteudo8);

    var usuario1 = new Usuario 
    { 
        Nome = "João Silva", 
        Email = "joao@email.com",
        Senha = BCrypt.Net.BCrypt.HashPassword("123456")
    };
    var usuario2 = new Usuario 
    { 
        Nome = "Maria Santos", 
        Email = "maria@email.com",
        Senha = BCrypt.Net.BCrypt.HashPassword("123456")
    };
    
    usuarioRepo.AddUsuario(usuario1);
    usuarioRepo.AddUsuario(usuario2);

    var playlist1 = new Playlist { Nome = "Minhas Séries Favoritas", UsuarioId = usuario1.Id };
    var playlist2 = new Playlist { Nome = "Filmes para Assistir", UsuarioId = usuario1.Id };
    var playlist3 = new Playlist { Nome = "Top 2024", UsuarioId = usuario2.Id };
    
    playlistRepo.AddPlaylist(playlist1);
    playlistRepo.AddPlaylist(playlist2);
    playlistRepo.AddPlaylist(playlist3);
}

