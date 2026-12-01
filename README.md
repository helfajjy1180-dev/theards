# TP 4 : Threads en Java

## 1. Présentation générale

Ce TP permet de découvrir la programmation concurrente en Java à travers plusieurs exercices pratiques.

L'objectif est d'apprendre à créer et lancer plusieurs threads, à comprendre leur fonctionnement et à synchroniser leur exécution lorsqu'ils utilisent une même ressource.

## 2. Exercice 1 : Introduction aux threads en Java

### Résumé
Dans cet exercice, j'ai appris à créer des threads avec la classe `Thread` et à observer leur exécution en parallèle.

J'ai utilisé les méthodes :
- `start()` : démarrer un thread.
- `setName()` et `getName()` : donner et récupérer le nom d'un thread.
- `yield()` : suggérer au système de donner la main à un autre thread.
- `sleep()` : mettre un thread en pause.
- `join()` : attendre la fin d'un threads

**: Exécution de deux threads**


<img width="307" height="244" alt="image" src="https://github.com/user-attachments/assets/56651a5a-5e91-4b27-b8ec-01315d1e7db0" />


On observe les messages `Main thread` et `Worker thread`. Leur ordre peut changer à chaque exécution.

**Capture 3 : Utilisation de yield() et sleep()**

Cette capture montre comment les méthodes `yield()` et `sleep()` influencent le déroulement des threads.

<img width="214" height="246" alt="image" src="https://github.com/user-attachments/assets/109d9eee-e1f9-4973-a315-3fa42813bf31" />

### Résumé
Dans cet exercice, j'ai appris à utiliser l'interface `Runnable` pour séparer une tâche de son thread.

J'ai créé la classe `AlphabetRunnable` pour afficher les lettres de A à Z, puis j'ai lancé deux threads nommés `Alpha1` et `Alpha2`.

J'ai également transformé la classe `TwoThread` en `TwoTask`, qui implémente `Runnable`.

** : Classe TestAlphabetRunnable**

Cette capture présente la création et le lancement de deux threads pour afficher l'alphabet en parallèle.

<img width="600" height="50" alt="image" src="https://github.com/user-attachments/assets/357e775f-12b2-4cdd-8352-21c90602f194" />


**Capture 4 : Classe TwoTask**

Cette capture montre la transformation de `TwoThread` en une tâche qui implémente `Runnable`.

**Capture 5 : Classe TestTwoTask**

Cette capture montre comment lancer deux threads avec des messages différents en utilisant `new Thread()`.


<img width="147" height="133" alt="image" src="https://github.com/user-attachments/assets/db506a2c-1ad2-4bf1-ba20-8694ee6c44f5" />

## 4. Exercice 3 : Accès concurrent à un compte bancaire
Dans cet exercice, j'ai étudié les problèmes qui peuvent apparaître lorsque plusieurs threads accèdent au même compte bancaire.

La méthode `operationNulle()` ajoute puis retire le même montant. Normalement, le solde doit rester égal à zéro.

Sans synchronisation, plusieurs threads peuvent modifier le solde en même temps et provoquer une condition de course.

Pour résoudre ce problème, j'ai utilisé le mot-clé `synchronized` afin de protéger les méthodes qui accèdent au solde.

* : Classe Compte sans synchronized**

Cette capture présente les méthodes `ajouter()`, `retirer()` et `operationNulle()` avant la synchronisation.

<img width="304" height="240" alt="image" src="https://github.com/user-attachments/assets/8c3faf9b-4938-440d-92f1-0d1bb10ef0e9" />

On observe qu'un solde différent de zéro peut apparaître à cause des accès concurrents.

**Capture 4 : Résultat après synchronisation**

Après la correction, le solde reste égal à zéro. Le programme continue sans détecter d'erreur.

## 5. Exercice 4 : Communication inter-thread avec wait() et notify()

Dans cet exercice, j'ai étudié la communication entre deux threads à travers un compte bancaire.

Le client possède initialement 10 000. Lorsqu'il demande un retrait de 15 000, le solde est insuffisant. Le thread de retrait attend avec `wait()`.

Un autre thread effectue un dépôt de 10 000, puis appelle `notify()` pour réveiller le thread en attente.

Le retrait peut alors être effectué et le solde final devient 5 000.

**: Classe Test**

Cette capture montre la création de deux threads : un pour le retrait et un pour le dépôt.
<img width="208" height="63" alt="image" src="https://github.com/user-attachments/assets/4e04cfdc-39b0-4253-a6f4-9f96381335e8" />

## 6. Exercice 5 : Synchronisation de Threads – Gare, Train et Passagers

Dans cet exercice, j'ai simulé le fonctionnement d'une gare.

Les passagers attendent l'arrivée du train. Lorsqu'un train arrive, il annonce le nombre de places disponibles et réveille les passagers avec `notifyAll()`.

Les passagers embarquent dans la limite de la capacité du train. Après un certain temps, le train repart.

J'ai utilisé `synchronized`, `wait()` et `notifyAll()` pour gérer la synchronisation entre les threads.

** Résultat de l'exécution**

On observe les passagers qui attendent, l'arrivée du train et l'embarquement de trois passagers au maximum.

<img width="270" height="129" alt="image" src="https://github.com/user-attachments/assets/a719d885-6a88-406a-8a32-30650b4a2260" />

## 7. Exercice 6 : Synchronisation avec wait() et notifyAll() – Parking à capacité limitée

Dans cet exercice, j'ai simulé un parking contenant quatre places.

Chaque voiture est représentée par un thread. Lorsqu'une voiture arrive, elle vérifie si une place est disponible.

Si le parking est plein, la voiture attend avec `wait()`. Lorsqu'une autre voiture quitte le parking, une place est libérée et `notifyAll()` réveille les voitures en attente.

La boucle `while` permet de vérifier à nouveau la disponibilité d'une place avant l'entrée.


<img width="301" height="229" alt="image" src="https://github.com/user-attachments/assets/25e4bb39-7fcf-4230-b4a4-664b118549bf" />
