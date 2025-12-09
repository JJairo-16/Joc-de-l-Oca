<style>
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

.note {
    padding: 0.75em 1em;
    background: rgba(128,128,128,0.08);
    border-left: 4px solid #6a737d;
    color: #becbdcff;
    border-radius: 4px;
    margin: 1em 0;
}

.warning {
    padding: 0.75em 1em;
    background: rgba(215,58,73,0.08);
    border-left: 4px solid #d73a49;
    color: #d73a49;
    border-radius: 4px;
    margin: 1em 0;
    font-weight: 600;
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
</style>

# Joc de l'oca - <span class="author">[Jairo Linares](https://github.com/JJairo-16)</span>

---

## Que és?

Aquest programa és una implementació digital del clàssic Joc de l'Oca. Permet jugar de manera interactiva, simulant el recorregut tradicional del tauler, amb caselles especials i moviments aleatoris determinats per tirades de dau. L'objectiu és oferir una experiència senzilla i entretinguda que reprodueixi les mecàniques bàsiques del joc original.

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
        Cada jugador ha de prémer per tirar el o els daus. A continuació, es dirigirà automàticament a la casella corresponent -amb els seus efectes-.
    </div>
  </li>

  <li class="step">
    <div class="step-title">3. Finalització i condicions de victòria</div>
    <div class="step-subtitle">
        El jugador que aconsegueixi arribar primer a la casella 63, després de superar cada repte i casella especial, guanyarà la partida.
    </div>
  </li>
</ul>

</div>

---

## Llicència

Aquest programa està baix la llicencia [MIT](LICENSE).
