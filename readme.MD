# Prova de conceitos de estudos de cache

## Subindo o projeto

Rode o comando do docker

```bash
docker compose up --build
```
Faça as requests que deseja com o arquivo: [requests.http](../request.http)

## Verificando se estão mesmo no redis

Use o comando:

```bash
docker exec -it redis redis-cli
```
Esse comando vai abrir o terminal no container do redis.
![alt text](image.png)

para ver os caches no redis utilize o comando:

![alt text](image-1.png)

## Finalizar o projeto
Para derrubar os container use o comando:

```bash
docker compose down
```