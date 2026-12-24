# Gash's Compact Multiblocks

**Author:** Gasharaujo
**Versão:** 1.0.0
**Carregadores/versões suportadas:**
- NeoForge 1.21.1 (referência — código completo nesta branch/pasta)
- NeoForge 26.1.2 (MC 1.21.4+)
- NeoForge 26.3 (MC 1.21.5)
- Forge 1.20.1

## Estrutura
```
Gash's Compact Multiblocks/
├── common/                 # Logica compartilhada (config, simulacao, receitas/projecoes)
├── neoforge-1.21.1/        # Referencia completa (codigo, build.gradle, recursos)
├── forge-1.20.1/           # Adaptacao Forge 1.20.1 (build + codigo adaptado)
├── neoforge-26.1.2/        # Adaptacao NeoForge 26.1.2
├── neoforge-26.3/          # Adaptacao NeoForge 26.3
├── scripts/                # Powershell para testar nas instancias (mudo, segundo plano)
├── provas/                 # Prints e GIFs de testes
└── build.gradle / settings.gradle
```

## Funcionalidades
- **Compact Sandbox**: bloco com GUI de 3 abas (Principal 54 slots, Funcional por face itens/fluidos/energia FE 100k, Receitas grade 3x3 scrollavel).
- **Clique direito**: abre GUI. **Shift+clique direito**: entra na Sandbox (1 chunk construivel).
- **Simulacao**: botao Salvar simula a construcao na dimencao "Simulation" com bateria FE criativa (carrega 5s, depois contabiliza gasto), valida ate N receitas e calcula tempo medio.
- **Dimensoes**: Sandbox (client-side) e Simulation (emulacao de receitas).
- **Config data-driven**: blocos proibidos no Compact Sandbox, quantidade de simulacoes.
- **Integracao opcional**: JEI e EMI (sem versao maxima forcada).
- **Multiversao**: cada carregador/versao tem seu proprio `build.gradle` e fonte adaptada.

## Compilacao
1. Baixe o MDK correspondente de cada carregador/versao.
2. Copie os fontes deste repositorio para a pasta `src` de cada MDK.
3. Ajuste as versoes no `gradle.properties` e `build.gradle` de cada pasta.
4. Rode `./gradlew build` (ou `gradlew.bat build`) na pasta do carregador alvo.
   - NeoForge 1.21.1 / 26.x: Java 21
   - Forge 1.20.1: Java 17

## Testes nas instancias CurseForge
Use os scripts em `scripts/` para iniciar cada instancia mudo e em segundo plano via PowerShell/CMD, instalar o mod temporariamente e verificar o funcionamento. A instancia `LostLabs` eh usada apenas para verificacao na 26.3 (mod nao instalado permanentemente).

## Provas
Prints e GIFs dos testes ficam em `provas/`.

## Git / Release
Repositorio publico: https://github.com/gash-nemo/Gash's Compact Multiblocks
Releases sao criadas no GitHub após compilacao em cada versao compatível.
