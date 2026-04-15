// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.tinkertoolleveling;

import slimeknights.tconstruct.library.client.CustomFontColor;
import java.awt.Color;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import c4.conarm.lib.tinkering.ArmorBuilder;
import c4.conarm.lib.tinkering.TinkersArmor;
import slimeknights.toolleveling.TinkerToolLeveling;
import slimeknights.toolleveling.ToolLevelNBT;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.materials.Material;
import com.google.common.collect.Lists;
import c4.conarm.lib.events.ArmoryEvent;
import c4.conarm.common.ConfigHandler;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModArmorLeveling extends ArmorModifierTrait
{
    public static ModArmorLeveling modArmorLeveling;
    public static int newArmorMinModifiers;
    public static int maximumLevels;
    public static int baseXP;
    public static float levelMultiplier;
    public static int xpGainCap;
    public static float damageToXP;
    
    public ModArmorLeveling() {
        super("leveling", 16777215);
        this.aspects.clear();
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this) });
        MinecraftForge.EVENT_BUS.register((Object)this);
        ModArmorLeveling.newArmorMinModifiers = ConfigHandler.leveling.newArmorMinModifiers;
        ModArmorLeveling.maximumLevels = ConfigHandler.leveling.maximumLevels;
        ModArmorLeveling.baseXP = ConfigHandler.leveling.baseXP;
        ModArmorLeveling.levelMultiplier = ConfigHandler.leveling.levelMultiplier;
        ModArmorLeveling.xpGainCap = ConfigHandler.leveling.xpGainCap;
        ModArmorLeveling.damageToXP = ConfigHandler.leveling.damageToXP;
    }
    
    @SubscribeEvent
    public void onArmorBuild(final ArmoryEvent.OnItemBuilding evt) {
        final List<Material> materials = Lists.newArrayList();
        for (int i = 0; i < evt.armor.getRequiredComponents().size(); ++i) {
            materials.add(Material.UNKNOWN);
        }
        final NBTTagCompound baseTag = evt.armor.buildTag(materials);
        int modifiers = baseTag.func_74762_e("FreeModifiers");
        final int modifierDelta = getStartingModifiers() - modifiers;
        final NBTTagCompound toolTag = TagUtil.getToolTag(evt.tag);
        modifiers = toolTag.func_74762_e("FreeModifiers");
        modifiers += modifierDelta;
        modifiers = Math.max(0, modifiers);
        toolTag.func_74768_a("FreeModifiers", modifiers);
        TagUtil.setToolTag(evt.tag, toolTag);
        if (TinkerUtil.getModifierTag(evt.tag, this.getModifierIdentifier()).func_82582_d()) {
            this.apply(evt.tag);
        }
        if (!TinkerUtil.hasModifier(evt.tag, this.getModifierIdentifier())) {
            this.apply(evt.tag);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onTooltip(final ItemTooltipEvent evt) {
        Tooltips.addTooltips(evt.getItemStack(), evt.getToolTip());
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingHurtEvent evt) {
        if (damage > 0.0f && !source.func_76363_c()) {
            this.addXp(armor, MathHelper.func_76125_a((int)(damage * ModArmorLeveling.damageToXP), 1, ModArmorLeveling.xpGainCap), player);
        }
        return newDamage;
    }
    
    public boolean isHidden() {
        return true;
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return true;
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final ToolLevelNBT data = this.getLevelData(modifierTag);
        final NBTTagCompound toolTag = TagUtil.getToolTag(rootCompound);
        final int modifiers = toolTag.func_74762_e("FreeModifiers") + data.bonusModifiers;
        toolTag.func_74768_a("FreeModifiers", Math.max(0, modifiers));
        TagUtil.setToolTag(rootCompound, toolTag);
    }
    
    public void addXp(final ItemStack armor, final int amount, final EntityPlayer player) {
        final NBTTagList tagList = TagUtil.getModifiersTagList(armor);
        final int index = TinkerUtil.getIndexInCompoundList(tagList, this.identifier);
        final NBTTagCompound modifierTag = tagList.func_150305_b(index);
        final ToolLevelNBT levelData;
        final ToolLevelNBT data = levelData = this.getLevelData(modifierTag);
        levelData.xp += amount;
        if (!canLevelUp(data.level)) {
            return;
        }
        final int xpForLevelup = this.getXpForLevelup(data.level);
        boolean leveledUp = false;
        if (data.xp >= xpForLevelup) {
            final ToolLevelNBT toolLevelNBT = data;
            toolLevelNBT.xp -= xpForLevelup;
            final ToolLevelNBT toolLevelNBT2 = data;
            ++toolLevelNBT2.level;
            final ToolLevelNBT toolLevelNBT3 = data;
            ++toolLevelNBT3.bonusModifiers;
            leveledUp = true;
        }
        data.write(modifierTag);
        TagUtil.setModifiersTagList(armor, tagList);
        if (leveledUp) {
            this.apply(armor);
            if (!player.field_70170_p.field_72995_K) {
                TinkerToolLeveling.proxy.playLevelupDing(player);
                TinkerToolLeveling.proxy.sendLevelUpMessage(data.level, armor, player);
            }
            try {
                final NBTTagCompound rootTag = TagUtil.getTagSafe(armor);
                ArmorBuilder.rebuildArmor(rootTag, (TinkersArmor)armor.func_77973_b());
                armor.func_77982_d(rootTag);
            }
            catch (final TinkerGuiException e) {
                e.printStackTrace();
            }
        }
    }
    
    public int getXpForLevelup(final int level) {
        if (level <= 1) {
            return getBaseXp();
        }
        return (int)(this.getXpForLevelup(level - 1) * getLevelMultiplier());
    }
    
    private ToolLevelNBT getLevelData(final ItemStack itemStack) {
        return this.getLevelData(TinkerUtil.getModifierTag(itemStack, this.getModifierIdentifier()));
    }
    
    private ToolLevelNBT getLevelData(final NBTTagCompound modifierNBT) {
        return new ToolLevelNBT(modifierNBT);
    }
    
    public static int getBaseXp() {
        return ModArmorLeveling.baseXP;
    }
    
    public static float getLevelMultiplier() {
        return ModArmorLeveling.levelMultiplier;
    }
    
    public static int getStartingModifiers() {
        return ModArmorLeveling.newArmorMinModifiers;
    }
    
    public static boolean canLevelUp(final int currentLevel) {
        return ModArmorLeveling.maximumLevels < 0 || ModArmorLeveling.maximumLevels >= currentLevel;
    }
    
    private static class Tooltips
    {
        public static void addTooltips(final ItemStack itemStack, final List<String> tooltips) {
            final NBTTagCompound tag = TinkerUtil.getModifierTag(itemStack, ModArmorLeveling.modArmorLeveling.getModifierIdentifier());
            if (!tag.func_82582_d()) {
                final ToolLevelNBT data = new ToolLevelNBT(tag);
                if (ModArmorLeveling.canLevelUp(data.level)) {
                    tooltips.add(1, getXpToolTip(data.xp, ModArmorLeveling.modArmorLeveling.getXpForLevelup(data.level)));
                }
                tooltips.add(1, getLevelTooltip(data.level));
            }
        }
        
        private static String getXpToolTip(final int xp, final int xpNeeded) {
            return String.format("%s: %s", I18n.func_74838_a("tooltip.xp"), getXpString(xp, xpNeeded));
        }
        
        private static String getXpString(final int xp, final int xpNeeded) {
            return TextFormatting.WHITE + String.format("%d / %d", xp, xpNeeded);
        }
        
        private static String getLevelTooltip(final int level) {
            return String.format("%s: %s", I18n.func_74838_a("tooltip.level"), getLevelString(level));
        }
        
        public static String getLevelString(final int level) {
            return getLevelColor(level) + getRawLevelString(level) + TextFormatting.RESET;
        }
        
        private static String getRawLevelString(final int level) {
            if (level <= 0) {
                return "";
            }
            if (I18n.func_94522_b("tooltip.level." + level)) {
                return I18n.func_74838_a("tooltip.level." + level);
            }
            int i;
            for (i = 1; I18n.func_94522_b("tooltip.level." + i); ++i) {}
            final StringBuilder str = new StringBuilder(I18n.func_74838_a("tooltip.level." + level % i));
            for (int j = level / i; j > 0; --j) {
                str.append('+');
            }
            return str.toString();
        }
        
        private static String getLevelColor(final int level) {
            float hue = 0.277777f * level;
            hue -= (int)hue;
            return CustomFontColor.encodeColor(Color.HSBtoRGB(hue, 0.75f, 0.8f));
        }
    }
}
