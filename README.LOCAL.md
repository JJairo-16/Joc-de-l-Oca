<style>
h1 {
    position: relative;
    padding-bottom: 0.4em;
}

h1::after {
    content: "";
    position: absolute;
    left: 0;
    bottom: 0;
    width: 60px;
    height: 3px;
    background: linear-gradient(90deg, #65adff, #9ecbff);
    border-radius: 2px;
}

.author a {
    color: #9ecbff;
    font-weight: 600;
    text-decoration: none;
    transition: color .25s ease;
}

.author a:hover {
    color: #cce6ff;
    text-decoration: underline;
}

.highlight {
    color: #65adffff;
    font-weight: 600;
}

.highlight a {
    color: #65adffff;
}

.section {
    padding: 1em 1.2em;
    background: rgba(128,128,128,0.08);
    border-radius: 6px;
    margin: 1.5em 0;
}

.steps {
    display: flex;
    flex-direction: column;
    gap: 1.25em;
    margin: 1em 0;
    padding: 0;
    list-style: none;
}

.step {
    padding: 1em 1.2em;
    background: rgba(128,128,128,0.08);
    border-radius: 6px;
    border-left: 4px solid #65adff;
    transition: transform .2s ease, background .2s ease;
}

.step:hover {
    transform: translateY(-2px);
    background: rgba(128,128,128,0.12);
}

.step-title {
    font-weight: 600;
    margin-bottom: 0.35em;
}

.step-subtitle {
    font-size: 0.95em;
    font-style: italic;
    color: #becbdc;
    margin-bottom: 0.75em;
}

.step-body {
    margin: 0.2em 0 0;
}

.step-body ul {
    margin: 0.25em 0 0.25em 1.25em;
}

.step-body li {
    margin: 0.1em 0;
}

/* Cel·les */
.cell-type {
    display: inline-block;
    padding: 0.25em 0.8em;
    border-radius: 999px;
    font-weight: 600;
    font-size: 0.85em;
    letter-spacing: 0.05em;
    text-transform: uppercase;
    margin-bottom: 0.5em;
    border: 1px solid #65adff;
    background: rgba(101,173,255,0.12);
    color: #dbe9ff;
}

.cell-type-victory {
    border-color: #3fb950;
    background: rgba(63,185,80,0.15);
    color: #d7ffe0;
}

.cell-type-jump {
    border-color: #65adff;
    background: rgba(101,173,255,0.18);
    color: #dbe9ff;
}

.cell-type-turnloss {
    border-color: #f2cc60;
    background: rgba(242,204,96,0.18);
    color: #fff3d1;
}

.cell-type-back {
    border-color: #d73a49;
    background: rgba(215,58,73,0.18);
    color: #ffe0e4;
}

.cell-meta {
    font-size: 0.9em;
    color: #becbdc;
    margin-top: 0.35em;
}

.cell-meta strong {
    font-weight: 600;
    color: #dbe9ff;
}

</style>

# Joc de l'oca - <span class="author">[Jairo Linares](https://github.com/JJairo-16)</span>

---

## Què és?

Aquest programa és una implementació digital del clàssic *Joc de l’Oca*.  
Permet jugar d’una manera interactiva, reproduint el recorregut tradicional del tauler i les seves caselles especials.  

El sistema utilitza tirades de dau per determinar els moviments i aplicar els efectes propis de cada casella.  
L’objectiu és oferir una experiència senzilla, intuïtiva i fidel a les mecàniques del joc original.

---

## Com funciona?

<ul class="steps">
  <li class="step">
    <div class="step-title">1. Configuració de la partida</div>
    <div class="step-subtitle">
        El programa demanarà la quantitat de jugadors que jugaran i els noms d'aquests.
    </div>
  </li>

  <li class="step">
    <div class="step-title">2. Jugar cada torn</div>
    <div class="step-subtitle">
        Cada jugador ha de prémer per tirar el o els daus. A continuació, es dirigirà automàticament a la cel·la corresponent -amb els seus efectes-.
    </div>
  </li>

  <li class="step">
    <div class="step-title">3. Finalització i condicions de victòria</div>
    <div class="step-subtitle">
        El jugador que aconsegueixi arribar primer a la cel·la 63, després de superar cada repte i cel·la especial, guanyarà la partida.
    </div>
  </li>
</ul>

---

## Mecàniques

### Mecàniques dels daus

<ul class="steps">
  <li class="step">
    <div class="step-title">Primer tir</div>
    <div class="step-subtitle">
        En el primer tir, si es treu alguna de les següents parelles, es saltarà a la cel·la corresponent:
    </div>

<div class="step-body">

| 3 i 6               | 4 i 5               |
| ------------------- | ------------------- |
| Salt a la cel·la 26 | Salt a la cel·la 53 |

</div>
  </li>

  <li class="step">
    <div class="step-title">Tir d'un dau</div>
    <div class="step-subtitle">
        A partir de la casella 60, s'utilitzarà únicament un dau.
    </div>
  </li>

  <li class="step">
    <div class="step-title">Tir més enllà de la victòria</div>
    <div class="step-subtitle">
        En cas que, al tirar els daus, la posició quedi més enllà de la cel·la de victòria, es tornarà enrere les posicions sobrants.
    </div>
  </li>
</ul>

### Cel·les especials

<ul class="steps">
<li class="step">
    <div class="cell-type cell-type-victory">Jardí de l’Oca</div>
    <div class="step-subtitle">
        El Jardí de l’Oca representa la meta final del recorregut. Quan un jugador hi arriba exactament, després de superar totes les caselles i obstacles del tauler, és declarat guanyador de la partida.
    </div>
    <div class="cell-meta">
        <strong>Cel·la de victòria:</strong> 63
    </div>
</li>

  <li class="step">
    <div class="cell-type cell-type-jump">Oca</div>
    <div class="step-subtitle">
        De l'oca a l'oca i es torna a tirar. Quan un jugador cau en una oca, avança fins a la següent oca i fa un nou tir. Si no hi ha cap oca posterior, salta directament a la cel·la de victòria.
    </div>
    <div class="cell-meta">
        <strong>Cel·les d'oca:</strong> 5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59
    </div>
  </li>

  <li class="step">
    <div class="cell-type cell-type-jump">Pont</div>
    <div class="step-subtitle">
        Quan un jugador cau en un pont, es mou automàticament fins a l'altre pont i torna a tirar.
    </div>
    <div class="cell-meta">
        <strong>Cel·les de pont:</strong> 6 i 12
    </div>
  </li>

  <li class="step">
    <div class="cell-type cell-type-turnloss">Fonda</div>
    <div class="step-subtitle">
        En aquesta cel·la el jugador es cau i perd un torn abans de poder tornar a jugar.
    </div>
    <div class="cell-meta">
        <strong>Cel·la de fonda:</strong> 19
    </div>
  </li>

  <li class="step">
    <div class="cell-type cell-type-turnloss">Pou</div>
    <div class="step-subtitle">
        En aquesta cel·la el jugador es cau i perd dos torns abans de poder tornar a jugar.
    </div>
    <div class="cell-meta">
        <strong>Cel·la de pou:</strong> 31
    </div>
  </li>

  <li class="step">
    <div class="cell-type cell-type-back">Laberint</div>
    <div class="step-subtitle">
        El jugador queda desorientat dins el laberint i ha de retrocedir fins a la cel·la 39.
    </div>
    <div class="cell-meta">
        <strong>Cel·la de laberint:</strong> 42
    </div>
  </li>

  <li class="step">
    <div class="cell-type cell-type-turnloss">La Presó</div>
    <div class="step-subtitle">
        Quan un jugador cau a la presó, queda immobilitzat i no pot continuar avançant fins que hagi complert tres torns sense jugar.
    </div>
    <div class="cell-meta">
        <strong>Cel·la de la presó:</strong> 52
    </div>
  </li>

  <li class="step">
    <div class="cell-type cell-type-back">La mort</div>
    <div class="step-subtitle">
        Aquesta casella representa el pitjor destí possible durant el recorregut. El jugador ha de començar de nou, com si tot el camí recorregut fins ara s’esvaís completament.
    </div>
    <div class="cell-meta">
        <strong>Cel·la de la mort:</strong> 58
    </div>
  </li>
</ul>

---

## Versions del projecte

| Versió                                                              | Entrega                                      | Anotació                                                                      |
| ------------------------------------------------------------------- | -------------------------------------------- | ----------------------------------------------------------------------------- |
| [v1.0](https://github.com/JJairo-16/Joc-de-l-Oca/releases/tag/v1.0) | <span style="color: gray;">----------</span> | Funcionalitat de la lògica principal del joc i de 3 de les cel·les especials. |
| [v1.1](https://github.com/JJairo-16/Joc-de-l-Oca/releases/tag/v1.1) | <span style="color: gray;">----------</span> | Funcionalitat de la lògica principal del joc i les cel·les especials.         |
| <span style="color: gray;">-------</span>                           | <span style="color: gray;">----------</span> | Implementar ordre dels torns per qui treu el nombre més gran.                 |
| [v1.2](https://github.com/JJairo-16/Joc-de-l-Oca/releases/tag/v1.2) | Parcial 01                                   | Implementació de l'opció de jugar contra la màquina.                          |

---

## Llicència

Aquest programa està baix la llicencia [MIT](LICENSE).
