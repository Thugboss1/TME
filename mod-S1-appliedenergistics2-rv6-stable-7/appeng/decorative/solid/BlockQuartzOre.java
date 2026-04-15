// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import net.minecraft.item.ItemStack;
import appeng.api.exceptions.MissingDefinitionException;
import appeng.api.AEApi;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseBlock;

public class BlockQuartzOre extends AEBaseBlock
{
    public BlockQuartzOre() {
        super(Material.field_151576_e);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, final Random rand) {
        if (fortune > 0 && Item.func_150898_a((Block)this) != this.func_180660_a(null, rand, fortune)) {
            int j = rand.nextInt(fortune + 2) - 1;
            if (j < 0) {
                j = 0;
            }
            return this.func_149745_a(rand) * (j + 1);
        }
        return this.func_149745_a(rand);
    }
    
    public int func_149745_a(final Random rand) {
        return 1 + rand.nextInt(2);
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
        if (this.func_180660_a(state, rand, fortune) != Item.func_150898_a((Block)this)) {
            return MathHelper.func_76136_a(rand, 2, 5);
        }
        return super.getExpDrop(state, world, pos, fortune);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return AEApi.instance().definitions().materials().certusQuartzCrystal().maybeItem().orElseThrow(() -> new MissingDefinitionException("Tried to access certus quartz crystal, even though they are disabled"));
    }
    
    public int func_180651_a(final IBlockState state) {
        return AEApi.instance().definitions().materials().certusQuartzCrystal().maybeStack(1).orElseThrow(() -> new MissingDefinitionException("Tried to access certus quartz crystal, even though they are disabled")).func_77952_i();
    }
}
