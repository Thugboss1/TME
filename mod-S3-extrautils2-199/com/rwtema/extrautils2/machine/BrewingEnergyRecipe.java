// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import net.minecraftforge.common.brewing.IBrewingRecipe;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.stream.Stream;
import com.rwtema.extrautils2.ExtraUtils2;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraft.init.PotionTypes;
import com.google.common.collect.Iterables;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraftforge.common.brewing.AbstractBrewingRecipe;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraft.potion.PotionHelper;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraft.potion.Potion;
import net.minecraft.item.Item;
import net.minecraft.potion.PotionType;
import java.util.HashMap;

class BrewingEnergyRecipe extends EnergyBaseRecipe
{
    private HashMap<PotionType, Integer> types;
    private HashMap<Item, Integer> potions;
    private int prevSize;
    
    BrewingEnergyRecipe() {
        this.types = new HashMap<PotionType, Integer>();
        this.potions = new HashMap<Item, Integer>();
        this.prevSize = -1;
    }
    
    public void checkTypes() {
        final int curSize = PotionType.field_185176_a.func_148742_b().size() + Potion.field_188414_b.func_148742_b().size() + BrewingRecipeRegistry.getRecipes().size();
        if (curSize != this.prevSize) {
            this.prevSize = curSize;
            this.types.clear();
            this.potions.clear();
            for (final PotionHelper.MixPredicate<Item> predicate : PotionHelper.field_185214_b) {
                this.potions.put(CompatHelper112.getPotionInput(predicate), 0);
            }
            for (final PotionHelper.MixPredicate<Item> predicate : PotionHelper.field_185214_b) {
                this.potions.remove(CompatHelper112.getPotionOutput(predicate));
            }
            this.potions.put((Item)Items.field_151068_bn, 0);
            boolean flag;
            do {
                flag = false;
                for (final PotionHelper.MixPredicate<Item> predicate2 : PotionHelper.field_185214_b) {
                    if (this.potions.containsKey(CompatHelper112.getPotionInput(predicate2)) && !this.potions.containsKey(CompatHelper112.getPotionOutput(predicate2))) {
                        this.potions.put(CompatHelper112.getPotionOutput(predicate2), this.potions.get(CompatHelper112.getPotionInput(predicate2)) + 1);
                        flag = true;
                    }
                }
            } while (flag);
            List<Pair<PotionType, PotionType>> links = new ArrayList<Pair<PotionType, PotionType>>();
            links.addAll((Collection<? extends Pair<PotionType, PotionType>>)PotionHelper.field_185213_a.stream().map(CompatHelper112::createLink).collect(Collectors.toList()));
            links.addAll((Collection<? extends Pair<PotionType, PotionType>>)BrewingRecipeRegistry.getRecipes().stream().filter(t -> t instanceof AbstractBrewingRecipe).map(t -> this.createLink((AbstractBrewingRecipe)t)).collect(Collectors.toList()));
            links = links.stream().filter(t -> t.getLeft() != null && t.getRight() != null && t.getLeft() != t.getRight()).collect((Collector<? super Object, ?, List<Pair<PotionType, PotionType>>>)Collectors.toList());
            final LinkedHashSet<PotionType> set = new LinkedHashSet<PotionType>();
            Iterables.addAll((Collection)set, (Iterable)PotionType.field_185176_a);
            set.addAll((Collection<?>)links.stream().map((Function<? super Object, ?>)Pair::getLeft).collect((Collector<? super Object, ?, Collection<? extends PotionType>>)Collectors.toList()));
            set.addAll((Collection<?>)links.stream().map((Function<? super Object, ?>)Pair::getRight).collect((Collector<? super Object, ?, Collection<? extends PotionType>>)Collectors.toList()));
            this.types.put(PotionTypes.field_185230_b, 0);
            do {
                flag = false;
                for (final Pair<PotionType, PotionType> predicate3 : links) {
                    if (this.types.containsKey(predicate3.getLeft()) && !this.types.containsKey(predicate3.getRight())) {
                        this.types.put((PotionType)predicate3.getRight(), this.types.get(predicate3.getLeft()) + 1);
                        flag = true;
                    }
                }
            } while (flag);
            for (final PotionType type : set) {
                LogHelper.info(PotionType.field_185176_a.func_177774_c((Object)type) + " " + this.types.get(type), new Object[0]);
            }
        }
    }
    
    public Pair<PotionType, PotionType> createLink(final AbstractBrewingRecipe recipe) {
        return (Pair<PotionType, PotionType>)Pair.of((Object)this.getPotionFromItem(recipe.getInput()), (Object)this.getPotionFromItem(recipe.getOutput()));
    }
    
    @Nullable
    private PotionType getPotionFromItem(final ItemStack input) {
        final NBTTagCompound tag = input.func_77978_p();
        if (tag == null) {
            if (input.func_77973_b() == Items.field_151068_bn) {
                return PotionTypes.field_185230_b;
            }
            return null;
        }
        else {
            final ResourceLocation potion = new ResourceLocation(tag.func_74779_i("Potion"));
            if (!PotionType.field_185176_a.func_148741_d((Object)potion)) {
                return null;
            }
            return (PotionType)PotionType.field_185176_a.func_82594_a((Object)potion);
        }
    }
    
    @Override
    public int getEnergyOutput(@Nonnull final ItemStack stack) {
        this.checkTypes();
        final Integer j = this.potions.get(stack.func_77973_b());
        if (j == null) {
            return 0;
        }
        final PotionType type = this.getPotionFromItem(stack);
        if (type == null) {
            return 0;
        }
        final Integer i = this.types.get(type);
        if (i == null) {
            return 0;
        }
        return (int)(100.0 * Math.pow(4.0, Math.min(6, i + j)));
    }
    
    @Override
    protected float getEnergyRate(@Nonnull final ItemStack stack) {
        this.checkTypes();
        final Integer j = this.potions.get(stack.func_77973_b());
        if (j == null) {
            return 0.0f;
        }
        final PotionType type = this.getPotionFromItem(stack);
        if (type == null) {
            return 0.0f;
        }
        final Integer i = this.types.get(type);
        if (i == null) {
            return 0.0f;
        }
        return (float)(int)(Math.pow(2.0, i + j) * 10.0);
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getInputValues() {
        this.checkTypes();
        return Stream.concat(Stream.concat((Stream<?>)ExtraUtils2.proxy.getSubItems((Item)Items.field_151068_bn).stream(), (Stream<?>)ExtraUtils2.proxy.getSubItems((Item)Items.field_185156_bI).stream()), (Stream<?>)ExtraUtils2.proxy.getSubItems((Item)Items.field_185155_bH).stream()).filter(t -> this.getEnergyOutput(t) > 0).collect((Collector<? super Object, ?, Collection<ItemStack>>)Collectors.toList());
    }
    
    @Nullable
    @Override
    public ItemStack getContainer(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return StackHelper.empty();
        }
        final Item item = stack.func_77973_b();
        if (item == Items.field_151068_bn || item == Items.field_185155_bH || item == Items.field_185156_bI) {
            return new ItemStack(Items.field_151069_bo);
        }
        return super.getContainer(stack);
    }
}
