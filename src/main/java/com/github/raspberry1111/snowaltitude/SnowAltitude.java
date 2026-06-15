package com.github.raspberry1111.snowaltitude;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(SnowAltitude.MODID)
public class SnowAltitude {
    public static final String MODID = "snowaltitude";
    private static final Logger LOGGER = LogUtils.getLogger();

    public SnowAltitude(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
