package ru.robo.cccode;

import net.fabricmc.api.ModInitializer;

public class CCCode implements ModInitializer {

    @Override
    public void onInitialize() {
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
    }
}
