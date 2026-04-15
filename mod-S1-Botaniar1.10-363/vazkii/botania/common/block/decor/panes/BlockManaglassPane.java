// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.panes;

import net.minecraft.block.Block;
import vazkii.botania.client.core.handler.ModelHandler;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import vazkii.botania.common.block.ModBlocks;

public class BlockManaglassPane extends BlockModPane
{
    public BlockManaglassPane() {
        super(ModBlocks.manaGlass);
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerCustomItemblock((Block)this, "managlass_pane");
    }
}
