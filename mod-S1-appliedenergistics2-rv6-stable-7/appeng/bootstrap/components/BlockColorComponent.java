// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.Block;

public class BlockColorComponent implements IInitComponent
{
    private final Block block;
    private final IBlockColor blockColor;
    
    public BlockColorComponent(final Block block, final IBlockColor blockColor) {
        this.block = block;
        this.blockColor = blockColor;
    }
    
    @Override
    public void initialize(final Side side) {
        Minecraft.func_71410_x().func_184125_al().func_186722_a(this.blockColor, new Block[] { this.block });
    }
}
