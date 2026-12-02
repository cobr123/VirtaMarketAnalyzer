package ru.VirtaMarketAnalyzer.parser;

import org.junit.jupiter.api.Test;
import ru.VirtaMarketAnalyzer.data.UnitType;
import ru.VirtaMarketAnalyzer.main.Wizard;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServiceInitParserTest {

    @Test
    void getServiceUnitTypesTest() throws Exception {
        final List<UnitType> unitTypesRu = ServiceInitParser.getServiceUnitTypes(Wizard.host, "olga");
        final List<UnitType> unitTypesEn = ServiceInitParser.getServiceUnitTypes(Wizard.host_en, "olga");
        assertFalse(unitTypesRu.isEmpty());
        assertFalse(unitTypesEn.isEmpty());
        assertEquals(unitTypesRu.size(), unitTypesEn.size());
        assertEquals(unitTypesRu.size(), 8);
        assertFalse(unitTypesRu.getFirst().specializations().isEmpty());
        assertFalse(unitTypesEn.getFirst().specializations().isEmpty());
        assertFalse(unitTypesRu.getFirst().specializations().getFirst().rawMaterials().isEmpty());
        assertFalse(unitTypesEn.getFirst().specializations().getFirst().rawMaterials().isEmpty());
    }
}