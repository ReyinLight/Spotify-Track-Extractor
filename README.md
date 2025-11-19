# 🎵 Spotify Track Extractor

Extractor de información de *álbumes, **canciones* y *búsquedas* usando la API de Spotify.  
Construido en *Java puro, sin Maven, sin frameworks, estructurado por módulos limpios y usando **OAuth 2.0 (Client Credentials)*.

---

## 🚀 Características

- Autenticación automática contra Spotify
- Búsqueda de artistas, álbumes y tracks
- Extracción de:
    - Lista de álbumes por artista
    - Tracks por álbum
    - Metadatos completos (id, name, track_number, duration, etc.)
- Mapeo de JSON con *Jackson Databind*
- Código organizado por módulos:
    - api/ – llamadas a Spotify
    - auth/ – autorización
    - models/ – POJOs para mapear JSON

---

## 📦 Requisitos

- *Java 17+*
- Dependencias Jackson (almacenadas localmente en jars/, ignoradas por Git)
- Cuenta de desarrollador Spotify
- Client ID y Client Secret válidos

---

## 🔐 Configuración – config.properties

Crea este archivo (NO se sube al repo):

src/config.properties

Contenido:

client_id=TU_CLIENT_ID client_secret=TU_CLIENT_SECRET

> ⚠ **Nunca subas este archivo a GitHub. Ya está ignorado en .gitignore.**

---

## 🧪 Cómo ejecutar el proyecto

### 🔹 Desde IntelliJ
1. Abre el proyecto.
2. Busca el archivo Main:

com.spotify.extractor.Main

3. Click derecho → *Run 'Main'*.

### 🔹 Desde terminal (cuando tengas el .jar ejecutable)
```bash
java -jar spotify-extractor.jar


---

🗂 Estructura del proyecto

src/
 └── com.spotify.extractor
      ├── api
      │    ├── SpotifyAlbums.java
      │    ├── SpotifyTracks.java
      │    ├── SpotifySearch.java
      │    └── Config.java
      ├── auth
      │    └── SpotifyAuth.java
      ├── models
      │    ├── Album.java
      │    ├── Track.java
      │    └── Responses...
      └── Main.java


---

📄 To-Do (Roadmap)

[ ] Generar .jar ejecutable con MANIFEST.MF

[ ] Añadir parámetros vía CLI (ej: --artist "Artista")

[ ] Exportar resultados a JSON/CSV

[ ] Soporte para playlists

[ ] Crear release v1.0.0



---

🏆 Autor

ReyinLight — 2025
Proyecto personal para extraer datos de Spotify y mejorar habilidades avanzadas de Java.
