package com.github.hannahsludge.mmcm.client;

import net.fabricmc.fabric.api.client.model.loading.v1.*;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class BlockModelLoadingPlugin implements PreparableModelLoadingPlugin<List<Identifier>> {

    @Override
    public void initialize(List<Identifier> data, ModelLoadingPlugin.@NonNull Context pluginContext) {
        MiningMastersCompanionClient.extraModelKeys.clear();
        for (Identifier modelIdentifier : data) {
            ExtraModelKey<BlockStateModel> key = ExtraModelKey.create(modelIdentifier::toString);
            pluginContext.addModel(key, SimpleUnbakedExtraModel.blockStateModel(modelIdentifier));
            MiningMastersCompanionClient.extraModelKeys.put(modelIdentifier, key);
        }
    }
}
