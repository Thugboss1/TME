// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import java.util.function.Function;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import javax.annotation.Nonnull;
import appeng.block.AEBaseTileBlock;
import java.util.Optional;
import appeng.api.definitions.ITileDefinition;

public final class TileDefinition extends BlockDefinition implements ITileDefinition
{
    private final Optional<AEBaseTileBlock> block;
    
    public TileDefinition(@Nonnull final String registryName, final AEBaseTileBlock block, final ItemBlock item) {
        super(registryName, block, item);
        this.block = Optional.ofNullable(block);
    }
    
    @Override
    public Optional<? extends Class<? extends TileEntity>> maybeEntity() {
        return this.block.map((Function<? super AEBaseTileBlock, ? extends Class<? extends TileEntity>>)AEBaseTileBlock::getTileEntityClass);
    }
}
