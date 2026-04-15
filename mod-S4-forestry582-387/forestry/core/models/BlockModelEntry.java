// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.IBakedModel;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class BlockModelEntry
{
    public final ModelResourceLocation blockModelLocation;
    @Nullable
    public final ModelResourceLocation itemModelLocation;
    public final IBakedModel model;
    public final boolean addStateMapper;
    public final Block block;
    
    public BlockModelEntry(final ModelResourceLocation blockModelLocation, final ModelResourceLocation itemModelLocation, final IBakedModel model, final Block block) {
        this(blockModelLocation, itemModelLocation, model, block, true);
    }
    
    public BlockModelEntry(final ModelResourceLocation blockModelLocation, @Nullable final ModelResourceLocation itemModelLocation, final IBakedModel model, final Block block, final boolean addStateMapper) {
        this.blockModelLocation = blockModelLocation;
        this.itemModelLocation = itemModelLocation;
        this.model = model;
        this.block = block;
        this.addStateMapper = addStateMapper;
    }
}
