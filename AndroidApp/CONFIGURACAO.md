# Guia de Configuração - StreamingPIM Android

## Pré-requisitos

1. Android Studio (versão mais recente recomendada)
2. JDK 8 ou superior
3. API StreamingPIM rodando

## Configuração da URL da API

### Para Emulador Android
A URL padrão já está configurada para o emulador: `http://10.0.2.2:5000/`

### Para Dispositivo Físico
1. Abra o arquivo `app/src/main/java/com/streamingpim/android/api/ApiClient.java`
2. Altere a constante `BASE_URL` para o IP da sua máquina:
   ```java
   private static final String BASE_URL = "http://192.168.x.x:5000/";
   ```
3. Substitua `192.168.x.x` pelo IP local da sua máquina (use `ipconfig` no Windows ou `ifconfig` no Linux/Mac)

## Como Executar

1. Abra o projeto no Android Studio
2. Aguarde a sincronização do Gradle
3. Conecte um dispositivo ou inicie um emulador
4. Execute o app (Shift+F10 ou botão Run)

## Estrutura de Navegação

O app possui 4 abas principais:
- **Conteúdos**: Lista todos os conteúdos disponíveis
- **Playlists**: Gerencia suas playlists (com botão FAB para criar novas)
- **Criadores**: Lista todos os criadores
- **Perfil**: Visualiza informações do usuário

## Funcionalidades Implementadas

✅ Navegação por abas (Bottom Navigation)
✅ Listagem de conteúdos
✅ Listagem de playlists
✅ Criação de playlists
✅ Listagem de criadores
✅ Visualização de perfil do usuário
✅ Integração completa com a API REST

## Notas Importantes

- O app está configurado para permitir tráfego HTTP não criptografado (necessário para desenvolvimento local)
- Certifique-se de que a API está acessível na URL configurada
- O ID do usuário atual está hardcoded como `1` - você pode modificar isso para implementar autenticação

