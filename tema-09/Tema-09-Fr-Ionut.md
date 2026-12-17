# Tema 9 : Un apel pentru doua canale de notificare

Codul se afla in `Main.java`.
## Iesiri asteptate
```text
Trimitere notificare prin Email
Trimitere notificare prin SMS
```
## Explicatia polimorfismului
Tabloul este declarat de tip `Notificare`, dar contine instante `Email` si `SMS`. Apelul `n.trimite()` este facut uniform in bucla fara verificari de tip, iar la rulare se executa implementarea redefinita (`@Override`) corespunzatoare fiecarui obiect.