Caminho que usamos para iniciar o software.

1. java -version: Confirma a versão do Java (21.0.8).

2. curl -s "https://get.sdkman.io" | bash: Instala o gerenciador de ferramentas SDKMAN!.

3. source "/Users/igorfelipe/.sdkman/bin/sdkman-init.sh": Ativa o SDKMAN! no terminal atual.

4. sdk install maven: Instala o Maven (gerenciador de build).

5. cd "...": Navega para o diretório raiz do projeto (cadpessoas).

6. docker stop $(docker ps -aq): Interrompe todos os contêineres Docker em execução.

7. docker rm $(docker ps -aq): Remove todos os contêineres Docker parados.

8. docker run -it --rm --name myPostgresDb -p 5432:5432 -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=localdb -d postgres: Inicia o banco de dados PostgreSQL.

9. chmod +x mvnw: Dá permissão de execução ao script do Maven (mvnw).

10. ./mvnw clean package payara-micro:start: Compila e inicia o servidor Payara Micro.
