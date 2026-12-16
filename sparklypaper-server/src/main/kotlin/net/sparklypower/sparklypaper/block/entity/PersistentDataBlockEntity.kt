package net.sparklypower.sparklypaper.block.entity

import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityTypes
import net.minecraft.world.level.block.state.BlockState

/**
 * A block entity used so that plugins can store data via the [org.bukkit.persistence.PersistentDataContainer] on the block
 */
class PersistentDataBlockEntity(worldPosition: BlockPos, blockState: BlockState) : BlockEntity(BlockEntityTypes.SPARKLYPOWER_PERSISTENT_DATA_BLOCK, worldPosition, blockState)