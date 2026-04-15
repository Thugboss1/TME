// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import binnie.core.util.TileUtil;
import binnie.botany.tile.TileCeramic;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.genetics.EnumFlowerColor;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import binnie.botany.CreativeTabBotany;
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import forestry.core.blocks.IColoredBlock;
import net.minecraft.block.Block;

public class BlockCeramic extends Block implements IColoredBlock, IItemModelRegister
{
    public BlockCeramic() {
        super(Material.field_151576_e);
        this.func_149711_c(1.0f);
        this.func_149752_b(5.0f);
        this.setRegistryName("ceramic");
        this.func_149647_a(CreativeTabBotany.INSTANCE);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumFlowerColor c : EnumFlowerColor.values()) {
            manager.registerItemModel(item, c.ordinal());
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, @Nullable final EntityPlayer player, final boolean willHarvest) {
        List<ItemStack> drops = new ArrayList<ItemStack>();
        final TileCeramic ceramic = TileUtil.getTile((IBlockAccess)world, pos, TileCeramic.class);
        if (ceramic != null) {
            drops = Collections.singletonList(ceramic.getStack());
        }
        final boolean hasBeenBroken = world.func_175698_g(pos);
        if (hasBeenBroken && !world.field_72995_K && drops.size() > 0 && (player == null || !player.field_71075_bZ.field_75098_d)) {
            for (final ItemStack drop : drops) {
                func_180635_a(world, pos, drop);
            }
        }
        return hasBeenBroken;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileCeramic();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileCeramic ceramic = TileUtil.getTile((IBlockAccess)worldIn, pos, TileCeramic.class);
        if (ceramic != null) {
            ceramic.setColor(EnumFlowerColor.VALUES[stack.func_77952_i()]);
        }
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (final EnumFlowerColor c : EnumFlowerColor.values()) {
            itemList.add((Object)new ItemStack((Block)this, 1, c.getFlowerColorAllele().getID()));
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileCeramic ceramic = TileUtil.getTile((IBlockAccess)world, pos, TileCeramic.class);
        if (ceramic != null) {
            return ceramic.getStack();
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
        if (world != null && pos != null) {
            final TileCeramic ceramic = TileUtil.getTile(world, pos, TileCeramic.class);
            if (ceramic != null) {
                return ceramic.getColor().getFlowerColorAllele().getColor(false);
            }
        }
        return EnumFlowerColor.get(0).getFlowerColorAllele().getColor(false);
    }
}
