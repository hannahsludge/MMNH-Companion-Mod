package com.github.hannahsludge.mmcm.client.mixin.vanilla_renderer;

import net.fabricmc.fabric.api.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.AbstractRenderContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractRenderContext.class)
public interface RenderContextAccessorMixin {
    @Invoker("getEmitter")
    QuadEmitter invokeGetEmitter();

}
