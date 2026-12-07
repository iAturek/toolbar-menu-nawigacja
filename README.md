# toolbar-menu-nawigacja
## ZADANIE 1
* Gdy zamienimy `app` na `android` to ikony od opcji/udostępniania znikną.
* `super.onOptionsItemSelected(item)` przekazuje nieobsłużone pozycje menu do klasy nadrzędnej, zamiast od razu je odrzucać.

## ZADANIE 3
* Ustawienia znikają, ponieważ nie są zapisywane w pamięci trwałej. Po zamknięciu aplikacji ich wartości są tracone i wracają do domyślnych.
