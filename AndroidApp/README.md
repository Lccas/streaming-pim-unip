# StreamingPIM Android App

Aplicativo Android em Java para consumo da API StreamingPIM.

## Funcionalidades

- **Navegação**: Navegação por abas usando Bottom Navigation
- **Consumo de Conteúdo**: Visualização de conteúdos, playlists e criadores
- **Interação Social**: Criação de playlists e gerenciamento de conteúdo

## Estrutura do Projeto

- `models/`: Modelos de dados (POJOs)
- `api/`: Serviços de API usando Retrofit
- `fragments/`: Fragments para cada tela
- `adapters/`: Adapters para RecyclerViews
- `utils/`: Utilitários e configurações

## Configuração

1. **URL da API**: Por padrão, o app está configurado para usar `http://10.0.2.2:5000/` (emulador Android).
   - Para emulador: `http://10.0.2.2:5000/`
   - Para dispositivo físico: Altere em `ApiClient.java` para `http://SEU_IP_LOCAL:5000/`

2. **Build**: O projeto usa Gradle. Abra no Android Studio e sincronize.

## Dependências Principais

- Retrofit 2.9.0 - Para chamadas HTTP
- Gson 2.10.1 - Para parsing JSON
- Navigation Component 2.7.6 - Para navegação
- Material Components - Para UI moderna

## Como Usar

1. Certifique-se de que a API está rodando
2. Configure a URL da API se necessário
3. Compile e execute o app
4. Navegue pelas abas para ver conteúdos, playlists, criadores e perfil

