# Nosso Encontro — projeto Android inicial

Este é um **projeto-fonte Android**, não um APK pronto.

## O que já está preparado
- Aplicativo Android com nome Nosso Encontro.
- Campo para escolher o nome da sala.
- Integração inicial com Jitsi Meet Android SDK 13.4.0.
- Botão para abrir o site já publicado: https://aquamarine-amii-37.tiiny.site/
- Workflow GitHub Actions para gerar um APK de teste (debug).

## Requisitos e limites importantes
- Android 7.0 (API 24) ou superior.
- A chamada usa `meet.jit.si`, serviço público. Não há garantia de 20 participantes, 24 horas contínuas, disponibilidade ou múltiplas transmissões de tela simultâneas.
- O SDK inclui recursos de reunião do Jitsi, mas perfil/foto própria compartilhada, chat personalizado e comportamento específico ao bloquear a tela ainda precisam ser implementados e testados.
- O Android pode restringir câmera e microfone em segundo plano conforme versão, fabricante e permissões. Este projeto inicial não declara suporte garantido a chamada com tela bloqueada.
- O site existente é mantido como atalho; o app ainda não substitui o conteúdo nem altera a hospedagem.

## Como gerar o APK pelo GitHub
1. Crie um repositório GitHub vazio.
2. Envie todos os arquivos desta pasta para a raiz do repositório.
3. Abra a aba **Actions** e execute **Build Android APK** (ou aguarde o build após enviar para `main`).
4. Quando terminar, abra a execução e baixe o artefato `Nosso-Encontro-debug`.
5. Extraia o ZIP do artefato e instale `app-debug.apk` no Android, permitindo instalação dessa origem.

## Observação técnica
A versão do Jitsi SDK está fixada em 13.4.0. A documentação oficial exige Android 7.0+ e recomenda fixar uma versão específica do SDK.
