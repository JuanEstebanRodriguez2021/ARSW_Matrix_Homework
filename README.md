# ARSW Matrix Homework -- Juan Esteban Rodriguez 

A console-based simulation game inspired by The Matrix. Neo moves autonomously across a 10x10 board trying to reach a phone before the Agents catch him.

---

## Requirements
- Java 17 or Higher version
- Maven (Optional)

## Symbols

| Symbol | Description |
|--------|-------------|
| `N` | Neo |
| `A` | Agent |
| `T` | Phone (escape point) |
| `#` | Wall |
---

## How it works

- The board is **8X8** with randomly placed walls, agents, and phones.
- **Neo** starts at position (0,0) and moves automatically towards the nearest phone.
- **Agents** chase Neo every turn, always stepping closer to his position.
- If Neo reaches a phone, Neo wins 
- If an Agent reaches Neo, Neo lost 
---

## How to run

```bash
javac src/*.java
java src.Game
```
---

> ARSW -  June 2026 - Juan Esteban Rodríguez


