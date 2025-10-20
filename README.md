# Projeto CadPessoas - Refatoração e Melhorias

Olá! Este é o projeto CadPessoas, que passou por algumas refatorações e melhorias para se tornar mais robusto e fácil de manter. Aqui você encontrará o código-fonte e as instruções para rodar a aplicação no seu Macbook.

## Como Rodar o Projeto no Macbook (Passo a Passo para Iniciantes)

**Igor:** "Paolla, precisamos deixar bem claro como rodar isso no Macbook, né? Tipo, para alguém que nunca fez isso antes."

**Paolla:** "Com certeza, Igor! Vamos simplificar ao máximo, como se estivéssemos ensinando para nós mesmos lá no começo."

### Pré-requisitos

Antes de começar, você precisa ter algumas coisas instaladas no seu Macbook. Não se preocupe, vamos te guiar!

1.  **Java Development Kit (JDK) 11:** O Java é a linguagem que usamos. Precisamos da versão 11.
    *   **Como verificar:** Abra o Terminal (você encontra no Launchpad, em `Outros`, ou pesquisando por "Terminal") e digite:
        ```bash
        java -version
        ```
    *   Se aparecer algo como `openjdk version "11.x.x"` (onde `x` são números), você já tem! Se não, ou se for uma versão diferente, você precisará instalar. A forma mais fácil é usando o Homebrew (veja o próximo passo).

2.  **Homebrew (Gerenciador de Pacotes para macOS):** Facilita a instalação de programas no Mac.
    *   **Como verificar:** No Terminal, digite:
        ```bash
        brew --version
        ```
    *   Se não estiver instalado, você pode instalá-lo com este comando (copie e cole no Terminal e pressione Enter):
        ```bash
        /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
        ```
        Siga as instruções na tela. Pode ser que peça sua senha de administrador.

3.  **Instalar/Atualizar JDK 11 com Homebrew (se necessário):**
    *   No Terminal, digite:
        ```bash
        brew install openjdk@11
        ```
    *   Após a instalação, o Homebrew vai te dar algumas instruções para configurar o Java. Geralmente, é preciso adicionar uma linha ao seu arquivo de perfil (como `.zshrc` ou `.bash_profile`). Siga as instruções que aparecem no Terminal para que o Java 11 seja o padrão.

4.  **Maven:** É uma ferramenta que ajuda a gerenciar o projeto Java, baixando as bibliotecas que precisamos e compilando o código.
    *   **Como verificar:** No Terminal, digite:
        ```bash
        mvn --version
        ```
    *   Se não estiver instalado, use o Homebrew:
        ```bash
        brew install maven
        ```

5.  **Docker (Opcional, para o Banco de Dados PostgreSQL):** Usaremos o Docker para rodar o banco de dados de forma simples, sem precisar instalar ele diretamente no seu Mac.
    *   **Como instalar:** Baixe e instale o Docker Desktop para Mac do site oficial: [https://docs.docker.com/desktop/install/mac-install/](https://docs.docker.com/desktop/install/mac-install/)
    *   Após instalar, abra o Docker Desktop e certifique-se de que ele está rodando (o ícone da baleia na barra de menus deve estar ativo).

### Rodando o Banco de Dados (PostgreSQL com Docker)

**Igor:** "Beleza, Paolla, agora que temos tudo, como a gente faz para o banco de dados funcionar?"

**Paolla:** "É fácil, Igor! Com o Docker, a gente só precisa de um comando."

1.  Abra o Terminal.
2.  Certifique-se de que o Docker Desktop está rodando.
3.  Execute o seguinte comando para iniciar um banco de dados PostgreSQL:
    ```bash
    docker run -it --rm --name myPostgresDb -p 5432:5432 -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=localdb -d postgres
    ```
    *   **Explicação do comando:**
        *   `docker run`: Inicia um novo container Docker.
        *   `-it`: Permite interação e mantém o terminal aberto.
        *   `--rm`: Remove o container automaticamente quando ele para.
        *   `--name myPostgresDb`: Dá um nome fácil para o nosso banco de dados.
        *   `-p 5432:5432`: Conecta a porta 5432 do seu Mac com a porta 5432 do container (onde o PostgreSQL está rodando).
        *   `-e POSTGRES_USER=postgres`: Define o usuário do banco de dados como `postgres`.
        *   `-e POSTGRES_PASSWORD=postgres`: Define a senha do banco de dados como `postgres`.
        *   `-e POSTGRES_DB=localdb`: Cria um banco de dados chamado `localdb`.
        *   `-d postgres`: Usa a imagem oficial do PostgreSQL e roda em segundo plano.

### Rodando a Aplicação CadPessoas

**Igor:** "E agora, a parte do nosso código!"

**Paolla:** "Isso mesmo!"

1.  **Navegue até a pasta do projeto:** No Terminal, use o comando `cd` (change directory) para ir até a pasta onde você descompactou o projeto `CadPessoas`.
    *   Exemplo (se você descompactou em `Downloads`):
        ```bash
        cd ~/Downloads/CadPessoas/CadPessoas
        ```

2.  **Verifique as permissões do `mvnw`:** O `mvnw` é um script que roda o Maven sem que você precise instalá-lo globalmente. Ele precisa ter permissão de execução.
    ```bash
    chmod +x mvnw
    ```

3.  **Compile e execute o projeto:** Agora, você pode rodar a aplicação com o seguinte comando:
    ```bash
    ./mvnw clean package payara-micro:start
    ```
    *   Este comando vai limpar o projeto, compilar o código e iniciar a aplicação usando o Payara Micro (um servidor de aplicação leve).

4.  **Acesse a aplicação:** Depois que o comando terminar e você vir mensagens indicando que o servidor iniciou (pode demorar um pouco na primeira vez), abra seu navegador (Safari, Chrome, Firefox) e acesse:
    [http://localhost:8080/](http://localhost:8080/)

    *   Você verá a tela de cadastro de pessoas com as nossas melhorias!

### Parando o Projeto e o Banco de Dados

*   Para parar a aplicação (o comando `./mvnw clean package payara-micro:start`), volte ao Terminal onde ela está rodando e pressione `Ctrl + C`.
*   Para parar e remover o container do PostgreSQL, no Terminal, digite:
    ```bash
    docker stop myPostgresDb
    ```

## Refatorações Realizadas

Para mais detalhes sobre as refatorações e as mudanças que fizemos no código, consulte o arquivo `documentacao_refatoracao.pdf`.

Esperamos que este guia ajude vocês a entenderem e rodarem o projeto! Qualquer dúvida, é só chamar!

**Igor e Paolla**
