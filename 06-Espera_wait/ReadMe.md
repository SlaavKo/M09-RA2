# Activitat 06: Espera wait

### 1. Per què s'atura l'execució al cap d'un temps?
Quan no queda lloc disponible els assistents que volen fer una reserva
entren al wait dins de ferReserva i es queden esperant fins que algú
els desperti, per altra part un assistent que ja té reserva també pot tornar a reservar així que també pot acabar esperant.

Amb el temps, els 10 assistents acaben en wait, com que només
cancelaReserva crida a notifyAll i ja no hi ha cap fil despert per
cancel·lar ningú desperta als altres. Tots queden esperant a que algú els avisi i
cosa que mai passarà. Això és un bloqueig anomenat deadlock i per això és que l'execució s'atura.

### 2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

a) En aquest cas com que es fan més reserves que cancel·lacions (70/30), les places s'omplen molt aviat i els assistents passen a esperar en wait() abans que amb el 50%-50% el que fa que el bloqueig sigui més ràpid.

Codi:
```
import java.util.Random;

public class Assistent extends Thread {

    private Esdeveniment esdeveniment;
    private Random rnd;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
        rnd = new Random();
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (rnd.nextInt(100) < 70) esdeveniment.ferReserva(this);
                else esdeveniment.cancelaReserva(this);
                sleep(rnd.nextInt(1000));
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Sortida:
```
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-4 ha fet una reserva. Places disponibles: 4
Assistent-2 ha fet una reserva. Places disponibles: 3
Assistent-7 ha fet una reserva. Places disponibles: 2
Assistent-8 ha fet una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 ha cancel·lat una reserva. Places disponibles: 1
Assistent-6 ha fet una reserva. Places disponibles: 0
Assistent-6 ha cancel·lat una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-5 ha cancel·lat una reserva. Places disponibles: 1
Assistent-4 ha fet una reserva. Places disponibles: 0
```


b) En aquest cas es cancel·la més del que es reserva (30/70) i surten molts missatges de reserva inexistent, ja que la majoria d'assistents intenten cancel·lar sense tenir la reserva. Encara que així les places arriben a 0 igualment, perquè les cancel·lacions que fallen no alliberen cap plaça. Quan hi ha 0 places, els assistents que intenten reservar es queden en wait(). A la sortida es veu que al final només l'Assistent-1 continua intentant cancel·lar, mentre els altres ja estan esperant. Quan aquest també intenti reservar, l'execució s'aturarà igual que amb el 50%-50%, tot i que pot trigar més.

Codi:
```
import java.util.Random;

public class Assistent extends Thread {

    private Esdeveniment esdeveniment;
    private Random rnd;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
        rnd = new Random();
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (rnd.nextInt(100) < 30) esdeveniment.ferReserva(this);
                else esdeveniment.cancelaReserva(this);
                sleep(rnd.nextInt(1000));
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Sortida:
```
Assistent-3 ha fet una reserva. Places disponibles: 4
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-5 ha fet una reserva. Places disponibles: 3
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-7 ha fet una reserva. Places disponibles: 2
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-3 ha cancel·lat una reserva. Places disponibles: 3
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-1 ha fet una reserva. Places disponibles: 2
Assistent-6 ha fet una reserva. Places disponibles: 1
Assistent-1 ha fet una reserva. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 ha cancel·lat una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 ha cancel·lat una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 ha cancel·lat una reserva. Places disponibles: 1
Assistent-4 ha fet una reserva. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 ha cancel·lat una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 ha cancel·lat una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-3 ha cancel·lat una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-5 ha cancel·lat una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-5 ha cancel·lat una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-5 ha cancel·lat una reserva. Places disponibles: 1
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-8 ha cancel·lat una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-2 ha cancel·lat una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

### 3. Perquè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
Amb una sola variable ja podriem saber quantes places queden, però no
qui ha fet la reserva d'aquesta. El mètode cancelaReserva ha de comprovar que
l'assistent realment tingui una reserva: si no la té no la podrà cancel·lar
i donara error. Amb un comptador un assistent sense reserva
que cancel·lés faria es sumaria i hi hauria més places de les que n'hi ha cosa que és impossible. Aquesta llista permet saber concretament qui té reserva i evita el seguent error.