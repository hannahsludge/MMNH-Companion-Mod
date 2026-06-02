package com.github.hannahsludge.mmcm.client;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

import java.util.*;

public class BlockRemodelZone {
    public static final Codec<BlockRemodelZone> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockPos.CODEC.fieldOf("start_pos").forGetter(BlockRemodelZone::getStartPos),
            BlockPos.CODEC.fieldOf("end_pos").forGetter(BlockRemodelZone::getEndPos),
            Codec.unboundedMap(Identifier.CODEC, Identifier.CODEC).fieldOf("block_models").forGetter(BlockRemodelZone::getBlockModels),
            Codec.string(0, 255).optionalFieldOf("player_list_header_must_contain").forGetter(BlockRemodelZone::getRequiredPlayerListText),
            Codec.string(0, 255).optionalFieldOf("sidebar_must_contain").forGetter(BlockRemodelZone::getRequiredSidebarText)
    ).apply(instance, BlockRemodelZone::new));



    private final BlockPos startPos;
    private final BlockPos endPos;
    private final Map<Identifier, Identifier> blockModels;
    private final Optional<String>  requiredPlayerListText;
    private final Optional<String> requiredSidebarText;


    public BlockRemodelZone(BlockPos startPos, BlockPos endPos, Map<Identifier, Identifier> blockModels, Optional<String> plt, Optional<String> sbt) {
        this.startPos = startPos;
        this.endPos = endPos;
        this.blockModels = blockModels;
        this.requiredPlayerListText = plt;
        this.requiredSidebarText = sbt;
    }
    public BlockPos getStartPos() {
        return startPos;
    }

    public BlockPos getEndPos() {
        return endPos;
    }

    public Map<Identifier, Identifier> getBlockModels() {
        return blockModels;
    }

    public Optional<String> getRequiredPlayerListText() {
        return requiredPlayerListText;
    }
    public Optional<String> getRequiredSidebarText() {
        return requiredSidebarText;
    }
}
