package org.novelocity.ccextra;

import net.fabricmc.api.ModInitializer;

public class CCExtra implements ModInitializer {

    @Override
    public void onInitialize() {
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
    }
}
