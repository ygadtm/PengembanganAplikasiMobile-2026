from http.server import BaseHTTPRequestHandler, HTTPServer
import json

data = [
    {"id": 1, "judul": "Proyektor mati", "lokasi": "GKU 1 R101", "status": "Baru", "petugas": None, "catatan": None},
    {"id": 2, "judul": "AC tidak dingin", "lokasi": "Labtek 2 R202", "status": "Diproses", "petugas": "Pak Joko", "catatan": None},
    {"id": 3, "judul": "Keran bocor", "lokasi": "Gedung E R103", "status": "Selesai", "petugas": None, "catatan": "Sudah diperbaiki"},
]
next_id = 4

class H(BaseHTTPRequestHandler):
    def _send(self, code, body):
        b = json.dumps(body).encode()
        self.send_response(code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(b)))
        self.end_headers()
        self.wfile.write(b)

    def do_GET(self):
        if self.path == "/laporan":
            return self._send(200, data)
        if self.path.startswith("/laporan/"):
            sid = self.path.split("/")[-1]
            for d in data:
                if str(d["id"]) == sid:
                    return self._send(200, d)
            return self._send(404, {"message": "Not found"})
        self._send(404, {"message": "Not found"})

    def do_POST(self):
        global next_id, data
        if self.path == "/laporan":
            length = int(self.headers.get("Content-Length", 0))
            body = json.loads(self.rfile.read(length)) if length else {}
            item = {
                "id": next_id,
                "judul": body.get("judul", ""),
                "lokasi": body.get("lokasi", ""),
                "status": "Baru",
                "petugas": None,
                "catatan": None,
            }
            next_id += 1
            data.insert(0, item)
            return self._send(201, item)
        self._send(404, {"message": "Not found"})

    def log_message(self, *args):
        pass

if __name__ == "__main__":
    print("Mock server jalan di http://127.0.0.1:8080")
    HTTPServer(("127.0.0.1", 8080), H).serve_forever()
