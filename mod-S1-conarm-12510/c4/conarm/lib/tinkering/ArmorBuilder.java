// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.tinkering;

import net.minecraft.nbt.NBTTagString;
import gnu.trove.map.TIntIntMap;
import net.minecraft.util.text.translation.I18n;
import slimeknights.tconstruct.library.tools.IToolPart;
import gnu.trove.map.hash.TIntIntHashMap;
import slimeknights.tconstruct.library.events.TinkerEvent;
import java.util.Optional;
import java.util.Set;
import slimeknights.mantle.util.RecipeMatch;
import c4.conarm.lib.utils.RecipeMatchHolder;
import c4.conarm.lib.ArmoryRegistry;
import com.google.common.collect.Sets;
import slimeknights.tconstruct.library.modifiers.IModifier;
import java.util.List;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import slimeknights.tconstruct.library.Util;
import c4.conarm.lib.modifiers.AccessoryModifier;
import org.apache.logging.log4j.Level;
import c4.conarm.ConstructsArmory;
import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.lib.events.ArmoryEvent;
import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.item.Item;
import slimeknights.mantle.util.ItemStackList;
import c4.conarm.lib.armor.ArmorCore;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class ArmorBuilder
{
    @Nonnull
    public static ItemStack tryBuildArmor(final NonNullList<ItemStack> stacks, final String name, final Collection<ArmorCore> possibleArmor) {
        int length = -1;
        for (int i = 0; i < stacks.size(); ++i) {
            if (((ItemStack)stacks.get(i)).func_190926_b()) {
                if (length < 0) {
                    length = i;
                }
            }
            else if (length >= 0) {
                return ItemStack.field_190927_a;
            }
        }
        if (length < 0) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> input = (NonNullList<ItemStack>)ItemStackList.of((Collection)stacks);
        for (final Item item : possibleArmor) {
            if (!(item instanceof ArmorCore)) {
                continue;
            }
            final ItemStack output = ((ArmorCore)item).buildItemFromStacks(input);
            if (!output.func_190926_b()) {
                if (name != null && !name.isEmpty()) {
                    output.func_151001_c(name);
                }
                return output;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static void rebuildArmor(final NBTTagCompound rootNBT, final TinkersArmor tinkersArmor) throws TinkerGuiException {
        final boolean broken = TagUtil.getToolTag(rootNBT).func_74767_n("Broken");
        final NBTTagList materialTag = TagUtil.getBaseMaterialsTagList(rootNBT);
        final List<Material> materials = TinkerUtil.getMaterialsFromTagList(materialTag);
        final List<PartMaterialType> pms = tinkersArmor.getRequiredComponents();
        while (materials.size() < pms.size()) {
            materials.add(Material.UNKNOWN);
        }
        for (int i = 0; i < pms.size(); ++i) {
            if (!pms.get(i).isValidMaterial((Material)materials.get(i))) {
                materials.set(i, Material.UNKNOWN);
            }
        }
        NBTTagCompound toolTag = tinkersArmor.buildTag(materials);
        TagUtil.setToolTag(rootNBT, toolTag);
        rootNBT.func_74782_a("StatsOriginal", (NBTBase)toolTag.func_74737_b());
        final NBTTagList modifiersTagOld = TagUtil.getModifiersTagList(rootNBT);
        rootNBT.func_82580_o("Modifiers");
        rootNBT.func_74782_a("Modifiers", (NBTBase)new NBTTagList());
        rootNBT.func_82580_o("ench");
        rootNBT.func_82580_o("EnchantEffect");
        rootNBT.func_82580_o("Traits");
        tinkersArmor.addMaterialTraits(rootNBT, materials);
        ArmoryEvent.OnItemBuilding.fireEvent(rootNBT, (ImmutableList<Material>)ImmutableList.copyOf((Collection)materials), tinkersArmor);
        final NBTTagList modifiers = TagUtil.getBaseModifiersTagList(rootNBT);
        final NBTTagList modifiersTag = TagUtil.getModifiersTagList(rootNBT);
        for (int j = 0; j < modifiers.func_74745_c(); ++j) {
            final String identifier = modifiers.func_150307_f(j);
            final IModifier modifier = TinkerRegistry.getModifier(identifier);
            if (modifier == null) {
                ConstructsArmory.logger.log(Level.ERROR, "Missing modifier: " + identifier);
            }
            else {
                final int index = TinkerUtil.getIndexInList(modifiersTagOld, modifier.getIdentifier());
                NBTTagCompound tag;
                if (index >= 0) {
                    tag = modifiersTagOld.func_150305_b(index);
                }
                else {
                    tag = new NBTTagCompound();
                }
                modifier.applyEffect(rootNBT, tag);
                if (!tag.func_82582_d()) {
                    final int indexNew = TinkerUtil.getIndexInList(modifiersTag, modifier.getIdentifier());
                    if (indexNew >= 0) {
                        modifiersTag.func_150304_a(indexNew, (NBTBase)tag);
                    }
                    else {
                        modifiersTag.func_74742_a((NBTBase)tag);
                    }
                }
                if (modifier instanceof AccessoryModifier) {
                    final int indexAcc = TinkerUtil.getIndexInList(modifiers, modifier.getIdentifier());
                    if (indexAcc >= 0) {
                        final NBTTagList newList = new NBTTagList();
                        for (int s = 0; s < modifiers.func_74745_c(); ++s) {
                            if (s != indexAcc) {
                                newList.func_74742_a(modifiers.func_179238_g(s));
                            }
                        }
                        newList.func_74742_a(modifiers.func_179238_g(indexAcc));
                        TagUtil.setBaseModifiersTagList(rootNBT, newList);
                    }
                }
            }
        }
        toolTag = TagUtil.getToolTag(rootNBT);
        int freeModifiers = toolTag.func_74762_e("FreeModifiers");
        freeModifiers -= TagUtil.getBaseModifiersUsed(rootNBT);
        toolTag.func_74768_a("FreeModifiers", Math.max(0, freeModifiers));
        if (broken) {
            toolTag.func_74757_a("Broken", true);
        }
        TagUtil.setToolTag(rootNBT, toolTag);
        if (freeModifiers < 0) {
            throw new TinkerGuiException(Util.translateFormatted("gui.error.not_enough_modifiers", new Object[] { -freeModifiers }));
        }
    }
    
    @Nonnull
    public static ItemStack tryModifyArmor(final NonNullList<ItemStack> input, final ItemStack toolStack, final boolean removeItems) throws TinkerGuiException {
        ItemStack copy = toolStack.func_77946_l();
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)Util.deepCopyFixedNonNullList((NonNullList)input);
        final NonNullList<ItemStack> usedStacks = (NonNullList<ItemStack>)Util.deepCopyFixedNonNullList((NonNullList)input);
        final Set<IModifier> appliedModifiers = Sets.newHashSet();
        for (final IModifier modifier : ArmoryRegistry.getAllArmorModifiers()) {
            Optional<RecipeMatch.Match> matchOptional;
            do {
                matchOptional = RecipeMatchHolder.matches(modifier, stacks);
                final ItemStack backup = copy.func_77946_l();
                if (matchOptional.isPresent()) {
                    final RecipeMatch.Match match = matchOptional.get();
                    while (match.amount > 0) {
                        TinkerGuiException caughtException = null;
                        boolean canApply = false;
                        try {
                            canApply = modifier.canApply(copy, toolStack);
                        }
                        catch (final TinkerGuiException e) {
                            caughtException = e;
                        }
                        if (canApply) {
                            modifier.apply(copy);
                            appliedModifiers.add(modifier);
                            final RecipeMatch.Match match2 = match;
                            --match2.amount;
                        }
                        else {
                            if (caughtException != null && !appliedModifiers.contains(modifier)) {
                                throw caughtException;
                            }
                            copy = backup;
                            RecipeMatch.removeMatch((NonNullList)stacks, match);
                            break;
                        }
                    }
                    if (match.amount != 0) {
                        continue;
                    }
                    RecipeMatch.removeMatch((NonNullList)stacks, match);
                    RecipeMatch.removeMatch((NonNullList)usedStacks, match);
                }
            } while (matchOptional.isPresent());
        }
        int i = 0;
        while (i < input.size()) {
            if (!((ItemStack)input.get(i)).func_190926_b() && ItemStack.func_77989_b((ItemStack)input.get(i), (ItemStack)stacks.get(i))) {
                if (!appliedModifiers.isEmpty()) {
                    throw new TinkerGuiException(Util.translateFormatted("gui.error.no_modifier_for_item", new Object[] { ((ItemStack)input.get(i)).func_82833_r() }));
                }
                return ItemStack.field_190927_a;
            }
            else {
                ++i;
            }
        }
        if (removeItems) {
            for (i = 0; i < input.size(); ++i) {
                if (((ItemStack)usedStacks.get(i)).func_190926_b()) {
                    ((ItemStack)input.get(i)).func_190920_e(0);
                }
                else {
                    ((ItemStack)input.get(i)).func_190920_e(((ItemStack)usedStacks.get(i)).func_190916_E());
                }
            }
        }
        if (!appliedModifiers.isEmpty()) {
            if (copy.func_77973_b() instanceof TinkersArmor) {
                final NBTTagCompound root = TagUtil.getTagSafe(copy);
                rebuildArmor(root, (TinkersArmor)copy.func_77973_b());
                copy.func_77982_d(root);
            }
            return copy;
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public static ItemStack tryReplaceArmorParts(final ItemStack armorStack, final NonNullList<ItemStack> partsIn, final boolean removeItems) throws TinkerGuiException {
        if (armorStack == null || !(armorStack.func_77973_b() instanceof TinkersArmor)) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> inputItems = (NonNullList<ItemStack>)ItemStackList.of((Collection)Util.deepCopyFixedNonNullList((NonNullList)partsIn));
        if (!TinkerEvent.OnToolPartReplacement.fireEvent((NonNullList)inputItems, armorStack)) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> armorParts = (NonNullList<ItemStack>)Util.deepCopyFixedNonNullList((NonNullList)inputItems);
        final TIntIntMap assigned = (TIntIntMap)new TIntIntHashMap();
        final TinkersArmor armor = (TinkersArmor)armorStack.func_77973_b();
        final NBTTagList materialList = TagUtil.getBaseMaterialsTagList(armorStack).func_74737_b();
        for (int i = 0; i < armorParts.size(); ++i) {
            final ItemStack part = (ItemStack)armorParts.get(i);
            if (!part.func_190926_b()) {
                if (!(part.func_77973_b() instanceof IToolPart)) {
                    return ItemStack.field_190927_a;
                }
                int candidate = -1;
                final List<PartMaterialType> pms = armor.getRequiredComponents();
                for (int j = 0; j < pms.size(); ++j) {
                    final PartMaterialType pmt = pms.get(j);
                    final String partMat = ((IToolPart)part.func_77973_b()).getMaterial(part).getIdentifier();
                    final String currentMat = materialList.func_150307_f(j);
                    if (pmt.isValid(part) && !partMat.equals(currentMat) && !assigned.valueCollection().contains(j) && i <= (candidate = j)) {
                        break;
                    }
                }
                if (candidate < 0) {
                    return ItemStack.field_190927_a;
                }
                assigned.put(i, candidate);
            }
        }
        if (assigned.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        assigned.forEachEntry((i, j) -> {
            final String mat = ((IToolPart)((ItemStack)armorParts.get(i)).func_77973_b()).getMaterial((ItemStack)armorParts.get(i)).getIdentifier();
            materialList.func_150304_a(j, (NBTBase)new NBTTagString(mat));
            if (removeItems && i < partsIn.size() && !((ItemStack)partsIn.get(i)).func_190926_b()) {
                ((ItemStack)partsIn.get(i)).func_190918_g(1);
            }
            return true;
        });
        final TinkersArmor tinkersArmor = (TinkersArmor)armorStack.func_77973_b();
        final ItemStack copyToCheck = tinkersArmor.buildItem(TinkerUtil.getMaterialsFromTagList(materialList));
        final NBTTagList modifiers = TagUtil.getBaseModifiersTagList(armorStack);
        for (int k = 0; k < modifiers.func_74745_c(); ++k) {
            final String id = modifiers.func_150307_f(k);
            final IModifier mod = TinkerRegistry.getModifier(id);
            if (mod != null && !mod.canApply(copyToCheck, copyToCheck)) {
                throw new TinkerGuiException();
            }
        }
        final ItemStack output = armorStack.func_77946_l();
        TagUtil.setBaseMaterialsTagList(output, materialList);
        final NBTTagCompound tag = TagUtil.getTagSafe(output);
        rebuildArmor(tag, (TinkersArmor)output.func_77973_b());
        output.func_77982_d(tag);
        if (output.func_77952_i() > output.func_77958_k()) {
            final String error = I18n.func_74837_a("gui.error.not_enough_durability", new Object[] { output.func_77952_i() - output.func_77958_k() });
            throw new TinkerGuiException(error);
        }
        return output;
    }
}
