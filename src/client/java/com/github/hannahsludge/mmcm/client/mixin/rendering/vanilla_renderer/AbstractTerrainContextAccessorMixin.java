package com.github.hannahsludge.mmcm.client.mixin.vanilla_renderer;

import net.fabricmc.fabric.impl.client.indigo.renderer.render.AbstractTerrainRenderContext;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.BlockRenderInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractTerrainRenderContext.class)
public interface AbstractTerrainContextAccessorMixin {

    @Accessor("blockInfo")
    public BlockRenderInfo getBlockInfo();
}
