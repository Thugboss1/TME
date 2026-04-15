// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.definitions;

import java.util.Optional;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import appeng.api.definitions.ITileDefinition;

public class ThETileDefinition extends ThEBlockDefinition implements ITileDefinition
{
    private Class<? extends TileEntity> tile;
    
    public ThETileDefinition(final Class<? extends TileEntity> tile, final Block block, final Item item) {
        super(block, item);
        this.tile = tile;
    }
    
    public Optional<? extends Class<? extends TileEntity>> maybeEntity() {
        return Optional.of(this.tile);
    }
}
