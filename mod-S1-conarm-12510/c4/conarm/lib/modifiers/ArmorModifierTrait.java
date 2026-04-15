// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.modifiers;

import java.util.Iterator;
import java.util.Optional;
import slimeknights.mantle.util.RecipeMatch;
import java.util.PriorityQueue;
import c4.conarm.lib.utils.RecipeMatchHolder;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.lib.ArmoryRegistry;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class ArmorModifierTrait extends AbstractArmorTrait implements IModifierDisplay, IArmorModelModifier
{
    protected final int maxLevel;
    
    public ArmorModifierTrait(final String identifier, final int color) {
        this(identifier, color, 0, 0);
    }
    
    public ArmorModifierTrait(final String identifier, final int color, final int maxLevel, final int countPerLevel) {
        super(identifier, color);
        TinkerRegistry.addTrait((ITrait)this);
        ArmoryRegistry.registerModifier((IModifier)this);
        this.maxLevel = maxLevel;
        this.aspects.clear();
        if (maxLevel > 0 && countPerLevel > 0) {
            this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.MultiAspect((IModifier)this, color, maxLevel, countPerLevel, 1) });
        }
        else {
            if (maxLevel > 0) {
                this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.LevelAspect((IModifier)this, maxLevel) });
            }
            this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this, color) });
            this.addAspects(new ModifierAspect[] { ModifierAspect.freeModifier });
        }
    }
    
    public boolean canApplyCustom(final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof TinkersArmor)) {
            return false;
        }
        if (super.canApplyCustom(stack)) {
            return true;
        }
        if (this.maxLevel == 0) {
            return false;
        }
        final NBTTagCompound tag = TinkerUtil.getModifierTag(stack, this.identifier);
        return ModifierNBT.readTag(tag).level <= this.maxLevel;
    }
    
    public String getTooltip(final NBTTagCompound modifierTag, final boolean detailed) {
        if (this.maxLevel > 0) {
            return this.getLeveledTooltip(modifierTag, detailed);
        }
        return super.getTooltip(modifierTag, detailed);
    }
    
    public int getColor() {
        return this.color;
    }
    
    public List<List<ItemStack>> getItems() {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        final Optional<PriorityQueue<RecipeMatch>> recipes = RecipeMatchHolder.getRecipes((IModifier)this);
        if (recipes.isPresent()) {
            final PriorityQueue<RecipeMatch> recipeMatches = recipes.get();
            for (final RecipeMatch rm : recipeMatches) {
                final List<ItemStack> in = rm.getInputs();
                if (!in.isEmpty()) {
                    builder.add((Object)in);
                }
            }
        }
        return (List<List<ItemStack>>)builder.build();
    }
}
