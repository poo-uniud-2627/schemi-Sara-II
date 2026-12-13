// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    private static final int[][] LINEE = {
        {0, 0, 0, 1, 0, 2}, {1, 0, 1, 1, 1, 2}, {2, 0, 2, 1, 2, 2},
        {0, 0, 1, 0, 2, 0}, {0, 1, 1, 1, 2, 1}, {0, 2, 1, 2, 2, 2},
        {0, 0, 1, 1, 2, 2}, {0, 2, 1, 1, 2, 0}
    };

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno mio = partita.getTurno();
        Segno avversario = mio.altro();

        Mossa primaValida = null;

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) {
                            continue;
                        }

                        Mossa m = new Mossa(rg, cg, r, c);
                        if (primaValida == null) {
                            primaValida = m;
                        }

                        if (vincePiccoloConMossa(partita, m, mio)
                                && vinceGrandeConMossa(partita, m, mio)) {
                            return m;
                        }
                    }
                }
            }
        }

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) {
                            continue;
                        }

                        Mossa m = new Mossa(rg, cg, r, c);
                        if (vincePiccoloConMossa(partita, m, mio)) {
                            return m;
                        }
                    }
                }
            }
        }

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) {
                            continue;
                        }

                        Mossa m = new Mossa(rg, cg, r, c);
                        if (completaTrisPiccolo(partita, m, avversario)) {
                            return m;
                        }
                    }
                }
            }
        }

        return primaValida;
    }

    private boolean vincePiccoloConMossa(UltimateTris partita, Mossa m, Segno segno) {
        for (int[] linea : LINEE) {
            boolean completa = true;

            for (int i = 0; i < 6; i += 2) {
                int r = linea[i];
                int c = linea[i + 1];

                if (r == m.riga() && c == m.colonna()) {
                    continue; // questa è la casella che si sta ipotizzando di giocare
                }
                if (partita.get(m.rigaGrande(), m.colonnaGrande(), r, c) != segno) {
                    completa = false;
                    break;
                }
            }

            if (completa) {
                return true;
            }
        }
        return false;
    }

    private boolean vinceGrandeConMossa(UltimateTris partita, Mossa m, Segno segno) {
        for (int[] linea : LINEE) {
            boolean completa = true;

            for (int i = 0; i < 6; i += 2) {
                int r = linea[i];
                int c = linea[i + 1];

                if (r == m.rigaGrande() && c == m.colonnaGrande()) {
                    if (!vincePiccoloConMossa(partita, m, segno)) {
                        completa = false;
                        break;
                    }
                } else if (partita.getVincitore(r, c) != segno) {
                    completa = false;
                    break;
                }
            }

            if (completa) {
                return true;
            }
        }
        return false;
    }

    private boolean completaTrisPiccolo(UltimateTris partita, Mossa m, Segno avversario) {
        for (int[] linea : LINEE) {
            boolean completa = true;
            boolean contieneCasella = false;

            for (int i = 0; i < 6; i += 2) {
                int r = linea[i];
                int c = linea[i + 1];

                if (r == m.riga() && c == m.colonna()) {
                    contieneCasella = true;
                } else if (partita.get(m.rigaGrande(), m.colonnaGrande(), r, c) != avversario) {
                    completa = false;
                    break;
                }
            }

            if (completa && contieneCasella) {
                return true;
            }
        }
        return false;
    }
}

