# TP1-HafsaZayem

## Description
Ce TP a pour objectif de se familiariser avec les commandes de base de Git.
Réalisé dans le cadre du module DevOps & Automation.
Université Abdelmalek Essaâdi — Faculté Polydisciplinaire Larache — 2025/2026

---

## 2. Création et initialisation du dépôt

J'ai créé un dossier `TP1-HafsaZayem` (OLD NAME : TP1-GIT , I CHANGED IT LATER)  et un fichier `LogScreen.java`.
Ensuite j'ai initialisé le dépôt Git avec la commande `git init`.
La commande `git status` confirme que le dépôt est bien initialisé.

<img width="944" height="450" alt="image" src="https://github.com/user-attachments/assets/88c36f87-e322-43fa-8773-b563c855fddb" />
<img width="870" height="416" alt="image" src="https://github.com/user-attachments/assets/d56efbf3-f022-4d0c-86af-5fe660cd4e77" />


---

## 3. Suivre un fichier

J'ai utilisé la commande `git add LogScreen.java` pour que Git 
commence à suivre ce fichier (état **tracked**).
Ensuite j'ai créé un deuxième fichier `User.java`.
La commande `git status` montre les deux fichiers.

<img width="872" height="221" alt="image" src="https://github.com/user-attachments/assets/044eb6fd-284a-43ce-8e52-a721bdb442f0" />
<img width="874" height="745" alt="image" src="https://github.com/user-attachments/assets/427a4dd9-15d6-41f1-800e-5922d256b97e" />
<img width="872" height="322" alt="image" src="https://github.com/user-attachments/assets/233839fa-a7fa-433b-927b-5d8c15ac8af2" />

---

## 4. Premier commit

J'ai configuré mon profil Git avec mon nom et email :
```bash
git config --global user.name "Hafsa Zayem"
git config --global user.email "zayem.hafsa@gmail.com"
```
Ensuite j'ai effectué mes premiers commits :
- `myfirst commit` — ajout de LogScreen.java
- `add Uder.java class` — ajout de User.java

La commande `git log` affiche l'historique des commits.

J'ai créé un fichier `credentials` contenant un faux login et mot de passe.
Ensuite je l'ai supprimé du suivi Git avec `git rm credentials`.

<img width="870" height="174" alt="image" src="https://github.com/user-attachments/assets/9d2fa3b9-7da7-469b-b7f0-e0b9f9623ae5" />
<img width="855" height="182" alt="image" src="https://github.com/user-attachments/assets/cba35741-ef30-4687-8c20-a15f6445ad5c" />
<img width="859" height="367" alt="image" src="https://github.com/user-attachments/assets/ad39cf1e-fa71-4479-97b2-4134e0f320d5" />
<img width="926" height="635" alt="image" src="https://github.com/user-attachments/assets/d16f5169-067b-428c-a506-41dbc1148657" />
<img width="926" height="570" alt="image" src="https://github.com/user-attachments/assets/7389d00a-cef2-42cb-9451-510ec0231c15" />
<img width="923" height="491" alt="image" src="https://github.com/user-attachments/assets/58bb8c8c-4b1c-49bd-a18f-d9e7df27393a" />

---

## 5. Ignorer un fichier


J'ai créé un fichier `.gitignore` contenant le nom `credentials`
pour éviter de l'ajouter accidentellement dans le futur.

Après avoir recréé le fichier `credentials`, la commande `git status` 
confirme qu'il est bien ignoré par Git.

<img width="923" height="265" alt="image" src="https://github.com/user-attachments/assets/5974ffd3-b907-43b2-a795-69db9da4fb15" />
<img width="915" height="516" alt="image" src="https://github.com/user-attachments/assets/c6691f8a-ae4d-40e9-9507-aa8b97749b47" />
<img width="933" height="399" alt="image" src="https://github.com/user-attachments/assets/6adb3105-3a81-4d91-b9b4-a180231ade03" />
Le fichier credentials est not visible par ce que il est dans le fichier cacher .gitignore

---

## 6. Pousser le code vers un dépôt distant

J'ai créé un repository public sur GitHub nommé `TP1-HafsaZayem`.
Ensuite j'ai lié mon dépôt local au dépôt distant et poussé mon code :
```bash
git remote add origin https://github.com/Hafsa-Zayem/TP1-HafsaZayem.git
git push -u origin master
```

<img width="921" height="462" alt="image" src="https://github.com/user-attachments/assets/2d26ac96-1df3-42d7-baf2-73a3365286ef" />
<img width="926" height="423" alt="image" src="https://github.com/user-attachments/assets/bac34497-d2a4-4832-8dd8-394a3ec3878d" />
<img width="921" height="448" alt="image" src="https://github.com/user-attachments/assets/ba96c375-9e77-43c9-ade5-089844a2671b" />

---

## 7. Branche dev et Pull Request

J'ai créé une nouvelle branche `dev` avec la commande :
```bash
git checkout -b dev
```
J'ai ajouté deux nouveaux fichiers sur cette branche :
- `Dash.java` — commit : *"Add Dash class on dev"*
- `Main.java` — commit : *"Add class on dev"*

Ensuite j'ai poussé la branche `dev` vers GitHub :
```bash
git push -u origin dev
```
Et j'ai créé une **Pull Request** pour merger `dev` dans `master`.
Le merge a été effectué avec succès.

<img width="921" height="672" alt="image" src="https://github.com/user-attachments/assets/c3831767-d452-49a3-8123-0cebf67a669f" />
<img width="902" height="714" alt="image" src="https://github.com/user-attachments/assets/be17333c-6a94-458c-b421-5386ff536a1d" />
<img width="822" height="475" alt="image" src="https://github.com/user-attachments/assets/b769a2aa-9a49-4480-81eb-7db8af8b06ab" />
<img width="885" height="472" alt="image" src="https://github.com/user-attachments/assets/cb4f2df0-3966-4c54-b22a-0d909edec107" />
<img width="766" height="790" alt="image" src="https://github.com/user-attachments/assets/d2a9aa37-8fa9-4f96-b093-e4855f6f7acd" />


---

## Auteure
**Hafsa Zayem**  
zayem.hafsa@gmail.com  
Université Abdelmalek Essaâdi — 2025/2026
