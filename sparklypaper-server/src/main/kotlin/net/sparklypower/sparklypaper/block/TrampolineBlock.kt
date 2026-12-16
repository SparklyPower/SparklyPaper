package net.sparklypower.sparklypaper.block

import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.sparklypower.sparklypaper.block.entity.PersistentDataBlockEntity

class TrampolineBlock(properties: BlockBehaviour.Properties) : Block(properties), EntityBlock {
    override fun newBlockEntity(worldPosition: BlockPos, blockState: BlockState) = PersistentDataBlockEntity(worldPosition, blockState)
}
