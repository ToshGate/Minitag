## MiniTag v1.5 🛠️

### Correcção: duração errada em MP3 convertidos
Os MP3 criados pela conversão das versões **1.1 a 1.4** tinham o cabeçalho Xing/LAME (que guarda a duração) gravado fora do sítio, por causa de um defeito na biblioteca de codificação (jump3r 1.0.5). O áudio estava intacto, mas leitores baseados no **ExoPlayer/Media3** ignoravam esse cabeçalho e mostravam durações muito erradas em **MP3 VBR** — por exemplo **17:54 numa faixa de 2:57**. Em CBR o erro era de milissegundos.

- ✅ O cabeçalho passa a ser gravado no sítio certo.
- 🔍 Cada MP3 convertido é verificado no fim; se a estrutura não estiver correcta, a conversão avisa.

### MP3 já convertidos
Os ficheiros convertidos com versões anteriores não são corrigidos automaticamente. Pode:
- voltar a convertê-los a partir do original com a v1.5; ou
- repará-los sem recodificar, copiando o áudio para um ficheiro novo, por exemplo: `ffmpeg -i antigo.mp3 -map 0 -c copy -id3v2_version 3 reparado.mp3`

### Desenvolvimento com IA
🤖 Esta app foi desenvolvida com recurso a inteligência artificial (código com o Claude, da Anthropic; ícone com o Gemini, da Google). Foi testada num dispositivo real, mas pode conter erros — reporte-os em *Issues*.

### Instalação
Descarregue **`MiniTag-v1.5-release.apk`** abaixo. Requer Android 8.0 ou superior.

- **Tem a v1.4:** instala por cima, sem perder nada.
- **Tem a v1.3 ou anterior:** essas versões foram assinadas com outra chave, por isso o Android recusa a actualização. Desinstale primeiro a versão antiga e instale esta — isso apaga as preferências da app (última pasta aberta, pasta MP3, qualidade escolhida). Os seus ficheiros de música não são afectados.

Lista completa de alterações em [`CHANGELOG.md`](https://github.com/ToshGate/Minitag/blob/main/CHANGELOG.md). Licença MIT.
