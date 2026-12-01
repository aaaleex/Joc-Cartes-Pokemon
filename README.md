# Joc-Cartes-Pokemon

Simulació per consola d'una batalla entre tres Pokémon, feta en Java per practicar la programació orientada a objectes.

La batalla és automàtica: no demana cap dada a l'usuari i el resultat es mostra per pantalla ronda a ronda.

## Com funciona

- Hi participen **Charmander**, **Bulbasaur** i **Squirtle**.
- La partida dura un màxim de **3 rondes** i s'acaba abans si només queda un Pokémon viu al començar una ronda.
- A cada ronda, cada Pokémon viu ataca, per ordre, el següent Pokémon viu de la llista.
- La vida mai baixa de 0. Un Pokémon amb 0 punts de vida queda KO i ja no pot atacar.
- Quan un Pokémon deixa KO un rival, **puja de nivell**: guanya 10 punts de vida i augmenta el seu atac.
- En acabar, es mostra quins Pokémon han sobreviscut i quins han estat eliminats.

## Pokémon

| Pokémon    | Vida inicial | Dany inicial | Millora de dany per nivell |
|------------|:------------:|:------------:|:--------------------------:|
| Charmander |      39      |      30      |             +5             |
| Bulbasaur  |      45      |      25      |             +3             |
| Squirtle   |      44      |      22      |             +4             |

Tots comencen al nivell 1.

## Estructura del projecte

```
.
├── Main.java         # Crea els Pokémon i controla les rondes
├── Entitat.java      # Classe abstracta amb els atributs i mètodes comuns
├── Charmander.java   # Subclasse d'Entitat
├── Bulbasaur.java    # Subclasse d'Entitat
├── Squirtle.java     # Subclasse d'Entitat
└── README.md
```

## Conceptes de POO aplicats

- **Abstracció:** `Entitat` és una classe abstracta que declara els mètodes `atacar()` i `onLevelUp()`.
- **Herència:** `Charmander`, `Bulbasaur` i `Squirtle` hereten d'`Entitat`.
- **Encapsulament:** els atributs són privats i la vida es controla amb `setPuntsVida()`.
- **Polimorfisme:** tots els Pokémon es guarden en un `ArrayList<Entitat>` i cadascun implementa els seus mètodes.

## Requisits

- JDK 8 o superior

## Com executar-lo

```bash
git clone https://github.com/aaaleex/Joc-Cartes-Pokemon.git
cd Joc-Cartes-Pokemon
javac -encoding UTF-8 *.java
java Main
```

## Exemple de sortida

Inici de la partida:

```
--------------
INICI PARTIDA
--------------

--- RONDA 1 ---
Charmander ataca a Bulbasaur i fa 30 de dany.
Bulbasaur ha rebut 30 de dany. Vida: 15
Bulbasaur ataca a Squirtle i fa 25 de dany.
Squirtle ha rebut 25 de dany. Vida: 19
Squirtle ataca a Charmander i fa 22 de dany.
Charmander ha rebut 22 de dany. Vida: 17
```

## Possibles millores

- Permetre que el jugador triï el Pokémon i l'objectiu de cada atac.
- Afegir tipus (foc, planta, aigua) amb avantatges i debilitats.
- Moure el mètode `atacar()` a `Entitat`, ja que és igual a les tres subclasses.
- Mostrar un empat si sobreviu més d'un Pokémon després de l'última ronda.

## Autor

[aaaleex](https://github.com/aaaleex)
