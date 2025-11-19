using Microsoft.AspNetCore.Mvc;
using StreamingPIM.Modelagem.Models;
using StreamingPIM.Modelagem.Repositories;
using BCrypt.Net;

namespace StreamingPIM.Modelagem.Controllers;

[ApiController]
[Route("api/[controller]")]
public class AuthController : ControllerBase
{
    private readonly IUsuarioRepository _repository;

    public AuthController(IUsuarioRepository repository)
    {
        _repository = repository;
    }

    [HttpPost("register")]
    public ActionResult<AuthResponse> Register([FromBody] RegisterRequest request)
    {
        if (string.IsNullOrWhiteSpace(request.Nome) || 
            string.IsNullOrWhiteSpace(request.Email) || 
            string.IsNullOrWhiteSpace(request.Senha))
        {
            return BadRequest(new AuthResponse
            {
                Sucesso = false,
                Mensagem = "Nome, email e senha são obrigatórios."
            });
        }

        var usuarioExistente = _repository.GetUsuarioByEmail(request.Email);
        if (usuarioExistente != null)
        {
            return BadRequest(new AuthResponse
            {
                Sucesso = false,
                Mensagem = "Este email já está cadastrado."
            });
        }

        var novoUsuario = new Usuario
        {
            Nome = request.Nome,
            Email = request.Email,
            Senha = BCrypt.Net.BCrypt.HashPassword(request.Senha)
        };

        _repository.AddUsuario(novoUsuario);

        var usuarioResponse = new Usuario
        {
            Id = novoUsuario.Id,
            Nome = novoUsuario.Nome,
            Email = novoUsuario.Email,
            Playlists = new List<Playlist>()
        };

        return Ok(new AuthResponse
        {
            Sucesso = true,
            Mensagem = "Usuário cadastrado com sucesso!",
            Usuario = usuarioResponse
        });
    }

    [HttpPost("login")]
    public ActionResult<AuthResponse> Login([FromBody] LoginRequest request)
    {
        if (string.IsNullOrWhiteSpace(request.Email) || 
            string.IsNullOrWhiteSpace(request.Senha))
        {
            return BadRequest(new AuthResponse
            {
                Sucesso = false,
                Mensagem = "Email e senha são obrigatórios."
            });
        }

        var usuario = _repository.GetUsuarioByEmail(request.Email);
        if (usuario == null)
        {
            return Unauthorized(new AuthResponse
            {
                Sucesso = false,
                Mensagem = "Email ou senha inválidos."
            });
        }

        if (string.IsNullOrEmpty(usuario.Senha))
        {
            return Unauthorized(new AuthResponse
            {
                Sucesso = false,
                Mensagem = "Email ou senha inválidos."
            });
        }

        try
        {
            if (!BCrypt.Net.BCrypt.Verify(request.Senha, usuario.Senha))
            {
                return Unauthorized(new AuthResponse
                {
                    Sucesso = false,
                    Mensagem = "Email ou senha inválidos."
                });
            }
        }
        catch (Exception ex)
        {
            return Unauthorized(new AuthResponse
            {
                Sucesso = false,
                Mensagem = "Email ou senha inválidos."
            });
        }

        var usuarioResponse = new Usuario
        {
            Id = usuario.Id,
            Nome = usuario.Nome,
            Email = usuario.Email,
            Playlists = usuario.Playlists ?? new List<Playlist>()
        };

        return Ok(new AuthResponse
        {
            Sucesso = true,
            Mensagem = "Login realizado com sucesso!",
            Usuario = usuarioResponse,
            Token = $"user_{usuario.Id}_{DateTime.UtcNow:yyyyMMddHHmmss}"
        });
    }
}

