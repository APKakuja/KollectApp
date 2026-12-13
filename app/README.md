# Kollect

Kollect és una aplicació Android per crear col·leccions i afegir-hi objectes.

## Inici de sessió i registre

Les dues pantalles segueixen l'estructura MVVM:

- **Fragment**: mostra el formulari, llegeix el que escriu l'usuari i ensenya
  els missatges d'error.
- **ViewModel**: comprova les dades i comunica el resultat al Fragment.
- **LiveData**: avisa el Fragment quan canvia un resultat o un error. El
  Fragment hi està subscrit amb `observe(viewLifecycleOwner)`.
- **AuthRepository**: desa les credencials (de prova de moment) i les comprova en iniciar
  sessió.

Per exemple, quan es prem el botó de registre, `RegisterFragment` llegeix els
camps i crida `RegisterViewModel.register(...)`. El ViewModel valida les dades
i demana al repositori que desi el compte. El Fragment observa el resultat i
torna a la pantalla d'inici de sessió quan el registre s'ha completat.

## Comprovacions

- El nom d'usuari no pot estar buit.
- El correu ha de tenir un format vàlid i acabar en `.com`, `.es` o `.cat`.
- La contrasenya ha de tenir com a mínim 8 caràcters i un símbol.
- Només es pot iniciar sessió si el correu i la contrasenya coincideixen amb
  els que s'han registrat.

## Dades de prova

Les credencials es desen temporalment en variables dins `d'AuthRepository`.
Aquesta solució és només per aquesta pràctica.

## Llista i filtres d'objectes

- **ObjectRepository** és la font única de dades dels objectes en memòria. Les
  operacions d'afegir, modificar i eliminar passen pel repositori, no per una
  llista mutable dins d'un Fragment.
- **ObjectViewModel** coordina aquestes operacions i publica la llista visible
  amb `LiveData`. La pantalla de col·lecció observa aquesta llista; quan torna
  de la pantalla de detall, la refresca des del repositori.
- **ObjectAdapter** rep els objectes que s'han de mostrar i actualitza el
  RecyclerView. **ObjectViewHolder** conserva les referències a les vistes de
  cada fila perquè l'Adapter les pugui omplir i assignar-hi l'acció de clic.
- La cerca filtra pel nom o la descripció, sense distingir majúscules i
  minúscules. El diàleg del botó «Filtrar» aplica també un estat. Si s'utilitzen
  tots dos criteris, es mostren només els objectes que compleixen la cerca i
  l'estat seleccionat. Si no hi ha coincidències, es mostra un missatge. El
  filtratge es calcula al ViewModel i no modifica les dades originals del
  repositori.
- Els camps de cerca i filtre tenen etiquetes visibles per a lectors de
  pantalla; el botó de filtre indica l'estat actiu.

## Fitxers principals

- `auth/login/LoginFragment.kt` i `auth/login/LoginViewModel.kt`
- `auth/register/RegisterFragment.kt` i `auth/register/RegisterViewModel.kt`
- `auth/AuthRepository.kt`
- `data/ObjectRepository.kt`
- `objectscreen/ObjectViewModel.kt`, `ObjectAdapter.kt` i `ObjectViewHolder.kt`
