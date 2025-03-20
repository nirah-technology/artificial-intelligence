graph TD
    R1["R1: Quel est le nombre de cotés?"]
    R2["R2: Triangle Rectangle"]
    R3["R3: Combien la figure a-t-elle de côtés égaux ?"]
    R4["R4: Triangle Rectangle Isocèle"]
    R5["R5: Combien la figure a-t-elle de côtés égaux ?"]
    R6["R6: Quel est le nombre de cotés?"]
    R7["R7: Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4"]
    R8["R8: Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4"]
    R9["R9: Rectangle"]
    R10["R10: Combien la figure a-t-elle de côtés égaux ?"]
    R11["R11: Carré"]
    R1 --> |"Quel est le nombre de cotés?"| R1: Triangle
    R1 --> |"Triangle AND Angle Droit(La figure a-t-elle au moins un angle droit ?)"| R2
    R1 --> |"Triangle AND Cotes Egaux=2(Combien la figure a-t-elle de côtés égaux ?)"| R3
    R3 --> |"Combien la figure a-t-elle de côtés égaux ?"| R3: Triangle Isocèle
    R2 --> |"Triangle Rectangle AND Triangle Isocèle"| R4
    R3 --> |"Triangle Isocèle AND Triangle Rectangle"| R4
    R1 --> |"Triangle AND Cotes Egaux=3(Combien la figure a-t-elle de côtés égaux ?)"| R5
    R5 --> |"Combien la figure a-t-elle de côtés égaux ?"| R5: Triangle Equilateral
    R6 --> |"Quel est le nombre de cotés?"| R6: Quadrilatère
    R6 --> |"Quadrilatère AND Cotes Paralleles=2(Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4)"| R7
    R7 --> |"Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4"| R7: Trapeze
    R6 --> |"Quadrilatère AND Cotes Paralleles=4(Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4)"| R8
    R8 --> |"Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4"| R8: Parallélogramme
    R8 --> |"Parallélogramme AND Angle Droit(La figure a-t-elle au moins un angle droit ?)"| R9
    R8 --> |"Parallélogramme AND Cotes Egaux=4(Combien la figure a-t-elle de côtés égaux ?)"| R10
    R10 --> |"Combien la figure a-t-elle de côtés égaux ?"| R10: Losange
    R9 --> |"Rectangle AND Losange"| R11
    R10 --> |"Losange AND Rectangle"| R11
    classDef success fill:#d1f0d1,stroke:#176f17
    classDef failure fill:#f0d1d1,stroke:#6f1717
    class R2,R3,R5,R7,R8,R9,R10,R11 success
    class R2,R3,R5,R7,R8,R9,R10,R11 success
    class R4 failure