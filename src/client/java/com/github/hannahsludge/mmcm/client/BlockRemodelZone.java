package com.github.hannahsludge.mmcm.client;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BlockRemodelZone {
    public static final Codec<BlockRemodelZone> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockPos.CODEC.fieldOf("start_pos").forGetter(BlockRemodelZone::getStartPos),
            BlockPos.CODEC.fieldOf("end_pos").forGetter(BlockRemodelZone::getEndPos),
            Codec.unboundedMap(Identifier.CODEC, Identifier.CODEC).fieldOf("block_models").forGetter(BlockRemodelZone::getBlockModels)
    ).apply(instance, BlockRemodelZone::new));



    private final BlockPos startPos;
    private final BlockPos endPos;
    private final Map<Identifier, Identifier> blockModels;


    public BlockRemodelZone(BlockPos startPos, BlockPos endPos, Map<Identifier, Identifier> blockModels) {
        this.startPos = startPos;
        this.endPos = endPos;
        this.blockModels = blockModels;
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
}
