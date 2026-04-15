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

public class BlockLivingrockWall extends BlockModWall
{
    public BlockLivingrockWall() {
        super(ModBlocks.livingrock, 0);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerCustomItemblock((Block)this, "livingrock_wall");
    }
}
