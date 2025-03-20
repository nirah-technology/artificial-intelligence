```mermaid
graph TD
    R1["R1: Connexion ?"]
    R2["R2: VérifierIdentifiants"]
    R5["R5: VérifierIdentifiants ?"]
    R6["R6: DébloquerCompte"]
    R8["R8: Connexion=VérifierConnexionInternet ?"]
    R9["R9: VérifierConnexionInternet"]
    R12["R12: Connexion=MettreÀJourNavigateur ?"]
    R13["R13: MettreÀJourNavigateur"]
    R3["R3: RéinitialisationMotDePasse"]
    R4["R4: ConnexionRéussie"]
    R5["R5: ContacterSupportTechnique"]
    R7["R7: ConnexionRéussie"]
    R8["R8: ContacterSupportTechnique"]
    R10["R10: VérifierParamètresRéseau"]
    R11["R11: ConnexionRéussie"]
    R12["R12: ContacterSupportTechnique"]
    R14["R14: ConnexionRéussie"]
    R15["R15: EssayerAutreNavigateur"]
    R16["R16: ConnexionRéussie"]
    R17["R17: ContacterSupportTechnique"]

    R1 --> |"Êtes-vous connecté à votre compte ?"| R2
    R5 --> |"Le compte est-il bloqué ?"| R6
    R8 --> |"Êtes-vous sur le bon réseau Wi-Fi ?"| R9
    R12 --> |"Le navigateur est-il à jour ?"| R13
    R2 --> |"Le problème persiste après vérification des identifiants ?"| R3
    R3 --> |"Nouveau mot de passe fonctionnel ?"| R4
    R3 --> |"Nouveau mot de passe fonctionnel ?"| R5
    R6 --> |"Le compte est-il débloqué ?"| R7
    R6 --> |"Le compte n'est toujours pas débloqué ?"| R8
    R9 --> |"Le réseau est-il stable ?"| R10
    R10 --> |"Connexion stable ?"| R11
    R10 --> |"Connexion stable ?"| R12
    R13 --> |"Le navigateur fonctionne-t-il correctement ?"| R14
    R13 --> |"Le navigateur ne fonctionne toujours pas ?"| R15
    R15 --> |"Le problème est-il résolu ?"| R16
    R15 --> |"Le problème persiste ?"| R17

    classDef triangle fill:#d1f0d1,stroke:#176f17
    classDef quadrilatere fill:#d1f0f0,stroke:#6f1717
    classDef support fill:#f0d1d1,stroke:#6f1717

    class R2,R3,R4,R5,R7,R12 triangle
    class R6,R8,R9,R10,R11 quadrilatere
    class R4b,R12 support

```