// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.item.Item;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public class ItemHunterCoat extends VampirismHunterArmor implements IItemWithTierNBTImpl
{
    private static final String baseRegName = "hunter_coat";
    private final int[] DAMAGE_REDUCTION_ULTIMATE;
    private final int[] DAMAGE_REDUCTION_ENHANCED;
    private final int[] DAMAGE_REDUCTION_NORMAL;
    
    public static boolean isFullyEquipped(final EntityPlayer player) {
        for (final ItemStack stack : player.field_71071_by.field_70460_b) {
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemHunterCoat)) {
                return false;
            }
        }
        return true;
    }
    
    public ItemHunterCoat(final EntityEquipmentSlot equipmentSlotIn) {
        super(ItemArmor.ArmorMaterial.IRON, equipmentSlotIn, "hunter_coat");
        this.DAMAGE_REDUCTION_ULTIMATE = new int[] { 3, 7, 9, 3 };
        this.DAMAGE_REDUCTION_ENHANCED = new int[] { 3, 6, 8, 3 };
        this.DAMAGE_REDUCTION_NORMAL = new int[] { 2, 5, 6, 2 };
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
                return this.getTextureLocation("hunter_coat_enhanced", slot, type);
            }
            case ULTIMATE: {
                return this.getTextureLocation("hunter_coat_ultimate", slot, type);
            }
            default: {
                return this.getTextureLocation("hunter_coat", slot, type);
            }
        }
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
}
