# Joc de l'oca - [Jairo Linares](https://github.com/JJairo-16)

---

## Què és?

Aquest programa és una implementació digital del clàssic *Joc de l’Oca*.  
Permet jugar d’una manera interactiva, reproduint el recorregut tradicional del tauler i les seves caselles especials.  

El sistema utilitza tirades de dau per determinar els moviments i aplicar els efectes propis de cada casella.  
L’objectiu és oferir una experiència senzilla, intuïtiva i fidel a les mecàniques del joc original.

---

## Com funciona?

<ol>
  <li>
    <div>Configuració de la partida</div>
    <div>
        El programa demanarà la quantitat de jugadors que jugaran i els noms d'aquests.
    </div>
  </li>

  <li>
    <div>Jugar cada torn</div>
    <div>
        Cada jugador ha de prémer per tirar el o els daus. A continuació, es dirigirà automàticament a la cel·la corresponent -amb els seus efectes-.
    </div>
  </li>

  <li>
    <div>Finalització i condicions de victòria</div>
    <div>
        El jugador que aconsegueixi arribar primer a la cel·la 63, després de superar cada repte i cel·la especial, guanyarà la partida.
    </div>
  </li>
</ol>

---

## Mecàniques

### Mecàniques dels daus

<ul>
  <li>
    <div>Primer tir</div>
    <div>
        En el primer tir, si es treu alguna de les següents parelles, es saltarà a la cel·la corresponent:
    </div>

<div>

| 3 i 6               | 4 i 5               |
| ------------------- | ------------------- |
| Salt a la cel·la 26 | Salt a la cel·la 53 |

</div>
  </li>

  <li>
    <div>Tir d'un dau</div>
    <div>
        A partir de la casella 60, s'utilitzarà únicament un dau.
    </div>
  </li>

  <li>
    <div>Tir més enllà de la victòria</div>
    <div>
        En cas que, al tirar els daus, la posició quedi més enllà de la cel·la de victòria, es tornarà enrere les posicions sobrants.
    </div>
  </li>
</ul>

### Cel·les especials

<ul>
<li>
    <div>Jardí de l’Oca</div>
    <div>
        El Jardí de l’Oca representa la meta final del recorregut. Quan un jugador hi arriba exactament, després de superar totes les caselles i obstacles del tauler, és declarat guanyador de la partida.
    </div>
    <div>
        <strong>Cel·la de posada:</strong> 63
    </div>
</li>

  <li>
    <div>Oca</div>
    <div>
        De l'oca a l'oca i es torna a tirar. Quan un jugador cau en una oca, avança fins a la següent oca i fa un nou tir. Si no hi ha cap oca posterior, salta directament a la cel·la de victòria.
    </div>
    <div>
        <strong>Cel·les d'oca:</strong> 5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59
    </div>
  </li>

  <li>
    <div>Pont</div>
    <div>
        Quan un jugador cau en un pont, es mou automàticament fins a l'altre pont i torna a tirar.
    </div>
    <div>
        <strong>Cel·les de pont:</strong> 6 i 12
    </div>
  </li>

  <li>
    <div>Fonda</div>
    <div>
        En aquesta cel·la el jugador es cau i perd un torn abans de poder tornar a jugar.
    </div>
    <div>
        <strong>Cel·la de posada:</strong> 19
    </div>
  </li>
</ul>

---

## Llicència

Aquest programa està baix la llicencia [MIT](LICENSE).

###### <small>[README LOCAL](README.LOCAL.md)</small>