# Tema 6 : Functie pentru semn si paritate

Functia `classify(n)` se afla in `classify.cpp`.

## Rezultate
- Pentru `-8`: `negativ, par`
- Pentru `0`: `zero`
- Pentru `13`: `pozitiv, impar`

## Defecte si remedii
| Tip defect | Descriere | Remediu |
|     ---    |    ---    |   ---   |
| Sintaxa | Lipsa `;` la finalul unei instructiuni sau scrierea `=` in loc de `==` in conditie | Adaugarea `;` / folosirea `==` pentru comparatie |
| Logica | Lipsa ramurii separate pentru `0`, tratand `0` ca negativ | Adaugarea verificarii explicite `if (n == 0)` |
| Executie | Intrarea unui tip incompatibil la citire sau impartire la zero in calcule | Validarea intrarilor inainte de procesare |