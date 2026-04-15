// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.EnumHand;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemHeartStriker extends VampirismVampireSword implements IItemWithTierNBTImpl
{
    public static final String regName = "heart_striker";
    private static final float[] DAMAGE_TIER;
    private static final float[] SPEED_TIER;
    
    public ItemHeartStriker() {
        super("heart_striker", Item.ToolMaterial.IRON, 0.0f, 0.0f);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, tooltip, flagIn);
        this.addTierInformation(stack, tooltip);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final IItemWithTier.TIER t : IItemWithTier.TIER.values()) {
                items.add((Object)this.setTier(new ItemStack((Item)this), t));
            }
        }
    }
    
    @Override
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (target.func_110143_aJ() <= 0.0f && Helper.isVampire((Entity)attacker)) {
            float trained = this.getTrained(stack, attacker);
            final int exp = (target instanceof EntityPlayer) ? 10 : ((attacker instanceof EntityPlayer) ? Helper.getExperiencePoints(target, (EntityPlayer)attacker) : 5);
            trained += exp / 5.0f * (1.0f - trained) / 15.0f;
            this.setTrained(stack, attacker, trained);
        }
        float charged = this.getCharged(stack);
        charged -= (float)(Balance.general.HEART_SEEKER_USAGE_FACTOR * (this.getTier(stack).ordinal() + 2) / 2.0);
        this.setCharged(stack, charged);
        attacker.func_184611_a(EnumHand.MAIN_HAND, stack);
        return super.func_77644_a(stack, target, attacker);
    }
    
    @Override
    protected float getBaseAttackDamage(final ItemStack stack) {
        return ItemHeartStriker.DAMAGE_TIER[this.getTier(stack).ordinal()];
    }
    
    @Override
    protected float getBaseAttackSpeed(final ItemStack stack) {
        return ItemHeartStriker.SPEED_TIER[this.getTier(stack).ordinal()];
    }
    
    @Override
    protected float getChargingFactor(final ItemStack stack) {
        return (float)Balance.general.HEART_SEEKER_CHARGING_FACTOR * 2.0f / (this.getTier(stack).ordinal() + 2);
    }
    
    static {
        DAMAGE_TIER = new float[] { 6.0f, 7.0f, 9.0f };
        SPEED_TIER = new float[] { 0.35f, 0.45f, 0.55f };
    }
}
