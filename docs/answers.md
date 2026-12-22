# Respuestas

**Estudiante:**

## Desafío 1: Casos de prueba

Límite 0-1440 en minutos
    Los minutos están en 0,
    Los minutos están en -1 (Debajo del límite)
    Los minutos están en 1441 (Excede el límite)
    Los minutos están en 14

R: Son los lugares en donde el código podría fallar, con números negativos, excedentes y algún número normal que fue el caso del minuto 14

Límite de 0 a 14 minutos, no cobros
    Los minutos están en 16 (cobra 1200)
    Los minutos están en 15  (cobra 1200)
    Los minutos estáne n 14 (No cobra)

R: Son los lugares en donde el código podría fallar, estando en el límite de la regla de oro como el mínuto 15 y luego para testear los otros grupos con un +1 y -1 del límite (16 y 14)

Cobro por hora completa
    Está en 20 minutos, debe cobrar la hora completa
    Está en 120 minutos, debe cobrar las 2 horas completas
    Está en 130 minutos, debe cobrar las 3 horas completoas

R: Se prueba que aún estándo en 10 minutos de más o un número pequeño de mínutos sigue cobrando la hora entera, se eligen 2 horas completas y uno de 20 minutos y otro de 10 minutos sobre las 2hrs para ver que cobre las horas completas y no cobre la hora anterior ni aproxime

Tope diario
    Está 600 minutos, el límite no ha sido excedido
    Está 1500 minutos, debe tirar excepción por exceder el límite de 1440
    Está 5440 minutos, debe tirar excepción por exceder el límite diario

R: Se eligen por las distintas reglas, debe pasar 2 reglas, el de las 1440 y el del límite diario. Cobrando que funcione en un ámbito normal y fuera de los límites.

Fin de semana
    Está 60 minutos en fin de semana, deberían ser 1440 de cobro
    Está 120 minutos en fin de semana, deberían ser 2880 de cobro
    Está 180 minutos en fin de semana, deberían ser 4320 de cobro
    Está 1500 minutos en fin de semana, No debería cobrar por el límite diario

R: Se eligen por que son ámbitos normales, nada extraño, solo probando que el calculo sea correcto, y dejando que tire excepeción cuando corresponda que el límite es excedido
## Desafío 2: Caja blanca

## Desafío 3: Convenios con TDD

## Desafío 4: Calidad con SonarQube
