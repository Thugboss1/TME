// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.item.Item;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public class ItemObsidianArmor extends VampirismHunterArmor implements IItemWithTierNBTImpl
{
    private static final String baseRegName = "obsidian_armor";
    private final int[] DAMAGE_REDUCTION_ULTIMATE;
    private final int[] DAMAGE_REDUCTION_ENHANCED;
    private final int[] DAMAGE_REDUCTION_NORMAL;
    private final float[] SPEED_REDUCTION;
    
    public static boolean isFullyEquipped(final EntityPlayer player) {
        for (final ItemStack stack : player.field_71071_by.field_70460_b) {
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemObsidianArmor)) {
                return false;
            }
        }
        return true;
    }
    
    public ItemObsidianArmor(final EntityEquipmentSlot equipmentSlotIn) {
        super(VReference.OBSIDIAN_ARMOR_MATERIAL, equipmentSlotIn, "obsidian_armor");
        this.DAMAGE_REDUCTION_ULTIMATE = new int[] { 5, 10, 11, 5 };
        this.DAMAGE_REDUCTION_ENHANCED = new int[] { 4, 8, 10, 4 };
        this.DAMAGE_REDUCTION_NORMAL = new int[] { 3, 7, 9, 3 };
        this.SPEED_REDUCTION = new float[] { -0.025f, -0.1f, -0.05f, -0.025f };
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, tooltip, flagIn);
        this.addTierInformation(stack, tooltip);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        switch (this.getTier(stack)) {
            case ENHANCED: {
                return this.getTextureLocation("obsidian_armor_of_hell_enhanced", slot, type);
            }
            case ULTIMATE: {
                return this.getTextureLocation("obsidian_armor_of_hell_ultimate", slot, type);
            }
            default: {
                return this.getTextureLocation("obsidian_armor_of_hell", slot, type);
            }
        }
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> map = super.getAttributeModifiers(slot, stack);
        if (slot == this.field_77881_a) {
            map.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(ItemObsidianArmor.VAMPIRISM_ARMOR_MODIFIER[slot.func_188454_b()], "Speed modifier", (double)this.getSpeedReduction(slot.func_188454_b(), stack), 2));
        }
        return map;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final IItemWithTier.TIER t : IItemWithTier.TIER.values()) {
                items.add((Object)this.setTier(new ItemStack((Item)this), t));
            }
        }
    }
    
    @Override
    protected int getDamageReduction(final int slot, final ItemStack stack) {
        final IItemWithTier.TIER tier = this.getTier(stack);
        switch (tier) {
            case ULTIMATE: {
                return this.DAMAGE_REDUCTION_ULTIMATE[slot];
            }
            case ENHANCED: {
                return this.DAMAGE_REDUCTION_ENHANCED[slot];
            }
            default: {
                return this.DAMAGE_REDUCTION_NORMAL[slot];
            }
        }
    }
    
    private float getSpeedReduction(final int slot, final ItemStack stack) {
        return this.SPEED_REDUCTION[slot];
    }
}
