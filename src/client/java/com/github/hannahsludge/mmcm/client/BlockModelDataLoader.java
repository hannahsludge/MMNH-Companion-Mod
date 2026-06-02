package com.github.hannahsludge.mmcm.client;

import com.github.hannahsludge.mcmm.MiningMastersCompanionMod;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import org.jspecify.annotations.NonNull;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

import static java.util.concurrent.CompletableFuture.supplyAsync;

public class BlockModelDataLoader implements PreparableModelLoadingPlugin.DataLoader<List<Identifier>> {
    @Override
    public @NonNull CompletableFuture<List<Identifier>> load(PreparableReloadListener.SharedState resourceReloaderStore, Executor executor) {
        MiningMastersCompanionClient.remodelZoneList.clear();
        var manager = resourceReloaderStore.resourceManager();
        return CompletableFuture.supplyAsync(() -> {
            List<Identifier> additionalModels = new ArrayList<>();
            for (Identifier id : manager.listResources("block_remodel_zones", path -> path.toString().endsWith(".json")).keySet()) {
                try (InputStream stream = manager.getResource(id).get().open()) {
                    JsonElement element = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
                    BlockRemodelZone blockRemodelZone = BlockRemodelZone.CODEC.parse(JsonOps.INSTANCE, element).getOrThrow();
                    MiningMastersCompanionClient.remodelZoneList.add(blockRemodelZone);
                    MiningMastersCompanionMod.LOGGER.info("Added zone " + id.toString());
                    for (Identifier modelIdentifier : blockRemodelZone.getBlockModels().values()) {
                        if (!additionalModels.contains(modelIdentifier)) {
                            additionalModels.add(modelIdentifier);
                        }
                    }

                } catch (Exception e) {
                    com.github.hannahsludge.mcmm.MiningMastersCompanionMod.LOGGER.error("Error occured while loading resource json " + id.toString(), e);
                }
            }
            return additionalModels;
        });
    }
}
