# Tema 8 : Cont bancar cu reguli care nu pot fi ocolite

Codul se afla in `Main.java`.

## Soldul dupa fiecare apel
- Start: `100.0`
- Dupa `depune(50)`: `150.0` (acceptat)
- Dupa `retrage(120)`: `30.0` (acceptat)
- Dupa `retrage(40)`: `30.0` (refuzat)
- Dupa `depune(-10)`: `30.0` (refuzat)
- Sold final: `30.0`

## Explicatia celor doua apeluri refuzate
- `retrage(40)` este refuzat deoarece soldul disponibil este `30.0`, iar conditia `suma <= sold` (`40 <= 30`) este falsa.
- `depune(-10)` este refuzat deoarece suma depusa trebuie sa fie strict pozitiva (`suma > 0`), iar `-10 > 0` este fals.