```mermaid
graph TD;
    R1["R1: Quel est le nombre de cotés ?"] --> |"Cotes=3"| R2["R2: Triangle"]
    R1 --> |"Cotes=4"| R6["R6: Quadrilatère"]
    
    classDef success fill:#d1f0d1,stroke:#176f17
    classDef failure fill:#f0d1d1,stroke:#6f1717
    
    %% class R2,R3,R5,R7,R8,R9,R10,R11 success
    %% class R4 failure

```