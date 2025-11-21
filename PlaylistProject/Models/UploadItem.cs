using System;

namespace PlaylistProject.Models
{
    public class UploadItem
    {
        public int Id { get; set; }
        public string? FileName { get; set; }
        public DateTime UploadedAt { get; set; }
    }
}
