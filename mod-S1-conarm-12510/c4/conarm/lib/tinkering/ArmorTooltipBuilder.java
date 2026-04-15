// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.tinkering;

import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import java.util.Collection;
import slimeknights.tconstruct.library.Util;
import c4.conarm.lib.modifiers.IToggleable;
import c4.conarm.lib.modifiers.AccessoryModifier;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import java.util.ArrayList;
import slimeknights.tconstruct.library.utils.TagUtil;
import java.util.List;
import c4.conarm.lib.materials.PlatesMaterialStats;
import c4.conarm.lib.materials.CoreMaterialStats;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.utils.TooltipBuilder;

public class ArmorTooltipBuilder
{
    public static void addDefense(final TooltipBuilder info, final ItemStack stack) {
        info.add(CoreMaterialStats.formatDefense(ArmorHelper.getDefense(stack)));
    }
    
    public static void addToughness(final TooltipBuilder info, final ItemStack stack) {
        info.add(PlatesMaterialStats.formatToughness(ArmorHelper.getToughness(stack)));
    }
    
    public static void addModifierTooltips(final ItemStack stack, final List<String> tooltips) {
        final NBTTagList tagList = TagUtil.getModifiersTagList(stack);
        final List<String> toAdd = new ArrayList<String>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound tag = tagList.func_150305_b(i);
            final ModifierNBT data = ModifierNBT.readTag(tag);
            final IModifier modifier = TinkerRegistry.getModifier(data.identifier);
            if (modifier != null) {
                if (!modifier.isHidden()) {
                    if (modifier instanceof AccessoryModifier) {
                        tooltips.add(data.getColorString() + modifier.getTooltip(tag, false));
                        if (modifier instanceof IToggleable) {
                            final String key = ((IToggleable)modifier).getToggleStatus(stack) ? "accessory.toggle.active" : "accessory.toggle.inactive";
                            tooltips.add(data.getColorString() + String.format(Util.translate("accessory.toggle.tooltip", new Object[0]), Util.translate(key, new Object[0])));
                        }
                        tooltips.add("");
                    }
                    else {
                        toAdd.add(data.getColorString() + modifier.getTooltip(tag, false));
                    }
                }
            }
        }
        tooltips.addAll(toAdd);
    }
}
