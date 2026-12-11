package com.entdes;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class GestorTasquesTest {

    private GestorTasques gestor;

    @Before
    public void prepararGestor() {
        gestor = new GestorTasques();
        gestor.afegirTasca("Primera");
    }

    @Test
    public void afegirTascaValidaLaIncorporaALaLlista() {
        assertTrue(gestor.afegirTasca("Segona"));
        assertEquals(2, gestor.llistarTasques().size());
        assertEquals("Segona", gestor.llistarTasques().get(1).getDescripcio());
    }

    @Test
    public void afegirTascaAmbDescripcioBuidaNoModificaLaLlista() {
        assertFalse(gestor.afegirTasca("  "));
        assertEquals(1, gestor.llistarTasques().size());
    }

    @Test
    public void afegirTascaAmbDescripcioNullNoModificaLaLlista() {
        assertFalse(gestor.afegirTasca(null));
        assertEquals(1, gestor.llistarTasques().size());
    }

    @Test
    public void completarTascaValidaLaMarcaComCompletada() {
        assertTrue(gestor.completarTasca(1));
        assertTrue(gestor.llistarTasques().get(0).isCompletada());
    }

    @Test
    public void completarTascaAmbNumeroInvalidNoModificaLaTasca() {
        assertFalse(gestor.completarTasca(0));
        assertFalse(gestor.llistarTasques().get(0).isCompletada());
    }

    @Test
    public void canviarPrioritatValidaActualitzaLaTasca() {
        assertTrue(gestor.canviarPrioritat(1, "Alta"));
        assertEquals("Alta", gestor.llistarTasques().get(0).getPrioritat());
    }

    @Test
    public void canviarPrioritatBuidaNoModificaLaTasca() {
        assertFalse(gestor.canviarPrioritat(1, " "));
        assertEquals("Mitjana", gestor.llistarTasques().get(0).getPrioritat());
    }

    @Test
    public void canviarPrioritatNullNoModificaLaTasca() {
        assertFalse(gestor.canviarPrioritat(1, null));
        assertEquals("Mitjana", gestor.llistarTasques().get(0).getPrioritat());
    }

    @Test
    public void canviarPrioritatAmbNumeroInvalidNoModificaLaTasca() {
        assertFalse(gestor.canviarPrioritat(2, "Alta"));
        assertEquals("Mitjana", gestor.llistarTasques().get(0).getPrioritat());
    }

    @Test
    public void eliminarTascaValidaLaRetornaILaTreuDeLaLlista() {
        assertEquals("Primera", gestor.eliminarTasca(1).getDescripcio());
        assertTrue(gestor.llistarTasques().isEmpty());
    }

    @Test
    public void eliminarTascaAmbNumeroInvalidNoModificaLaLlista() {
        assertNull(gestor.eliminarTasca(2));
        assertEquals(1, gestor.llistarTasques().size());
        assertEquals("Primera", gestor.llistarTasques().get(0).getDescripcio());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void laLlistaNoEsPotModificarDirectament() {
        gestor.llistarTasques().add(new Tasca("Externa"));
    }
}