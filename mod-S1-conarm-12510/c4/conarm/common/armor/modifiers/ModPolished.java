// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.materials.PlatesMaterialStats;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.Util;
import c4.conarm.lib.utils.RecipeMatchHolder;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import c4.conarm.common.ConstructsRegistry;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import slimeknights.tconstruct.library.TinkerAPIException;
import c4.conarm.lib.materials.ArmorMaterialType;
import slimeknights.tconstruct.library.materials.Material;
import c4.conarm.lib.client.IArmorMaterialTexture;
import slimeknights.tconstruct.tools.modifiers.ToolModifier;

public class ModPolished extends ToolModifier implements IArmorMaterialTexture
{
    public final Material material;
    
    public ModPolished(final Material material) {
        super("polished_armor" + material.getIdentifier(), material.materialTextColor);
        if (!material.hasStats(ArmorMaterialType.PLATES)) {
            throw new TinkerAPIException(String.format("Trying to add a polished-modifier for a material without armor stats: %s", material.getIdentifier()));
        }
        this.material = material;
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this), (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this) });
        final ItemStack kit = ConstructsRegistry.polishingKit.getItemstackWithMaterial(material);
        final ItemStack sand = new ItemStack((Block)Blocks.field_150354_m);
        RecipeMatchHolder.addRecipeMatch((IModifier)this, (RecipeMatch)new RecipeMatch.ItemCombination(1, new ItemStack[] { kit, sand }));
    }
    
    public String getBaseTexture() {
        return "conarm:models/modifiers/mod_polished_armor_" + this.material.getIdentifier();
    }
    
    public String getLocalizedName() {
        return Util.translate("modifier.%s.name", new Object[] { "polished_armor" }) + " (" + this.material.getLocalizedName() + ")";
    }
    
    public String getLocalizedDesc() {
        return Util.translateFormatted(String.format("modifier.%s.desc", "polished_armor"), new Object[] { this.material.getLocalizedName() });
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        final NBTTagCompound tag = TagUtil.getToolTag(rootCompound);
        final PlatesMaterialStats stats = (PlatesMaterialStats)this.material.getStats(ArmorMaterialType.PLATES);
        tag.func_74776_a("Toughness", stats.toughness);
        final NBTTagList tagList = TagUtil.getModifiersTagList(rootCompound);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound mod = tagList.func_150305_b(i);
            final ModifierNBT data = ModifierNBT.readTag(mod);
            if (data.identifier.equals(this.identifier)) {
                break;
            }
            if (data.identifier.startsWith("polished_armor")) {
                tagList.func_74744_a(i);
                --i;
            }
        }
        TagUtil.setModifiersTagList(rootCompound, tagList);
    }
    
    public boolean canApplyCustom(final ItemStack stack) {
        return stack.func_77973_b() instanceof TinkersArmor;
    }
    
    public boolean hasTexturePerMaterial() {
        return true;
    }
}
