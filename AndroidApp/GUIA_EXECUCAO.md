# Guia Rápido - Como Sincronizar e Executar o App

## Passo 1: Sincronizar o Gradle

### Opção 1: Pelo Menu
1. No Android Studio, vá em **File** → **Sync Project with Gradle Files**
   - Ou use o atalho: **Ctrl + Shift + O** (Windows/Linux) ou **Cmd + Shift + O** (Mac)

### Opção 2: Pela Barra de Notificações
1. Se aparecer uma notificação no topo do Android Studio dizendo "Gradle files have changed since last project sync"
2. Clique em **"Sync Now"**

### Opção 3: Pelo Terminal do Gradle
1. Clique em **View** → **Tool Windows** → **Terminal** (ou use o atalho Alt + F12)
2. Digite: `./gradlew build` (Linux/Mac) ou `gradlew.bat build` (Windows)

## Passo 2: Verificar se o Emulador está Rodando

1. No Android Studio, verifique se há um dispositivo na barra superior
2. Se não houver, clique no dropdown de dispositivos e selecione seu emulador
3. Se o emulador não estiver na lista, clique em **Device Manager** e inicie um emulador

## Passo 3: Executar o App

### Opção 1: Botão Run (Recomendado)
1. Clique no botão verde **▶ Run** na barra de ferramentas superior
   - Ou use o atalho: **Shift + F10** (Windows/Linux) ou **Ctrl + R** (Mac)

### Opção 2: Pelo Menu
1. Vá em **Run** → **Run 'app'**
   - Ou use o atalho: **Shift + F10**

### Opção 3: Botão Direito no Arquivo
1. Clique com o botão direito em `MainActivity.java`
2. Selecione **Run 'MainActivity'**

## Passo 4: Aguardar a Compilação

1. O Android Studio vai compilar o projeto (pode levar alguns minutos na primeira vez)
2. Você verá o progresso na barra inferior
3. Quando terminar, o app será instalado e executado no emulador automaticamente

## Verificações Importantes

### ✅ Antes de Executar:
- [ ] Emulador está rodando
- [ ] Gradle foi sincronizado (sem erros)
- [ ] API está rodando na porta 5000
- [ ] URL da API está configurada corretamente em `ApiClient.java`

### ⚠️ Se Der Erro:
1. **Erro de Gradle Sync**: 
   - Vá em **File** → **Invalidate Caches / Restart** → **Invalidate and Restart**
   
2. **Erro de Build**:
   - Verifique se todas as dependências foram baixadas
   - Tente: **Build** → **Clean Project**, depois **Build** → **Rebuild Project**

3. **App não conecta com a API**:
   - Verifique se a API está rodando
   - Confirme a URL em `ApiClient.java` (deve ser `http://10.0.2.2:5000/` para emulador)

## Dica Rápida

Se você já sincronizou antes e só quer executar novamente:
- Basta clicar no botão **▶ Run** (Shift + F10)
- O Gradle só precisa ser sincronizado quando há mudanças nos arquivos de configuração

