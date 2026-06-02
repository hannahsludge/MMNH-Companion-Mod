package com.github.hannahsludge.mmcm.client.mixin.vanilla_renderer;


import com.github.hannahsludge.mcmm.MiningMastersCompanionMod;
import com.github.hannahsludge.mmcm.client.BlockRemodelZone;
import com.github.hannahsludge.mmcm.client.MiningMastersCompanionClient;
import com.github.hannahsludge.mmcm.client.Utils;
import com.github.hannahsludge.mmcm.client.mixin.TabListAccessor;
import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.TerrainRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.github.hannahsludge.mmcm.client.MiningMastersCompanionClient.extraModelKeys;

@Mixin(TerrainRenderContext.class)
public class TerrainContextMixin {

    @Inject(method = "bufferModel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/block/model/BlockStateModel;emitQuads(Lnet/fabricmc/fabric/api/renderer/v1/mesh/QuadEmitter;Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/util/RandomSource;Ljava/util/function/Predicate;)V"), cancellable = true)
    public void ChangeModel(BlockStateModel model, BlockState state, BlockPos pos, CallbackInfo ci) {
        var tabListText = ((TabListAccessor)(Object)Minecraft.getInstance().gui.getTabList()).getHeader();
        for (BlockRemodelZone zone : MiningMastersCompanionClient.remodelZoneList) {

            if (!Utils.blockPosIsBetween(pos, zone.getStartPos(), zone.getEndPos())) {
                continue;
            }
            boolean hasTabText = true;
            boolean hasSidebarText = true;
            if (zone.getRequiredPlayerListText().isPresent()) {
                if (!(tabListText != null && tabListText.getString().contains(zone.getRequiredPlayerListText().get()))) {
                    hasTabText = false;
                }
            }
            if (zone.getRequiredSidebarText().isPresent()) {
                hasSidebarText = false;
                for (ScoreHolder holder : Minecraft.getInstance().level.getScoreboard().getTrackedPlayers()) {
                    if (holder.getFeedbackDisplayName().getString().contains(zone.getRequiredSidebarText().get())) {
                        hasSidebarText = true;
                        break;
                    }
                }
            }
            if (!hasTabText && !hasSidebarText) {
                continue;
            }
            Identifier blockIdentifier = state.getBlockHolder().unwrapKey().get().identifier();
            if (zone.getBlockModels().containsKey(blockIdentifier)) {
                var fabricModelManager = (FabricBakedModelManager) Minecraft.getInstance().getModelManager();
                var modelIdentifier = zone.getBlockModels().get(blockIdentifier);
                if (extraModelKeys.containsKey(modelIdentifier)) {
                    model = fabricModelManager.getModel(extraModelKeys.get(modelIdentifier));
                    var blockInfo = ((AbstractTerrainContextAccessorMixin) this).getBlockInfo();
                    model.emitQuads(((RenderContextAccessorMixin) this).invokeGetEmitter(), blockInfo.blockView, pos, state, ((TerrainRenderContextAccessorMixin) this).getRandom(), blockInfo::shouldCullSide);
                    ((TerrainRenderContextAccessorMixin)this).getMatrixStack().popPose();
                    ci.cancel();
                }
            }
        }
    }
}
