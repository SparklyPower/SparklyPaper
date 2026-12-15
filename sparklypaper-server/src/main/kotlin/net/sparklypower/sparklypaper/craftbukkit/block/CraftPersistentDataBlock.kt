package net.sparklypower.sparklypaper.craftbukkit.block

import net.sparklypower.sparklypaper.block.entity.PersistentDataBlockEntity
import org.bukkit.Location
import org.bukkit.World
import org.bukkit.craftbukkit.block.CraftBlockEntityState

class CraftPersistentDataBlock : CraftBlockEntityState<PersistentDataBlockEntity> {
    constructor(world: World?, blockEntity: PersistentDataBlockEntity, useSnapshot: Boolean) : super(world, blockEntity, useSnapshot)
    constructor(state: CraftPersistentDataBlock, location: Location?) : super(state, location)

    override fun copy(): CraftPersistentDataBlock {
        return CraftPersistentDataBlock(this, null)
    }

    override fun copy(location: Location): CraftPersistentDataBlock {
        return CraftPersistentDataBlock(this, location)
    }
}