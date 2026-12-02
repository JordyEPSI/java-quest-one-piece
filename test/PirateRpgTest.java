import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PirateRpgTest {

    // MÉCANISME 1 : CRÉATION DU PERSONNAGE ET ÉTAT

    @Test
    void determinerStyleNominalRetourneBonNom() {
        assertEquals("Épéiste", PirateRpg.determinerStyle(2));
        assertEquals("Paramecia", PirateRpg.determinerStyle(4));
    }

    @Test
    void determinerStyleLimitesEtInvalides() {
        // Limites (1 et 6)
        assertEquals("Haki", PirateRpg.determinerStyle(1));
        assertEquals("Logia", PirateRpg.determinerStyle(6));
        // Invalides (0 et 7)
        assertNull(PirateRpg.determinerStyle(0));
        assertNull(PirateRpg.determinerStyle(7));
    }

    @Test
    void statsInitialesNominalesLimitesEtInvalides() {
        // Nominaux & limites (PV min Sniper 85, PV max Zoan 125)
        assertEquals(85, PirateRpg.getPvMaxInitial(PirateRpg.STYLE_SNIPER));
        assertEquals(125, PirateRpg.getPvMaxInitial(PirateRpg.STYLE_ZOAN));
        // Invalides
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.getPvMaxInitial(null));
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.getAttaqueInitiale("Inconnu"));
    }

    @Test
    void estVivantNominalLimiteEtInvalide() {
        // Nominal
        assertTrue(PirateRpg.estVivant(50));
        // Limites (1 PV = vivant, 0 PV = mort)
        assertTrue(PirateRpg.estVivant(1));
        assertFalse(PirateRpg.estVivant(0));
        // Invalide
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.estVivant(-1));
    }

    // MÉCANISME 2 : COMBAT (AFFINITÉS, DÉGÂTS, PV)

    @Test
    void affiniteAvantageFaiblesseEtNeutre() {
        // Nominaux (avantage x1.5 et faiblesse x0.75)
        assertEquals(1.5, PirateRpg.getMultiplicateurAffinite(PirateRpg.STYLE_HAKI, PirateRpg.STYLE_LOGIA));
        assertEquals(0.75, PirateRpg.getMultiplicateurAffinite(PirateRpg.STYLE_HAKI, PirateRpg.STYLE_ZOAN));
        // Limite (même style -> neutre x1.0)
        assertEquals(1.0, PirateRpg.getMultiplicateurAffinite(PirateRpg.STYLE_LOGIA, PirateRpg.STYLE_LOGIA));
        // Invalide
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.getMultiplicateurAffinite(null, PirateRpg.STYLE_HAKI));
    }

    @Test
    void calculerDegatsNominalLimiteEtInvalide() {
        // Nominal (25 * 1.5 = 37.5 -> arrondi à 38)
        assertEquals(38, PirateRpg.calculerDegats(25, PirateRpg.STYLE_EPEISTE, PirateRpg.STYLE_PARAMECIA));
        // Limite (0 attaque -> 0 dégât)
        assertEquals(0, PirateRpg.calculerDegats(0, PirateRpg.STYLE_HAKI, PirateRpg.STYLE_LOGIA));
        // Invalide (attaque négative)
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.calculerDegats(-5, PirateRpg.STYLE_HAKI, PirateRpg.STYLE_LOGIA));
    }

    @Test
    void subirDegatsNominalLimiteEtInvalide() {
        // Nominal (100 - 25 = 75)
        assertEquals(75, PirateRpg.subirDegats(100, 25));
        // Limites (coup fatal exact et dégâts supérieurs bloqués à 0)
        assertEquals(0, PirateRpg.subirDegats(20, 20));
        assertEquals(0, PirateRpg.subirDegats(15, 50));
        // Invalide
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.subirDegats(100, -10));
    }

    // MÉCANISME 3 : INVENTAIRE ET SOINS

    @Test
    void soignerNominalLimiteEtInvalide() {
        // Arrange & Act (Nominal : 40 + 35 = 75 PV)
        int resultatNominal = PirateRpg.soigner(40, 100, PirateRpg.SOIN_ESCARGOPHONE);
        assertEquals(75, resultatNominal);

        // Limite : ne dépasse jamais pvMax (85 + 35 -> plafonné à 100)
        assertEquals(100, PirateRpg.soigner(85, 100, PirateRpg.SOIN_ESCARGOPHONE));

        // Invalide : soin négatif interdit
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.soigner(50, 100, -10));
    }

    @Test
    void utiliserObjetNominalLimiteEtInvalide() {
        // Nominal : 5 - 2 = 3
        assertEquals(3, PirateRpg.utiliserObjet(5, 2));
        // Limite : vider exactement le stock (2 - 2 = 0)
        assertEquals(0, PirateRpg.utiliserObjet(2, 2));
        // Invalide : utiliser plus que le stock disponible
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.utiliserObjet(1, 2));
    }

    @Test
    void utiliserObjetStockNegatifLanceException() {
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.utiliserObjet(-1, 1));
    }

    @Test
    void compterTotalObjetsTableauNominalEtVide() {
        // Nominal : {2, 3, 1} -> 6
        int[] inventaire = {2, 3, 1};
        assertEquals(6, PirateRpg.compterTotalObjets(inventaire));

        // Limite : tableau vide -> 0
        int[] inventaireVide = {};
        assertEquals(0, PirateRpg.compterTotalObjets(inventaireVide));
    }

    @Test
    void compterTotalObjetsInvalideLanceException() {
        int[] inventaireNegatif = {2, -1};
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.compterTotalObjets(inventaireNegatif));
        assertThrows(IllegalArgumentException.class, () -> PirateRpg.compterTotalObjets(null));
    }
}