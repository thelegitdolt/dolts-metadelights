package com.dolthhaven.doltmetadelights.integration;

import com.dolthhaven.doltmetadelights.core.registry.DMDFluids;
import com.dolthhaven.doltmetadelights.utils.Consts;
import com.farmersrespite.common.block.entity.KettleBlockEntity;

public class DMDFRespiteIntegration {
    public static void registerKettleMaps() {
        KettleBlockEntity.registerFluidMapping(Consts.GINGER_TEA.loc(), DMDFluids.GINGER_TEA_SOURCE.getId());
        KettleBlockEntity.registerFluidMapping(Consts.LAVENDER_TEA.loc(), DMDFluids.LAVENDER_TEA_SOURCE.getId());
    }
}
