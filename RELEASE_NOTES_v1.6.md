## MiniTag v1.6 🎼

### Género na lista de músicas
Deixa de ser preciso abrir música a música para ver o género: aparece agora na lista, **à direita do artista**.

- Se a linha não chegar para os dois, é o nome do artista que encolhe — o género fica sempre visível.
- Músicas sem género não mostram nada.

### Copiar faixas com perdas sem as converter
Converter para MP3 uma faixa que já é MP3, AAC ou Ogg só lhe tira qualidade. Agora, no diálogo de conversão, pode escolher o que fazer a essas faixas:

- 📋 **Copiar sem converter** — vão para a pasta MP3 tal como estão (mesmo formato, mesma qualidade, mesmas tags), com o mesmo caminho de pastas das convertidas.
- 🔄 **Converter para MP3** — o comportamento anterior.

A escolha fica memorizada. Com a cópia, os ficheiros WMA (que o Android não consegue converter) também passam a ir para a pasta de saída em vez de serem ignorados.

### Outras melhorias
- Linha subtil a separar as músicas na lista, para ser mais fácil distinguir onde acaba cada uma.

### Desenvolvimento com IA
🤖 Esta app foi desenvolvida com recurso a inteligência artificial (código com o Claude, da Anthropic; ícone com o Gemini, da Google). Foi testada num dispositivo real, mas pode conter erros — reporte-os em *Issues*.

### Instalação
Descarregue **`MiniTag-v1.6-release.apk`** abaixo. Requer Android 8.0 ou superior.

- **Tem a v1.4 ou a v1.5:** instala por cima, sem perder nada.
- **Tem a v1.3 ou anterior:** essas versões foram assinadas com outra chave, por isso o Android recusa a actualização. Desinstale primeiro a versão antiga e instale esta — isso apaga as preferências da app (última pasta aberta, pasta MP3, qualidade escolhida). Os seus ficheiros de música não são afectados.

Esta versão inclui também a correcção da v1.5: os MP3 convertidos passam a ter a duração certa em leitores baseados no ExoPlayer/Media3 (ver [`RELEASE_NOTES_v1.5.md`](RELEASE_NOTES_v1.5.md)).

Lista completa de alterações em [`CHANGELOG.md`](https://github.com/ToshGate/Minitag/blob/main/CHANGELOG.md). Licença MIT.
