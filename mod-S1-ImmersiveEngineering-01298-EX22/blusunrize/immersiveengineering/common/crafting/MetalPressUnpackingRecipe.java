// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import java.util.HashMap;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;

public class MetalPressUnpackingRecipe extends MetalPressRecipe
{
    private final int baseEnergy;
    private HashMap<ComparableItemStack, PackedDelegate> cache;
    
    public MetalPressUnpackingRecipe(final ComparableItemStack mold, final int energy) {
        super(ItemStack.field_190927_a, ItemStack.field_190927_a, mold, energy);
        this.cache = new HashMap<ComparableItemStack, PackedDelegate>();
        this.baseEnergy = energy;
        MetalPressRecipe.deserializers.put("unpacking", nbt -> {
            final ComparableItemStack comp = ComparableItemStack.readFromNBT(nbt.func_74775_l("mapKey"));
            if (this.cache.containsKey(comp)) {
                return (MetalPressRecipe)this.cache.get(comp);
            }
            else {
                new PackedDelegate(comp, new ItemStack(nbt.func_74775_l("output")), IngredientStack.readFromNBT(nbt.func_74775_l("input")), ComparableItemStack.readFromNBT(nbt.func_74775_l("mold")), nbt.func_74762_e("energy"));
                final PackedDelegate packedDelegate;
                final PackedDelegate delegate = packedDelegate;
                this.cache.put(comp, delegate);
                return delegate;
            }
        });
    }
    
    @Override
    public boolean listInJEI() {
        return false;
    }
    
    @Override
    public boolean matches(final ItemStack mold, final ItemStack input) {
        return this.getOutputCached(input) != null;
    }
    
    @Override
    public MetalPressRecipe getActualRecipe(final ItemStack mold, final ItemStack input) {
        return this.getOutputCached(input);
    }
    
    private PackedDelegate getOutputCached(final ItemStack input) {
        final ComparableItemStack comp = new ComparableItemStack(input, true, false);
        if (this.cache.containsKey(comp)) {
            return this.cache.get(comp);
        }
        comp.copy();
        final ItemStack out = MetalPressPackingRecipe.getPackedOutput(1, 1, input);
        final int count = out.func_190916_E();
        if (count != 4 && count != 9) {
            this.cache.put(comp, null);
            return null;
        }
        final ItemStack rePacked = MetalPressPackingRecipe.getPackedOutput((count == 4) ? 2 : 3, count, out);
        if (rePacked.func_190926_b() || !OreDictionary.itemMatches(input, rePacked, true)) {
            this.cache.put(comp, null);
            return null;
        }
        final PackedDelegate delegate = new PackedDelegate(comp, out, Utils.copyStackWithAmount(input, 1), this.mold, this.baseEnergy);
        this.cache.put(comp, delegate);
        return delegate;
    }
    
    public static class PackedDelegate extends MetalPressRecipe
    {
        private final ComparableItemStack mapKey;
        
        public PackedDelegate(final ComparableItemStack mapKey, final ItemStack output, final Object input, final ComparableItemStack mold, final int energy) {
            super(output, input, mold, energy);
            this.mapKey = mapKey;
        }
        
        @Override
        public boolean listInJEI() {
            return false;
        }
        
        @Override
        public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
            nbt.func_74778_a("type", "unpacking");
            nbt.func_74782_a("mapKey", (NBTBase)this.mapKey.writeToNBT(new NBTTagCompound()));
            nbt.func_74782_a("output", (NBTBase)this.output.func_77955_b(new NBTTagCompound()));
            nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
            nbt.func_74782_a("mold", (NBTBase)this.mold.writeToNBT(new NBTTagCompound()));
            nbt.func_74768_a("energy", (int)(this.getTotalProcessEnergy() / PackedDelegate.energyModifier));
            return nbt;
        }
    }
}
