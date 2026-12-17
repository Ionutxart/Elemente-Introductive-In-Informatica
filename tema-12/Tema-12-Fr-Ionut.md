# Tema 12 : Trei defecte intr-un formular

Fragmentul corectat si tabelul se afla in `formular.html`.
## Cele trei defecte si efectul lor
1. `for="mail"` nu corespunde cu `id="email"`, deci eticheta nu este asociata corect cu input-ul (clic pe label nu focalizeaza campul si accesibilitatea este afectata).
2. Lipseste atributul `name` pe `<input>`, astfel ca la trimiterea formularului valoarea introdusa nu este inclusa in datele transmise.
3. Un rand de tabel cu doar 2 celule (`<td>`) intr-un tabel cu 3 coloane lasa structura incompleta/decalata pe acel rand.