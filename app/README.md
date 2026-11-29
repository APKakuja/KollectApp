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

## Fitxers principals

- `auth/login/LoginFragment.kt` i `auth/login/LoginViewModel.kt`
- `auth/register/RegisterFragment.kt` i `auth/register/RegisterViewModel.kt`
- `auth/AuthRepository.kt`

