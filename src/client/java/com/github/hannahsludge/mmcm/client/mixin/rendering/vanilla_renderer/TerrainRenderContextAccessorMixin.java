package com.github.hannahsludge.mmcm.client.mixin.vanilla_renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.TerrainRenderContext;
import net.minecraft.util.RandomSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TerrainRenderContext.class)
public interface TerrainRenderContextAccessorMixin {

    @Accessor("random")
    RandomSource getRandom();
    @Accessor("matrixStack")
    PoseStack getMatrixStack();

}
