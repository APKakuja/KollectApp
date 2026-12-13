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

## Gestió i filtre d'objectes

- `data/ObjectRepository.kt` centralitza la llista d'objectes i les operacions per afegir, consultar, modificar i eliminar-los.
- `objectscreen/ObjectViewModel.kt` crida el repositori, aplica els filtres i publica la llista visible amb `LiveData`.
- `objectscreen/AddObjectFragment.kt`, `EditObjectFragment.kt` i `ObjectDetailFragment.kt` fan servir el ViewModel per afegir, editar i eliminar objectes.
- `collection/CollectionDetailFragment.kt` observa la llista del ViewModel, connecta el camp de cerca i mostra el diàleg del filtre per estat. La cerca mira el nom i la descripció; els dos filtres es poden combinar.
- `res/layout/fragment_collection_detail.xml` conté els controls de cerca i filtre, el RecyclerView i el missatge que es mostra quan no hi ha coincidències.
- `objectscreen/ObjectAdapter.kt` i `ObjectViewHolder.kt` mostren cada objecte al RecyclerView.

El filtre només canvia els objectes que es mostren; no modifica la llista original del repositori.

## Fitxers principals

- `auth/login/LoginFragment.kt` i `auth/login/LoginViewModel.kt`
- `auth/register/RegisterFragment.kt` i `auth/register/RegisterViewModel.kt`
- `auth/AuthRepository.kt`
- `data/ObjectRepository.kt`
- `objectscreen/ObjectViewModel.kt`, `ObjectAdapter.kt` i `ObjectViewHolder.kt`
