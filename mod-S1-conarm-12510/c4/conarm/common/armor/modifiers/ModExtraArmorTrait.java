// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.Util;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import java.util.List;
import c4.conarm.lib.utils.RecipeMatchHolder;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.tools.modifiers.ModExtraTrait;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import slimeknights.tconstruct.library.tinkering.IMaterialItem;
import slimeknights.tconstruct.library.tools.IToolPart;
import net.minecraft.item.Item;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import java.util.HashSet;
import slimeknights.tconstruct.library.traits.ITrait;
import java.util.Collection;
import c4.conarm.lib.armor.ArmorCore;
import java.util.Set;
import slimeknights.tconstruct.library.materials.Material;
import c4.conarm.lib.modifiers.ArmorModifier;

public class ModExtraArmorTrait extends ArmorModifier
{
    private final Material material;
    public final Set<ArmorCore> armorCores;
    private final Collection<ITrait> traits;
    
    public ModExtraArmorTrait(final Material material, final Collection<ITrait> traits) {
        this(material, traits, generateIdentifier(material, traits));
    }
    
    public ModExtraArmorTrait(final Material material, final Collection<ITrait> traits, final String customIdentifier) {
        super("extratrait" + customIdentifier, material.materialTextColor);
        this.material = material;
        this.armorCores = new HashSet<ArmorCore>();
        this.traits = traits;
        this.addAspects(new ModifierAspect[] { new ExtraTraitAspect(), (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this), (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this) });
    }
    
    public <T extends Item & IToolPart> void addCombination(final ArmorCore armorCore, final T toolPart) {
        this.armorCores.add(armorCore);
        final ItemStack toolPartItem = ((IMaterialItem)toolPart).getItemstackWithMaterial(this.material);
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        stacks.add(toolPartItem);
        stacks.addAll(ModExtraTrait.EMBOSSMENT_ITEMS);
        RecipeMatchHolder.addRecipeMatch((IModifier)this, (RecipeMatch)new RecipeMatch.ItemCombination(1, (ItemStack[])stacks.toArray(new ItemStack[stacks.size()])));
    }
    
    public static String generateIdentifier(final Material material, final Collection<ITrait> traits) {
        final String traitString = traits.stream().map((Function<? super ITrait, ?>)IToolMod::getIdentifier).sorted().collect((Collector<? super Object, ?, String>)Collectors.joining());
        return material.getIdentifier() + traitString;
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return stack.func_77973_b() instanceof ArmorCore && this.armorCores.contains(stack.func_77973_b());
    }
    
    public String getLocalizedName() {
        return Util.translate("modifier.%s.name", new Object[] { "extratrait" }) + " (" + this.material.getLocalizedName() + ")";
    }
    
    public String getLocalizedDesc() {
        return Util.translateFormatted(String.format("modifier.%s.desc", "extratrait"), new Object[] { this.material.getLocalizedName() });
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        this.traits.forEach(trait -> ToolBuilder.addTrait(rootCompound, trait, this.color));
    }
    
    public boolean hasTexturePerMaterial() {
        return true;
    }
    
    private static class ExtraTraitAspect extends ModifierAspect
    {
        public boolean canApply(final ItemStack stack, final ItemStack original) throws TinkerGuiException {
            final NBTTagList modifierList = TagUtil.getModifiersTagList(original);
            for (int i = 0; i < modifierList.func_74745_c(); ++i) {
                final NBTTagCompound tag = modifierList.func_150305_b(i);
                final ModifierNBT data = ModifierNBT.readTag(tag);
                if (data.identifier.startsWith("extratrait")) {
                    throw new TinkerGuiException(Util.translate("gui.error.already_has_extratrait", new Object[0]));
                }
            }
            return true;
        }
        
        public void updateNBT(final NBTTagCompound root, final NBTTagCompound modifierTag) {
        }
    }
}
