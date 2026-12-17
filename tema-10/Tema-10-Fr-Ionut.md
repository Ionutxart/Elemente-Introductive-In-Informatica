# Tema 10 : Un dreptunghi C++ care se apara

Codul se afla in `dreptunghi.cpp`.
## Iesiri la rulare
```text
Aria inainte: 10
Valoare invalida pentru latime: -2
Aria dupa: 10
```
## Doua diferente de sintaxa fata de Java
1. In C++ se folosesc etichetele de acces `private:` si `public:` pe blocuri, iar definitia clasei se inchide cu `};` (punct si virgula), spre deosebire de Java unde modificatorul se pune pe fiecare membru si nu exista `;` dupa acolada clasei.
2. In C++ obiectul se instantiaza direct prin `Dreptunghi d(4, 2.5);` (fara `new`), in timp ce in Java crearea obiectului foloseste `new`.