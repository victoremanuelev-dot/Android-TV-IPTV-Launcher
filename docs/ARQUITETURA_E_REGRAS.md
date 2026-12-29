# Regras de Arquitetura e UI/UX — AndroidTV-IPTV-Launcher

## 1. Inspirações e Padrão Visual
- **Home (estilo NetFly):**
  - Carrossel de destaque no topo com pôster e trailer discreto em sobreposição plana.
  - Barra **"Continuar Assistindo"** logo abaixo (integrando Watch Next API + histórico interno).
  - Fileira horizontal compacta de **Meus Aplicativos** (Netflix, YouTube, Stremio, etc.) sem poluir a tela.
- **TV ao Vivo & EPG (Layout Dividido):**
  - **Esquerda:** Categorias filtráveis + lista de canais numerados.
  - **Direita (Fixo):** Player de vídeo sempre visível, nunca coberto por menus ou listas.
  - **Abaixo do Player:** Mini-EPG com o programa atual, próximos horários e sinopse.
- **Filmes, Séries e VOD:**
  - Navegação fluida com D-pad.
  - Filtros por gênero e integração modular estilo Stremio.

## 2. Regras de Ouro (Invioláveis)
- O player de vídeo e a área de sinopse **nunca** devem ser sobrepostos por menus laterais.
- Sobreposições (trailers do YouTube, controles rápidos) devem ser limpas, planas e discretas.
- Teclas coloridas do controle remoto (Vermelho, Verde, Amarelo, Azul) devem ser mapeáveis nas Configurações:
  - Vermelho: TV Guide / EPG
  - Verde: Áudio
  - Amarelo: Favorito
  - Azul: CC / Legendas
