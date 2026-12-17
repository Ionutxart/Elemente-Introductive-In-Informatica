# Tema 1 : Monitor de valori si alerta
#### Pseudocod
```text
read a, b, c, prag
max <- a
if b > max then
    max <- b
if c > max then
    max <- c
print "maxim =", max
if max > prag then
    print "ALERTA"
else
    print "Fara alerta" 
```
## Executiile urmarite
### Cazul 1: a = -4, b = -9, c = -2, prag = -3
- Initial: `max = -4`
- Dupa comparatia cu `b` (-9 > -4 este fals): `max = -4`
- Dupa comparatia cu `c` (-2 > -4 este adevarat): `max = -2`
- Verificare prag (-2 > -3 este adevarat): `maxim = -2`, **ALERTA**

### Cazul 2: a = 7, b = 5, c = 6, prag = 7
- Initial: `max = 7`
- Dupa comparatia cu `b` (5 > 7 este fals): `max = 7`
- Dupa comparatia cu `c` (6 > 7 este fals): `max = 7`
- Verificare prag (7 > 7 este fals): `maxim = 7`, **Fara alerta**

## Justificare
Alerta apare doar cand maximul este strict mai mare decat pragul (`max > prag`). La egalitate (`7 > 7`), conditia este falsa, deci pragul nu este depasit si alarma nu se declanseaza.