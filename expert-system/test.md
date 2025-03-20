```mermaid
%%{init: {'theme':'base'}}%%
graph TD;
	R6[Quel est le nombre de cotés?] --> |"Cotes=4"| R8[Parallélogramme];
	R8[Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4] --> |"Quadrilatère=true"| R10[Losange];
	R8[Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4] --> |"Cotes Paralleles=4"| R10[Losange];
	R8[Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4] --> |"Quadrilatère=true"| R9[Rectangle];
	R8[Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4] --> |"Cotes Paralleles=4"| R9[Rectangle];
	R9[La figure a-t-elle au moins un angle droit ?] --> |"Parallélogramme=true"| R11[Carré];
	R9[La figure a-t-elle au moins un angle droit ?] --> |"Angle Droit=true"| R11[Carré];
	R6[Quel est le nombre de cotés?] --> |"Cotes=4"| R7[Trapeze];
	R1[Quel est le nombre de cotés?] --> |"Cotes=3"| R3[Triangle Isocèle];
	R1[Quel est le nombre de cotés?] --> |"Cotes=3"| R5[Triangle Equilateral];
	R1[Quel est le nombre de cotés?] --> |"Cotes=3"| R2[Triangle Rectangle];
	R2[La figure a-t-elle au moins un angle droit ?] --> |"Triangle=true"| R4[Triangle Rectangle Isocèle];
	R2[La figure a-t-elle au moins un angle droit ?] --> |"Angle Droit=true"| R4[Triangle Rectangle Isocèle];
	class R10 success
	class R11 success
	class R7 success
	class R3 success
	class R5 success
	class R4 success
	classDef success fill:#32a852,stroke:#ffffff
	classDef failure fill:#f0d1d1,stroke:#6f1717
```