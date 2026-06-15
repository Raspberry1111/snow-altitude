package com.github.raspberry1111.snowaltitude.mixin;

import com.github.raspberry1111.snowaltitude.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Biome.class)
public abstract class BiomeMixin {
    @Shadow
    protected abstract float getTemperature(final BlockPos pos);

    /**
     * @author Raspberry1111
     * @reason Change snow altitude temperature calculation
     */
    @Overwrite
    public boolean warmEnoughToRain(final BlockPos pos) {
        return this.getTemperature(pos) >= Config.snowTemperature;
    }
}
