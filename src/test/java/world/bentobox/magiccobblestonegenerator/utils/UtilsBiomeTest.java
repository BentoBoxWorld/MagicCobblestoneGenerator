package world.bentobox.magiccobblestonegenerator.utils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.bukkit.NamespacedKey;
import org.bukkit.block.Biome;
import org.junit.jupiter.api.Test;

import world.bentobox.magiccobblestonegenerator.CommonTestSetup;

/**
 * Tests for the biome groups used by the biome filters.
 */
class UtilsBiomeTest extends CommonTestSetup {

    @Test
    void testIsCaveBiome() {
        assertTrue(Utils.isCaveBiome(Biome.LUSH_CAVES));
        assertTrue(Utils.isCaveBiome(Biome.DRIPSTONE_CAVES));
        assertFalse(Utils.isCaveBiome(Biome.PLAINS));
    }

    @Test
    void testIsCaveBiomeIceCaves() {
        // Ice Caves (26.4) is not in the test server's API, so a mock stands in for it.
        Biome iceCaves = mock(Biome.class);
        when(iceCaves.getKey()).thenReturn(NamespacedKey.minecraft("ice_caves"));
        assertTrue(Utils.isCaveBiome(iceCaves));
    }
}
