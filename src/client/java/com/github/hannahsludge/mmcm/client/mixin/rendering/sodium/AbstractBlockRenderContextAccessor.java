package com.github.hannahsludge.mmcm.client.mixin.sodium;

import net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractBlockRenderContext.class)
public interface AbstractBlockRenderContextAccessor {
    @Accessor("random")
    public RandomSource getRandom();
    @Accessor("level")
    public BlockAndTintGetter getLevel();
    @Accessor("defaultRenderType")
    public void setDefaultRenderType(ChunkSectionLayer type);
}
