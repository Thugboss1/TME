// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.VampirismMod;
import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import de.teamlapen.vampirism.api.EnumStrength;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IItemWithTier;

public class ItemHolyWaterBottle extends VampirismItem implements IItemWithTier
{
    public static final String regName = "holy_water_bottle";
    
    public ItemHolyWaterBottle(final String regName) {
        super(regName);
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final TIER t = this.getTier(stack);
        if (t != TIER.NORMAL) {
            tooltip.add(TextFormatting.AQUA + UtilLib.translate("text.vampirism.item_tier." + t.name().toLowerCase()));
        }
    }
    
    public ItemStack getStack(final TIER tier) {
        return this.setTier(new ItemStack((Item)this), tier);
    }
    
    public EnumStrength getStrength(final TIER tier) {
        switch (tier) {
            case NORMAL: {
                return EnumStrength.WEAK;
            }
            case ENHANCED: {
                return EnumStrength.MEDIUM;
            }
            case ULTIMATE: {
                return EnumStrength.STRONG;
            }
            default: {
                return EnumStrength.NONE;
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final TIER t : TIER.values()) {
                items.add((Object)this.setTier(new ItemStack((Item)this), t));
            }
        }
    }
    
    @Override
    public TIER getTier(@Nonnull final ItemStack stack) {
        final NBTTagCompound tag = UtilLib.checkNBT(stack);
        if (tag.func_74764_b("tier")) {
            try {
                return TIER.valueOf(tag.func_74779_i("tier"));
            }
            catch (final IllegalArgumentException e) {
                VampirismMod.log.e("HolyWaterBottle", e, "Unknown item tier %s", tag.func_74779_i("tier"));
            }
        }
        return TIER.NORMAL;
    }
    
    @Nonnull
    @Override
    public ItemStack setTier(@Nonnull final ItemStack stack, final TIER tier) {
        final NBTTagCompound tag = UtilLib.checkNBT(stack);
        tag.func_74778_a("tier", tier.name());
        return stack;
    }
}
