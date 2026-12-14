package com.westeroscraft.schematicbrush;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.MaskingExtent;
import com.sk89q.worldedit.function.mask.BlockTypeMask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockTypes;

/**
 * Passes on block changes only where the destination is currently air.
 */
public class AirOnlyExtent extends MaskingExtent {
  public AirOnlyExtent(Extent extent) {
    super(extent, new BlockTypeMask(extent, BlockTypes.AIR));
  }

  /**
   * FAWE adds this coordinate-based setBlock to Extent, and its pastes end up calling it.
   * FAWE's MaskingExtent only checks the mask in setBlock(BlockVector3, block), so without this
   * override every block skips the mask. Plain WorldEdit, which we compile against, has no such
   * method, so this can't be marked @Override; the signature must stay the same as FAWE's.
   */
  public <T extends BlockStateHolder<T>> boolean setBlock(int x, int y, int z, T block) throws WorldEditException {
    return setBlock(BlockVector3.at(x, y, z), block);
  }
}
