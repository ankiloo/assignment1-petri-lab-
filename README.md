# Petri Lab: Grow Your First Colony

## 1. What the program does
This program simulates a Petri dish with living microbes. A `Microbe` eats, burns energy, divides into a daughter when it has enough energy, and dies when its energy reaches zero. A `PetriDish` stores microbes in an array and moves time forward one tick at a time. In each tick every microbe burns energy and the healthy ones divide. All data is protected with private fields, so invalid values are replaced or rejected by the rules.

## 2. How to compile and run
Java 17 or newer is required.

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
- Main output: `docs/screenshots/main.png`
- All tests passing: `docs/screenshots/tests.png`

![Main output 1](docs/screenshots/main1.png)
![Main output 2](docs/screenshots/main2.png)
![Main output 3](docs/screenshots/main3.png)
![Main output 1](docs/screenshots/main4.png)
![Main output 2](docs/screenshots/main5.png)
![Tests](docs/screenshots/tests.png)

Class diagram: `docs/classes.png`

![Class diagram](docs/classes.png)

## 4. In my own words
**Why is there no setter for species, energy and generation?**
Species is `final`: a microbe never changes what kind of organism it is. Energy and generation change only through the microbe's own behaviour (`eat`, `live`, `divide`). If outsiders could set them directly, they could give a microbe 5000 energy or a fake generation and break the rules.

**Why does `tick()` save `before`?**
Daughters are added at the end of the array while the loops run. With `before` saved, the loops only visit the microbes that existed at the start of the tick, so new daughters are not processed in the same tick. A daughter has energy 50 or less, so it could not divide anyway, but saving `before` makes the rule correct and keeps the loop from growing while we go through it.

**One bug I met and how I fixed it**
My first Main removed dead microbes before printing the report, so the output never showed a microbe as "dead". I fixed it by printing the report first and calling `removeDead()` afterwards.

## 5. AI use

I used Claude to understand Java concepts, get advice and hints when troubleshooting errors, and refine the wording of my written text based on my own ideas. I implemented and tested the core program structure myself, using AI only for explanations, debugging guidance, and text editing rather than generating full solutions.
