package com.github.hannahsludge.mmcm.client.mixin;

import com.github.hannahsludge.mmcm.client.BlockRemodelZone;
import com.github.hannahsludge.mmcm.client.MiningMastersCompanionClient;
import com.github.hannahsludge.mmcm.client.Utils;
import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.github.hannahsludge.mmcm.client.MiningMastersCompanionClient.extraModelKeys;

@Mixin(TerrainParticle.class)
public class TerrainParticleMixin {

    @Inject(method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V", at = @At("TAIL"))
    private void changeParticle(ClientLevel clientLevel, double d, double e, double f, double g, double h, double i, BlockState blockState, BlockPos blockPos, CallbackInfo ci) {
        for (BlockRemodelZone zone : MiningMastersCompanionClient.remodelZoneList) {
            if (Utils.blockPosIsBetween(blockPos, zone.getStartPos(), zone.getEndPos())) {
                Identifier blockIdentifier = blockState.getBlockHolder().unwrapKey().get().identifier();
                if (zone.getBlockModels().containsKey(blockIdentifier)) {
                    var fabricModelManager = (FabricBakedModelManager) Minecraft.getInstance().getModelManager();
                    var modelIdentifier = zone.getBlockModels().get(blockIdentifier);
                    if (extraModelKeys.containsKey(modelIdentifier)) {
                        var model = fabricModelManager.getModel(extraModelKeys.get(modelIdentifier));
                        ((SingleQuadParticleAccessor)(Object)this).setSpriteAccessor(model.particleIcon());
                    }
                }
            }
        }
    }
}
