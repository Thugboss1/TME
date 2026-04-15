// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockFluxDistiller extends ItemBlock
{
    public ItemBlockFluxDistiller(final Block block) {
        super(block);
        this.func_185043_a(new ResourceLocation("thaumicwonders", "flux"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                return (float)ItemBlockFluxDistiller.this.getCharge(stack);
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final int charge = this.getCharge(stack);
        tooltip.add(TextFormatting.YELLOW + I18n.func_135052_a("tile.thaumicwonders.flux_distiller.tooltip.flux", new Object[] { charge }));
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean success = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (success && !world.field_72995_K) {
            final int charge = this.getCharge(stack);
            world.func_175656_a(pos, newState.func_177226_a((IProperty)BlockFluxDistiller.CHARGE, (Comparable)charge));
        }
        return success;
    }
    
    protected int getCharge(final ItemStack stack) {
        return stack.func_77942_o() ? stack.func_77978_p().func_74762_e("charge") : 0;
    }
}
