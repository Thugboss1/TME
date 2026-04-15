// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks;

import codechicken.lib.render.item.IItemRenderer;
import codechicken.lib.model.ModelRegistryHelper;
import net.foxmcloud.draconicadditions.client.render.item.RenderItemChaosCrystal;
import net.minecraft.item.Item;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TileChaosCrystal;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.foxmcloud.draconicadditions.items.IChaosItem;
import com.brandon3055.draconicevolution.blocks.ChaosCrystal;

public class ChaosCrystalStable extends ChaosCrystal implements IChaosItem
{
    public ChaosCrystalStable() {
        this.func_149711_c(100.0f);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        final ItemStack stack = new ItemStack((Block)this);
        this.setChaosStable(stack, true);
        list.add((Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        if (this.getChaosInfoStable(stack) != null) {
            tooltip.add(this.getChaosInfoStable(stack));
        }
        super.func_190948_a(stack, player, (List)tooltip, advanced);
    }
    
    public float func_176195_g(final IBlockState blockState, final World world, final BlockPos pos) {
        return 100.0f;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!world.field_72995_K && tile instanceof TileChaosCrystal) {
            final TileChaosCrystal tileCrystal = (TileChaosCrystal)tile;
            if (!this.isChaosStable(stack)) {
                tileCrystal.detonate();
            }
            else {
                tileCrystal.setLockPos();
                tileCrystal.guardianDefeated.value = true;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ModelRegistryHelper.registerItemRenderer(Item.func_150898_a((Block)this), (IItemRenderer)new RenderItemChaosCrystal());
    }
}
