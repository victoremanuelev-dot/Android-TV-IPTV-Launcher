# Anotações de API e Integrações

## 1. Fontes de Conteúdo (IPTV / VOD)
- **Xtream Codes API:**
  - Base URL: `http://<servidor>:<porta>/player_api.php?username=<user>&password=<pass>`
  - Ações principais:
    - `&action=get_live_categories` / `get_live_streams`
    - `&action=get_vod_categories` / `get_vod_streams`
    - `&action=get_series_categories` / `get_series`
    - `&action=get_short_epg&stream_id=<id>`
- **Listas M3U & XMLTV:**
  - Parser local salvo em cache via **Room DB** para carregamento instantâneo em TV Box.
  - Suporte a URLs externas e arquivos locais (nunca comitar `.m3u` no GitHub).

## 2. Watch Next API (Android TV)
- Permite exibir na Home do launcher o que foi assistido em aplicativos compatíveis (Netflix, Stremio, etc.) e no próprio player interno.
- Requer permissão `com.android.providers.tv.permission.READ_EPG_DATA` / `WRITE_EPG_DATA` ou `androidx.tvprovider:tvprovider`.

## 3. Enriquecimento por IA e Trailers
- Quando um filme/série não tiver sinopse ou capa na lista IPTV, consultar API de metadados/IA pelo título para preencher automaticamente.
- Botão **"Assistir Trailer"**: busca o vídeo no YouTube e reproduz em sobreposição plana dentro do próprio aplicativo (sem sair do launcher).

## 4. Stremio / Add-ons VOD
- Arquitetura modular preparada para abrir intents diretas para o Stremio ou consumir endpoints compatíveis com add-ons de catálogo.
