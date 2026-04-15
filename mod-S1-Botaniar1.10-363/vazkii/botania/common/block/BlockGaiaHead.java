// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.block.tile.TileGaiaHead;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.client.render.IModelRegister;
import net.minecraft.block.BlockSkull;

public class BlockGaiaHead extends BlockSkull implements IModelRegister
{
    public BlockGaiaHead() {
        this.setRegistryName(new ResourceLocation("botania", "gaiaHeadBlock"));
        this.func_149663_c("gaiaHeadBlock");
        this.func_149711_c(1.0f);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(ModItems.gaiaHead);
    }
    
    public void getDrops(final NonNullList<ItemStack> ret, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final IBlockState state, final int fortune) {
        if (!(boolean)state.func_177229_b((IProperty)BlockGaiaHead.field_176417_b)) {
            final ItemStack itemstack = new ItemStack(ModItems.gaiaHead, 1);
            final TileEntitySkull tileentityskull = (TileEntitySkull)world.func_175625_s(pos);
            if (tileentityskull != null) {
                ret.add((Object)itemstack);
            }
        }
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return ModItems.gaiaHead;
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    public TileEntity func_149915_a(final World world, final int meta) {
        return (TileEntity)new TileGaiaHead();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockGaiaHead.field_176418_a, (IProperty)BlockGaiaHead.field_176417_b }).func_178441_a());
    }
}
