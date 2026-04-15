// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fml.common.Optional;
import mekanism.common.integration.multipart.MultipartMekanism;
import mcmultipart.api.multipart.IMultipart;
import mekanism.common.util.LangUtils;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import mekanism.common.tile.TileEntityGlowPanel;
import mekanism.api.EnumColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.Block;

public class ItemBlockGlowPanel extends ItemBlockMultipartAble
{
    public Block metaBlock;
    
    public ItemBlockGlowPanel(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Override
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        if (stack.func_77952_i() >= EnumColor.DYES.length) {
            return false;
        }
        final boolean place = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state);
        if (place) {
            final TileEntityGlowPanel tileEntity = (TileEntityGlowPanel)world.func_175625_s(pos);
            final EnumColor col = EnumColor.DYES[stack.func_77952_i()];
            final BlockPos pos2 = pos.func_177972_a(side.func_176734_d());
            if (world.isSideSolid(pos2, side)) {
                tileEntity.setOrientation(side.func_176734_d());
            }
            tileEntity.setColour(col);
            if (!world.field_72995_K) {
                Mekanism.packetHandler.sendUpdatePacket(tileEntity);
            }
        }
        return place;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> listToAddTo) {
        if (this.func_194125_a(tab)) {
            for (final EnumColor color : EnumColor.DYES) {
                listToAddTo.add((Object)new ItemStack((Item)this, 1, color.getMetaValue()));
            }
        }
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final int itemDamage = stack.func_77952_i();
        if (itemDamage >= EnumColor.DYES.length) {
            return "Invalid Damage: " + itemDamage;
        }
        final EnumColor colour = EnumColor.DYES[itemDamage];
        if (LangUtils.canLocalize(this.func_77667_c(stack) + "." + colour.dyeName)) {
            return LangUtils.localize(this.func_77667_c(stack) + "." + colour.dyeName);
        }
        String colourName;
        if (colour == EnumColor.BLACK) {
            colourName = EnumColor.DARK_GREY + colour.getDyeName();
        }
        else {
            colourName = colour.getDyedName();
        }
        return colourName + " " + super.func_77653_i(stack);
    }
    
    public boolean func_77629_n_() {
        return true;
    }
    
    @Optional.Method(modid = "mcmultipart")
    @Override
    protected IMultipart getMultiPart() {
        return (IMultipart)MultipartMekanism.GLOWPANEL_MP;
    }
}
