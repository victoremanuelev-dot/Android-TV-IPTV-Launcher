# AndroidTV-IPTV-Launcher

Launcher personalizado para Android TV Box (Leanback `CATEGORY_HOME`) combinando:
- Carrossel de destaque na Home (estilo NetFly)
- Barra "Continuar Assistindo" (Watch Next API + histórico interno)
- Fileira discreta de Meus Aplicativos
- TV ao Vivo & EPG em layout dividido (lista numerada/categorias à esquerda + player fixo à direita + mini-EPG abaixo)
- Suporte a Xtream Codes API, M3U/XMLTV e add-ons VOD (estilo Stremio)
- Enriquecimento de metadados por IA e trailers do YouTube em sobreposição plana
- Mapeamento configurável dos botões coloridos do controle remoto

## Estrutura do Repositório
- `app/` — Código-fonte base do aplicativo Android TV (Manifest, build.gradle.kts, MainActivity.kt)
- `docs/` — Regras de arquitetura, UI/UX e anotações de API (Xtream Codes, M3U/XMLTV, Watch Next, IA)
- `.github/workflows/build.yml` — Pipeline de compilação automática do APK via GitHub Actions

## Fluxo de Branches (Git)
- Nunca faça push direto na branch `main`.
- Crie branches por funcionalidade (ex.: `feat/home-carrossel`, `feat/epg-layout`, `feat/controle-remoto`).
- Faça merge na `main` somente após o check verde do GitHub Actions.
