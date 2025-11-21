using System.Threading.Tasks;

namespace PlaylistProject.Services
{
    public class MetricsResult { public int Views { get; set; } }

    public class MetricsService
    {
        public Task<MetricsResult> GetMetrics(int playlistId)
        {
            // Return default metrics; replace with real implementation as needed.
            return Task.FromResult(new MetricsResult { Views = 0 });
        }
    }
}
