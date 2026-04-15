// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.blocks;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.block.BlockWeb;

public class BlockEctoplasm extends BlockWeb
{
    public BlockEctoplasm() {
        this.func_149713_g(1);
        this.func_149711_c(0.5f);
        this.setRegistryName("ectoplasm");
    }
    
    public int func_149745_a(final Random rand) {
        return (rand.nextInt(5) == 0) ? 1 : 0;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Items.field_151123_aH;
    }
    
    public String func_149739_a() {
        return "extrabees.block.ectoplasm";
    }
}
