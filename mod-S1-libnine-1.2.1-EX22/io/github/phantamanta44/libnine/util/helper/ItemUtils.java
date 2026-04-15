// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import io.github.phantamanta44.libnine.item.L9ItemSubs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import net.minecraft.item.ItemStack;

public class ItemUtils
{
    public static final short WILDCARD_META = Short.MAX_VALUE;
    
    public static boolean matchesWithWildcard(final ItemStack a, final ItemStack b) {
        return a.func_77973_b().equals(b.func_77973_b()) && (a.func_77960_j() == 32767 || b.func_77960_j() == 32767 || a.func_77960_j() == b.func_77960_j()) && !(a.func_77942_o() ? (!b.func_77942_o() || !b.func_77978_p().equals((Object)a.func_77978_p())) : b.func_77942_o());
    }
    
    public static IDisplayableMatcher<ItemStack> matchesWithWildcard(final ItemStack stack) {
        return IDisplayableMatcher.of(() -> {
            ItemStack itemStack = null;
            if (stack.func_77960_j() == 32767) {
                new(net.minecraft.item.ItemStack.class)();
                new ItemStack(stack.func_77973_b(), stack.func_190916_E(), 0);
            }
            else {
                itemStack = stack;
            }
            return itemStack;
        }, s -> matchesWithWildcard(stack, s));
    }
    
    public static String getColouredName(final ItemStack stack) {
        return stack.func_77973_b().getForgeRarity(stack).getColor() + stack.func_82833_r();
    }
    
    public static String getUnlocalizedBlockName(final WorldBlockPos pos) {
        final ItemStack stack = pos.getBlock().getPickBlock(pos.getBlockState(), (RayTraceResult)null, pos.getWorld(), pos.getPos(), (EntityPlayer)null);
        return stack.func_77977_a();
    }
    
    public static String getLocalizedBlockName(final WorldBlockPos pos) {
        final ItemStack stack = pos.getBlock().getPickBlock(pos.getBlockState(), (RayTraceResult)null, pos.getWorld(), pos.getPos(), (EntityPlayer)null);
        return stack.func_77973_b().func_77653_i(stack);
    }
    
    public static String getColouredBlockName(final WorldBlockPos pos) {
        return getColouredName(pos.getBlock().getPickBlock(pos.getBlockState(), (RayTraceResult)null, pos.getWorld(), pos.getPos(), (EntityPlayer)null));
    }
    
    public static String getLocalizedSubName(final L9ItemSubs item, final int meta) {
        return I18n.func_74838_a(String.format("item.%s%d.name", item.getRegistryName(), meta));
    }
    
    public static NBTTagCompound getOrCreateTag(final ItemStack stack) {
        NBTTagCompound tag = stack.func_77978_p();
        if (tag == null) {
            stack.func_77982_d(tag = new NBTTagCompound());
        }
        return tag;
    }
    
    @SideOnly(Side.CLIENT)
    public static void getStackTooltip(final ItemStack stack, final List<String> tooltip, @Nullable final EntityPlayer player, final ITooltipFlag tooltipFlags) {
        final List<String> itemTooltip = stack.func_82840_a(player, tooltipFlags);
        if (itemTooltip.isEmpty()) {
            tooltip.add(stack.func_77973_b().getForgeRarity(stack).getColor() + stack.func_82833_r());
            return;
        }
        final Iterator<String> iter = itemTooltip.iterator();
        tooltip.add(stack.func_77973_b().getForgeRarity(stack).getColor() + iter.next());
        while (iter.hasNext()) {
            tooltip.add(TextFormatting.GRAY + iter.next());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void getStackTooltip(final ItemStack stack, final List<String> tooltip, final ITooltipFlag tooltipFlags) {
        getStackTooltip(stack, tooltip, (EntityPlayer)Minecraft.func_71410_x().field_71439_g, tooltipFlags);
    }
    
    public static ItemStack getItemForBlock(final IBlockState state) {
        final Block block = state.func_177230_c();
        final Item item = Item.func_150898_a(block);
        return new ItemStack(item, 1, item.func_77647_b(block.func_176201_c(state)));
    }
}
