# Joc de l'oca - [Jairo Linares](https://github.com/JJairo-16)

**Versió amb estil CSS (local):**  
[README complet amb estils](./README.LOCAL.md)

---

## Què és?

Aquest programa és una implementació digital del clàssic *Joc de l’Oca*.  
Permet jugar de manera interactiva, reproduint el recorregut tradicional del tauler i les seves caselles especials.

El sistema utilitza tirades de dau per determinar moviments i aplicar els efectes propis de cada casella.  
L’objectiu és oferir una experiència senzilla, intuïtiva i fidel al joc original.

---

## Com funciona?

<ol>
  <li>
    <div><strong>Configuració de la partida</strong></div>
    <div>El programa demanarà la quantitat de jugadors i els seus noms.</div>
  </li>

  <br>

  <li>
    <div><strong>Desenvolupament</strong></div>
    <div>Cada jugador tira el o els daus. El programa el mou automàticament a la cel·la corresponent i n'aplica els efectes.</div>
  </li>

  <br>

  <li>
    <div><strong>Condicions de victòria</strong></div>
    <div>Guanya el primer jugador que arriba exactament a la cel·la 63.</div>
  </li>
</ol>

---

## Mecàniques

### Mecàniques dels daus

<ul>
  <li>
    <div><strong>Primer tir</strong></div>
    <div>Si en el primer tir apareix una de les parelles següents, s'aplica un salt especial:</div><br>

| Tir   | Destí     |
| ----- | --------- |
| 3 i 6 | Cel·la 26 |
| 4 i 5 | Cel·la 53 |

  </li>

  <br>

  <li>
    <div><strong>Tir d'un dau</strong></div>
    <div>A partir de la cel·la 60 només s'utilitza un dau.</div>
  </li>

  <br>

  <li>
    <div><strong>Rebot final</strong></div>
    <div>Si un tir supera la cel·la 63, el jugador retrocedeix les posicions sobrants.</div>
  </li>
</ul>

### Cel·les especials

<ul>
<li>
    <div><strong>Jardí de l’Oca</strong></div>
    <div>Representa la meta final. Arribar-hi exactament determina el guanyador.</div>
    <div><strong>Cel·la:</strong> 63</div>
</li>

<br>

<li>
    <div><strong>Oca</strong></div>
    <div>De l'oca a l'oca. El jugador salta a la següent oca i torna a tirar. Si no n'hi ha més, salta directament a la cel·la de victòria.</div>
    <div><strong>Cel·les:</strong> 5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59</div>
</li>

<br>

<li>
    <div><strong>Pont</strong></div>
    <div>El jugador es mou automàticament fins a l'altre pont i torna a tirar.</div>
    <div><strong>Cel·les:</strong> 6 i 12</div>
</li>

<br>

<li>
    <div><strong>Fonda</strong></div>
    <div>El jugador perd un torn.</div>
    <div><strong>Cel·la:</strong> 19</div>
</li>

<br>

<li>
    <div><strong>Pou</strong></div>
    <div>El jugador perd dos torns.</div>
    <div><strong>Cel·la:</strong> 31</div>
</li>

<br>

<li>
  <div><Strong>Laberint</Strong></div>
  <div>El jugador queda desorientat dins el laberint i ha de retrocedir fins a la cel·la 39.</div>
  <div><strong>Cel·la de laberint:</strong> 42</div>
</li>

<br>

<li>
  <div><Strong>La Presó</strong></div>
  <div>Quan un jugador cau a la presó, queda immobilitzat i no pot continuar avançant fins que hagi complert tres torns sense jugar.</div>
  <div><strong>Cel·la de la presó:</strong> 52</div>
</li>

<br>

<li>
  <div><Strong>La mort</strong></div>
  <div>Aquesta casella representa el pitjor destí possible durant el recorregut. El jugador ha de començar de nou, com si tot el camí recorregut fins ara s’esvaís completament.</div>
  <div><strong>Cel·la de la mort:</strong> 58</div>
</li>
</ul>

---

## Versions del projecte

| Versió                                                              | Entrega                                      | Anotació                                                                      |
| ------------------------------------------------------------------- | -------------------------------------------- | ----------------------------------------------------------------------------- |
| [v1.0](https://github.com/JJairo-16/Joc-de-l-Oca/releases/tag/v1.0) | <span style="color: gray;">----------</span> | Funcionalitat de la lògica principal del joc i de 3 de les cel·les especials. |
| [v1.1](https://github.com/JJairo-16/Joc-de-l-Oca/releases/tag/v1.1) | <span style="color: gray;">----------</span> | Funcionalitat de la lògica principal del joc i les cel·les especials.         |
| [v1.2](https://github.com/JJairo-16/Joc-de-l-Oca/releases/tag/v1.2) | Parcial 01                                   | Implementar ordre dels torns per qui treu el nombre més gran.                 |

---

## Llicència

Aquest programa està baix la llicencia [MIT](LICENSE).
