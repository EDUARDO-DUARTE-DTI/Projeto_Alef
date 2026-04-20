#!/bin/bash
echo "Criando fila simulation_queue..."
awslocal sqs create-queue \
--queue-name simulation_queue \
--region sa-east-1
echo "Fila criada com sucesso!"