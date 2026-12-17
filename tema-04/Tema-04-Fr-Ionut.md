# Tema 4 : Ordine in coada si istoric de editare
## 1. Coada
- Dupa `enqueue(A), enqueue(B), enqueue(C)`: coada contine `[A, B, C]` (primul intrat este in fata).
- Cele trei `dequeue()` scot elementele in ordinea: **A**, **B**, **C** (regula FIFO: primul intrat, primul iese).

## 2. Tabelul celor patru pasi (varful stivei la dreapta)
| Pas | Operatie | Undo | Redo | Editari active |
| --- | --- | --- | --- | --- |
| 1 | `Edit(X)` | `[X]` | `[]` | `[X]` |
| 2 | `Edit(Y)` | `[X, Y]` | `[]` | `[X, Y]` |
| 3 | `Undo()` | `[X]` | `[Y]` | `[X]` |
| 4 | `Edit(Z)` | `[X, Z]` | `[]` | `[X, Z]` |

## 3. Explicatie Redo(Y)
La pasul 3, `Undo()` a scos `Y` din `Undo` si l-a pus in `Redo`. La pasul 4, executia `Edit(Z)` a inceput o ramura noua de modificari si a golit stiva `Redo`, astfel incat `Redo(Y)` nu mai este disponibil.

## 4. Regula de deduplicare pentru B
Fiecare cerere poarta un identificator stabil (`request_id`) pastrat la retransmitere. La primirea lui `B`, sistemul verifica si inregistreaza `request_id` atomic (intr-o singura operatie/tranzactie): daca identificatorul a fost deja procesat, nu reaplica efectul si intoarce rezultatul salvat; daca nu exista, aplica modificarea si marcheaza identificatorul ca procesat in acelasi pas.