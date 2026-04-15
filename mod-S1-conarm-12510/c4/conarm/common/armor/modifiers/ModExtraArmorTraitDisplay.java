// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import slimeknights.tconstruct.tools.modifiers.ModExtraTrait;
import com.google.common.collect.ImmutableList;
import java.util.Random;
import java.util.function.Predicate;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.tools.IToolPart;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.function.Function;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import c4.conarm.common.ConstructsRegistry;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModExtraArmorTraitDisplay extends Modifier implements IModifierDisplay
{
    public ModExtraArmorTraitDisplay() {
        super("extratrait_armor");
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
    }
    
    public int getColor() {
        return 14540253;
    }
    
    public List<List<ItemStack>> getItems() {
        return ConstructsRegistry.chestplate.getRequiredComponents().stream().map((Function<? super Object, ?>)PartMaterialType::getPossibleParts).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).map((Function<? super Object, ?>)this::getItems).collect((Collector<? super Object, ?, List<List<ItemStack>>>)Collectors.toList());
    }
    
    private List<ItemStack> getItems(final IToolPart part) {
        final List<Material> possibleMaterials = TinkerRegistry.getAllMaterials().stream().filter((Predicate<? super Object>)part::canUseMaterial).collect((Collector<? super Object, ?, List<Material>>)Collectors.toList());
        final Material material = possibleMaterials.get(new Random().nextInt(possibleMaterials.size()));
        return (List<ItemStack>)ImmutableList.builder().add((Object)part.getItemstackWithMaterial(material)).addAll((Iterable)ModExtraTrait.EMBOSSMENT_ITEMS).build();
    }
}
