package com.github.raspberry1111.snowaltitude;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = SnowAltitude.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    private static final ModConfigSpec.DoubleValue SNOW_TEMPERATURE = BUILDER.comment("Temperature at which above it rains and below it snows")
            .comment("If you want a specific biome to start snowing at a certain temperature, use this formula: snowTemperature = baseBiomeTemperature - (targetHeight - snowLevel) / 800")
            .comment("Where the baseBiomeTemperature is the temperature from the biome.json, targetHeight is the y level you want the snow to be able to spawn, and snowLevel is y = 80").defineInRange("snowTemperature", 0.15, 0,1.0);
    static final ModConfigSpec SPEC = BUILDER.build();

    public static double snowTemperature;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        snowTemperature = SNOW_TEMPERATURE.getAsDouble();
    }
}
