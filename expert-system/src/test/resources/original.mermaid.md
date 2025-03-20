```mermaid
graph TD
    R1["R1: Quel est le nombre de cotés ?"] --> |"Cotes=3"| R2["R2: Triangle"]
    R1 --> |"Cotes=4"| R6["R6: Quadrilatère"]
    
    R2 --> |"La figure a-t-elle au moins un angle droit ?"| R3["R3: Triangle Rectangle"]
    R2 --> |"Combien la figure a-t-elle de côtés égaux ?"| R4["R4: Triangle Isocèle"]
    R3 --> |"Triangle Rectangle AND Triangle Isocèle"| R5["R5: Triangle Rectangle Isocèle"]
    R2 --> |"Combien la figure a-t-elle de côtés égaux ?"| R5["R5: Triangle Equilateral"]
    
    R6 --> |"Combien y a-t-il de côtés parallèles entre eux ?"| R7["R7: Trapeze"]
    R6 --> |"Combien y a-t-il de côtés parallèles entre eux ?"| R8["R8: Parallélogramme"]
    
    R8 --> |"La figure a-t-elle au moins un angle droit ?"| R9["R9: Rectangle"]
    R8 --> |"Combien la figure a-t-elle de côtés égaux ?"| R10["R10: Losange"]
    
    R9 --> |"Rectangle AND Losange"| R11["R11: Carré"]
    
    classDef success fill:#d1f0d1,stroke:#176f17
    classDef failure fill:#f0d1d1,stroke:#6f1717
    
    class R2,R3,R5,R7,R8,R9,R10,R11 success
    class R4 failure

```