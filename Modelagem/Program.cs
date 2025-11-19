using System;
using StreamingPIM.Modelagem.Models;

namespace StreamingPIM
{
    public class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Teste de usuário");

            Usuario u = new Usuario();
            u.Id = 1;
            u.Nome = "Ana";
            u.Email = "ana@gmail.com";

            Console.WriteLine($"ID: {u.Id}");
            Console.WriteLine($"Nome: {u.Nome}");
            Console.WriteLine($"Email: {u.Email}");
            Console.WriteLine($"Qtd playlists: {u.Playlists.Count}");
        }
    }
}

