#!/bin/bash

# Script Bash pour calculer 2% d’un solde

if [ -z "$1" ]; then
  echo "Usage : $0 <solde>"
  exit 1
fi

solde=$1

# Calcul de l'intérêt (2 %) — supporte les nombres entiers et décimaux
interet=$(echo "$solde * 0.02" | bc -l)

echo "L'intérêt est : $interet"
