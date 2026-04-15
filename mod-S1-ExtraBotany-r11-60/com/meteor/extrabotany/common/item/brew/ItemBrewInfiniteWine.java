// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.brew;

import javax.annotation.Nonnull;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumRarity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import java.util.UUID;
import net.minecraft.util.DamageSource;
import vazkii.botania.common.item.relic.ItemRelic;
import vazkii.botania.common.advancements.RelicBindTrigger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.item.IRelic;

public class ItemBrewInfiniteWine extends ItemBrewBase implements IRelic, IManaUsingItem
{
    private static final String TAG_SOULBIND_UUID = "soulbindUUID";
    private static final int MANA_PER_DAMAGE = 6000;
    
    public ItemBrewInfiniteWine() {
        super("infinitewine", 12, 18, 1, 1.5f, new ItemStack(ModItems.material, 1, 4));
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            this.updateRelic(stack, (EntityPlayer)entity);
        }
        if (!world.field_72995_K && world.func_72820_D() % 4000L == 0L && entity instanceof EntityPlayer && this.getSwigsLeft(stack) < 12 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)entity, 12000, true)) {
            this.setSwigsLeft(stack, this.getSwigsLeft(stack) + 1);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        super.func_77624_a(stack, world, tooltip, flags);
        this.addBindInfo(tooltip, stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void addBindInfo(final List<String> list, final ItemStack stack) {
        if (GuiScreen.func_146272_n()) {
            if (!this.hasUUID(stack)) {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.relicUnbound", new Object[0]), list);
            }
            else if (!this.getSoulbindUUID(stack).equals(Minecraft.func_71410_x().field_71439_g.func_110124_au())) {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.notYourSagittarius", new Object[0]), list);
            }
            else {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.relicSoulbound", new Object[] { Minecraft.func_71410_x().field_71439_g.func_70005_c_() }), list);
            }
        }
        else {
            addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), list);
        }
    }
    
    public boolean shouldDamageWrongPlayer() {
        return true;
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    private static void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public void updateRelic(final ItemStack stack, final EntityPlayer player) {
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IRelic)) {
            return;
        }
        boolean rightPlayer = true;
        if (!this.hasUUID(stack)) {
            this.bindToUUID(player.func_110124_au(), stack);
            if (player instanceof EntityPlayerMP) {
                RelicBindTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack);
            }
        }
        else if (!this.getSoulbindUUID(stack).equals(player.func_110124_au())) {
            rightPlayer = false;
        }
        if (!rightPlayer && player.field_70173_aa % 10 == 0 && (!(stack.func_77973_b() instanceof ItemRelic) || ((ItemRelic)stack.func_77973_b()).shouldDamageWrongPlayer())) {
            player.func_70097_a(damageSource(), 2.0f);
        }
    }
    
    public boolean isRightPlayer(final EntityPlayer player, final ItemStack stack) {
        return this.hasUUID(stack) && this.getSoulbindUUID(stack).equals(player.func_110124_au());
    }
    
    public static DamageSource damageSource() {
        return new DamageSource("botania-relic");
    }
    
    public void bindToUUID(final UUID uuid, final ItemStack stack) {
        ItemNBTHelper.setString(stack, "soulbindUUID", uuid.toString());
    }
    
    public UUID getSoulbindUUID(final ItemStack stack) {
        if (ItemNBTHelper.verifyExistance(stack, "soulbindUUID")) {
            try {
                return UUID.fromString(ItemNBTHelper.getString(stack, "soulbindUUID", ""));
            }
            catch (final IllegalArgumentException ex) {
                ItemNBTHelper.removeEntry(stack, "soulbindUUID");
            }
        }
        return null;
    }
    
    public boolean hasUUID(final ItemStack stack) {
        return this.getSoulbindUUID(stack) != null;
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return BotaniaAPI.rarityRelic;
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
}
