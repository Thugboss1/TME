// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.Enchantment;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.api.items.IItemWithTier;

public class ItemHunterAxe extends VampirismHunterWeapon implements IItemWithTier
{
    private static final String regName = "hunter_axe";
    
    public ItemHunterAxe() {
        super("hunter_axe", Item.ToolMaterial.IRON, 0.37f);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, tooltip, flagIn);
        final TIER tier = this.getTier(stack);
        if (tier != TIER.NORMAL) {
            tooltip.add(TextFormatting.AQUA + UtilLib.translate("text.vampirism.item_tier." + tier.name().toLowerCase()));
        }
        tooltip.add(UtilLib.translateFormatted("text.vampirism.deals_more_damage_to", Math.round((this.getVampireMult(tier) - 1.0f) * 100.0f)) + " " + UtilLib.translate(VReference.VAMPIRE_FACTION.getUnlocalizedNamePlural()));
    }
    
    @Override
    public float getDamageMultiplierForFaction(@Nonnull final ItemStack stack) {
        return this.getVampireMult(this.getTier(stack));
    }
    
    @Override
    public int getMinLevel(@Nonnull final ItemStack stack) {
        return this.getMinLevel(this.getTier(stack));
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
        final NBTTagCompound nbt = UtilLib.checkNBT(stack);
        if (nbt.func_74764_b("tier")) {
            try {
                return TIER.valueOf(nbt.func_74779_i("tier"));
            }
            catch (final IllegalArgumentException e) {
                VampirismMod.log.e("HunterAxe", e, "Cannot find tier %s", nbt.func_74779_i("tier"));
            }
        }
        return TIER.NORMAL;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return false;
    }
    
    @Nonnull
    @Override
    public ItemStack setTier(@Nonnull final ItemStack stack, final TIER tier) {
        final NBTTagCompound nbt = UtilLib.checkNBT(stack);
        nbt.func_74778_a("tier", tier.name());
        final Map<Enchantment, Integer> map = new HashMap<Enchantment, Integer>();
        map.put(Enchantments.field_180313_o, this.getKnockback(tier));
        EnchantmentHelper.func_82782_a((Map)map, stack);
        return stack;
    }
    
    private int getKnockback(final TIER tier) {
        switch (tier) {
            case ULTIMATE: {
                return 4;
            }
            case ENHANCED: {
                return 3;
            }
            default: {
                return 2;
            }
        }
    }
    
    private int getMinLevel(final TIER tier) {
        switch (tier) {
            case ULTIMATE: {
                return 8;
            }
            case ENHANCED: {
                return 6;
            }
            default: {
                return 4;
            }
        }
    }
    
    private float getVampireMult(final TIER tier) {
        switch (tier) {
            case ULTIMATE: {
                return 1.4f;
            }
            case ENHANCED: {
                return 1.3f;
            }
            default: {
                return 1.1f;
            }
        }
    }
}
