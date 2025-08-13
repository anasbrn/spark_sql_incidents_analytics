# AnalyseIncidents - Application Spark Java

## 📌 Description
Cette application Spark a été développée pour une entreprise industrielle afin de **traiter et analyser les incidents** de chaque service à partir d’un fichier CSV.  
Le but est de fournir des statistiques utiles pour comprendre la répartition et l’évolution des incidents.

## 📂 Format des données
Le fichier CSV contenant les incidents doit avoir le format suivant :

- Id : Identifiant unique de l’incident

- titre : Titre court de l’incident

- description : Description détaillée

- service : Nom du service concerné

- date : Date de l’incident (format YYYY-MM-DD)

## 🎯 Objectifs

1. Afficher le nombre d’incidents par service.

2. Afficher les deux années ayant enregistré le plus d’incidents.

## 🚀 Technologies utilisées

- Java (JDK 8+)

- Apache Spark (version 3+)

- Maven ou Gradle pour la gestion de projet