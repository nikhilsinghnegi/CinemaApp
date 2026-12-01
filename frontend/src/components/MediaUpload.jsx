
import { useState } from "react";
import axios from "axios";

const API = "http://localhost:8080";

export default function MediaUpload() {
  const [file, setFile] = useState(null);
  const [title, setTitle] = useState("");
  const [status, setStatus] = useState("");

  async function upload() {
    if (!file) return;

    try {
      setStatus("Initializing upload...");

      const type = file.type.startsWith("video/")
        ? "VIDEO"
        : "AUDIO";

      const { data } = await axios.post(
        `${API}/api/media/uploads`,
        {
          title: title || file.name,
          type,
          fileName: file.name,
          contentType: file.type
        }
      );

      setStatus("Uploading to MinIO...");

      await axios.put(data.url, file, {
        headers: {
          "Content-Type": file.type
        }
      });

      await axios.post(
        `${API}/api/media/uploads/${data.id}/complete`
      );

      setStatus("Uploaded! Processing queued.");
    } catch (error) {
      console.error(error);
      setStatus("Upload failed");
    }
  }

  return (
    <div>
      <h2>Upload Media</h2>

      <input
        placeholder="Title"
        value={title}
        onChange={e => setTitle(e.target.value)}
      />

      <input
        type="file"
        accept="audio/*,video/*"
        onChange={e => setFile(e.target.files[0])}
      />

      <button onClick={upload}>
        Upload
      </button>

      <p>{status}</p>
    </div>
  );
}
