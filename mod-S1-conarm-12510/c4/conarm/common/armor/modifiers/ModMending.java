// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import slimeknights.tconstruct.tools.modifiers.ModMendingMoss;
import slimeknights.tconstruct.library.utils.ToolHelper;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModMending extends ArmorModifierTrait
{
    private static final int DELAY = 600;
    
    public ModMending() {
        super("mending", 4434738, 3, 0);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void onUpdate(final ItemStack armor, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (this.needsRepair(armor) && this.useXp(armor, world)) {
                ArmorHelper.healArmor(armor, this.getDurabilityPerXP(armor), player, EntityLiving.func_184640_d(armor).func_188454_b());
            }
        }
    }
    
    @SubscribeEvent
    public void onPickupXp(final PlayerPickupXpEvent evt) {
        final EntityXPOrb entityXPOrb = evt.getOrb();
        for (final ItemStack itemStack : evt.getEntityPlayer().func_184193_aE()) {
            if (!itemStack.func_190926_b() && this.isMendingMossModified(itemStack)) {
                final int stored = this.storeXp(entityXPOrb.field_70530_e, itemStack);
                final EntityXPOrb entityXPOrb2 = entityXPOrb;
                entityXPOrb2.field_70530_e -= stored;
            }
        }
    }
    
    private boolean isMendingMossModified(final ItemStack itemStack) {
        return TinkerUtil.hasModifier(TagUtil.getTagSafe(itemStack), this.getModifierIdentifier());
    }
    
    private boolean needsRepair(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && itemStack.func_77952_i() > 0 && !ToolHelper.isBroken(itemStack);
    }
    
    private int getDurabilityPerXP(final ItemStack itemStack) {
        return 2 + ((ModMendingMoss.Data)ModifierTagHolder.getModifier(itemStack, this.getModifierIdentifier()).getTagData((Class)ModMendingMoss.Data.class)).level;
    }
    
    private int getMaxXp(final int level) {
        if (level <= 1) {
            return 30;
        }
        return this.getMaxXp(level - 1) * 3;
    }
    
    private boolean canStoreXp(final ModMendingMoss.Data data) {
        return data.storedXp < this.getMaxXp(data.level);
    }
    
    private int storeXp(final int amount, final ItemStack itemStack) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(itemStack, this.getModifierIdentifier());
        final ModMendingMoss.Data data = (ModMendingMoss.Data)modtag.getTagData((Class)ModMendingMoss.Data.class);
        int change = 0;
        if (this.canStoreXp(data)) {
            final int max = this.getMaxXp(data.level);
            change = Math.min(amount, max - data.storedXp);
            final ModMendingMoss.Data data2 = data;
            data2.storedXp += change;
            modtag.save();
        }
        return change;
    }
    
    private boolean useXp(final ItemStack itemStack, final World world) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(itemStack, this.getModifierIdentifier());
        final ModMendingMoss.Data data = (ModMendingMoss.Data)modtag.getTagData((Class)ModMendingMoss.Data.class);
        if (data.storedXp > 0 && world.func_82737_E() - data.lastHeal > 600L) {
            final ModMendingMoss.Data data2 = data;
            --data2.storedXp;
            data.lastHeal = world.func_82737_E();
            modtag.save();
            return true;
        }
        return false;
    }
    
    public List<String> getExtraInfo(final ItemStack armor, final NBTTagCompound modifierTag) {
        final ModMendingMoss.Data data = (ModMendingMoss.Data)ModifierNBT.readTag(modifierTag, (Class)ModMendingMoss.Data.class);
        assert data != null;
        final String loc = String.format("modifier.%s.extra", this.getIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { data.storedXp }));
    }
}
