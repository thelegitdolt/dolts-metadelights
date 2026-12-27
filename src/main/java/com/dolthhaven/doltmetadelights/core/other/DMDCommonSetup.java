package com.dolthhaven.doltmetadelights.core.other;

import com.dolthhaven.doltmetadelights.integration.DMDFRespiteIntegration;
import com.dolthhaven.doltmetadelights.utils.Consts;

public class DMDCommonSetup {
    public static void register() {
        if (Consts.FR.loaded()) {
            DMDFRespiteIntegration.registerKettleMaps();
        }
    }
}
