// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import com.jaquadro.minecraft.storagedrawers.block.BlockStandardDrawers;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawersStandard;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemDrawers extends ItemBlock
{
    public ItemDrawers(final Block block) {
        super(block);
        this.func_77656_e(0);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            return false;
        }
        final TileEntityDrawers tile = (TileEntityDrawers)world.func_175625_s(pos);
        if (tile != null) {
            if (side != EnumFacing.UP && side != EnumFacing.DOWN) {
                tile.setDirection(side.ordinal());
            }
            if (tile instanceof TileEntityDrawersStandard) {
                if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("tile")) {
                    tile.readFromPortableNBT(stack.func_77978_p().func_74775_l("tile"));
                }
                if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("material")) {
                    tile.setMaterial(stack.func_77978_p().func_74779_i("material"));
                }
                tile.setIsSealed(false);
            }
            if (StorageDrawers.config.cache.defaultQuantify) {
                final IDrawerAttributes attributes = tile.getDrawerAttributes();
                if (attributes instanceof IDrawerAttributesModifiable) {
                    ((IDrawerAttributesModifiable)attributes).setIsShowingQuantity(true);
                }
            }
        }
        return true;
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemStack, @Nullable final World world, final List<String> list, final ITooltipFlag advanced) {
        if (itemStack.func_77942_o() && itemStack.func_77978_p().func_74764_b("material")) {
            final String key = itemStack.func_77978_p().func_74779_i("material");
            list.add(I18n.func_135052_a("storagedrawers.material", new Object[] { I18n.func_135052_a("storagedrawers.material." + key, new Object[0]) }));
        }
        list.add(I18n.func_135052_a("storagedrawers.drawers.description", new Object[] { this.getCapacityForBlock(itemStack) }));
        if (itemStack.func_77942_o() && itemStack.func_77978_p().func_74764_b("tile")) {
            list.add(ChatFormatting.YELLOW + I18n.func_135052_a("storagedrawers.drawers.sealed", new Object[0]));
        }
    }
    
    private int getCapacityForBlock(@Nonnull final ItemStack itemStack) {
        final ConfigManager config = StorageDrawers.config;
        final Block block = Block.func_149634_a(itemStack.func_77973_b());
        if (block instanceof BlockStandardDrawers) {
            final EnumBasicDrawer info = EnumBasicDrawer.byMetadata(itemStack.func_77960_j());
            switch (info) {
                case FULL1: {
                    return config.getBlockBaseStorage("fulldrawers1");
                }
                case FULL2: {
                    return config.getBlockBaseStorage("fulldrawers2");
                }
                case FULL4: {
                    return config.getBlockBaseStorage("fulldrawers4");
                }
                case HALF2: {
                    return config.getBlockBaseStorage("halfdrawers2");
                }
                case HALF4: {
                    return config.getBlockBaseStorage("halfdrawers4");
                }
                default: {
                    return 0;
                }
            }
        }
        else {
            if (block == ModBlocks.compDrawers) {
                return config.getBlockBaseStorage("compDrawers");
            }
            return 0;
        }
    }
}
