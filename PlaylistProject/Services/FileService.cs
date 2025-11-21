using System.IO;
using System.Threading.Tasks;
using Microsoft.Maui.Storage;

namespace PlaylistProject.Services
{
    public class FileService
    {
        public async Task<string> SaveFileAsync(Stream stream, string fileName)
        {
            var dir = Path.Combine(FileSystem.AppDataDirectory, "uploads");
            Directory.CreateDirectory(dir);
            var path = Path.Combine(dir, fileName);
            using var fs = File.Create(path);
            await stream.CopyToAsync(fs);
            return path;
        }
    }
}
