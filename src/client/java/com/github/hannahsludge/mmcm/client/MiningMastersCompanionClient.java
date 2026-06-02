package com.github.hannahsludge.mmcm.client;

import com.github.hannahsludge.mcmm.MiningMastersCompanionMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ExtraModelKey;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class MiningMastersCompanionClient implements ClientModInitializer {
	public static List<BlockRemodelZone> remodelZoneList = new ArrayList<>();
	public static Map<Identifier, ExtraModelKey<BlockStateModel>> extraModelKeys = new HashMap<>();

	@Override
	public void onInitializeClient() {
		PreparableModelLoadingPlugin.register(new BlockModelDataLoader(), new BlockModelLoadingPlugin());
	}

}