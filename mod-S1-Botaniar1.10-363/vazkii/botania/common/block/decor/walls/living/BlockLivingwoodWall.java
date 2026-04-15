// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.walls.living;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.block.SoundType;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.decor.walls.BlockModWall;

public class BlockLivingwoodWall extends BlockModWall
{
    public BlockLivingwoodWall() {
        super(ModBlocks.livingwood, 0);
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerCustomItemblock((Block)this, "livingwood_wall");
    }
}
