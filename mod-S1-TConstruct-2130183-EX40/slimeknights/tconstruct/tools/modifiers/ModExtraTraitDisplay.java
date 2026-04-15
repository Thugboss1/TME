// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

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
import slimeknights.tconstruct.tools.harvest.TinkerHarvestTools;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModExtraTraitDisplay extends Modifier implements IModifierDisplay
{
    public ModExtraTraitDisplay() {
        super("extratrait");
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
    }
    
    @Override
    public int getColor() {
        return 14540253;
    }
    
    @Override
    public List<List<ItemStack>> getItems() {
        return TinkerHarvestTools.pickaxe.getRequiredComponents().stream().map((Function<? super Object, ?>)PartMaterialType::getPossibleParts).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).map((Function<? super Object, ?>)this::getItems).collect((Collector<? super Object, ?, List<List<ItemStack>>>)Collectors.toList());
    }
    
    private List<ItemStack> getItems(final IToolPart part) {
        final List<Material> possibleMaterials = TinkerRegistry.getAllMaterials().stream().filter(part::canUseMaterial).collect((Collector<? super Material, ?, List<Material>>)Collectors.toList());
        final Material material = possibleMaterials.get(new Random().nextInt(possibleMaterials.size()));
        return (List<ItemStack>)ImmutableList.builder().add((Object)part.getItemstackWithMaterial(material)).addAll((Iterable)ModExtraTrait.EMBOSSMENT_ITEMS).build();
    }
}
