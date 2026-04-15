// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.Item;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.List;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.Locale;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessSingle;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessEmpty;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.HashSet;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import java.util.Set;

public class PinkRecipe extends EnergyBaseRecipe
{
    static Set<ItemRef> pinkThings;
    
    @Mod.EventHandler
    public static void oreRegister(final OreDictionary.OreRegisterEvent event) {
        PinkRecipe.pinkThings = null;
    }
    
    @Override
    public int getEnergyOutput(@Nonnull final ItemStack stack) {
        final ItemRef itemRef = ItemRef.wrapNoNBT(stack);
        if (PinkRecipe.pinkThings == null) {
            PinkRecipe.pinkThings = new HashSet<ItemRef>();
            for (final Block block : Block.field_149771_c) {
                for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                    boolean flag = false;
                    if (!flag) {
                        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
                            if (entry.getKey().func_177699_b() == EnumDyeColor.class && entry.getValue() == EnumDyeColor.PINK) {
                                flag = true;
                                break;
                            }
                            if (entry.getKey().func_177701_a().contains("color") && entry.getKey().func_177702_a((Comparable)entry.getValue()).contains("pink")) {
                                flag = true;
                                break;
                            }
                        }
                    }
                    if (flag) {
                        try {
                            for (int i = 0; i < 10; ++i) {
                                final List<ItemStack> drops = block.getDrops((IBlockAccess)BlockAccessEmpty.INSTANCE, BlockAccessSingle.CENTER, state, 300);
                                for (final ItemStack drop : drops) {
                                    if (StackHelper.isNonNull(drop)) {
                                        PinkRecipe.pinkThings.add(ItemRef.wrapCrafting(drop));
                                    }
                                }
                            }
                        }
                        catch (final RuntimeException err) {
                            err.printStackTrace();
                        }
                    }
                }
            }
            for (final String s : OreDictionary.getOreNames()) {
                if (s.toLowerCase(Locale.ROOT).contains("pink")) {
                    for (final ItemStack itemStack : OreDictionary.getOres(s)) {
                        PinkRecipe.pinkThings.add(ItemRef.wrapCrafting(itemStack));
                    }
                }
            }
        }
        if (PinkRecipe.pinkThings.contains(itemRef) || (itemRef.hasMeta() && PinkRecipe.pinkThings.contains(itemRef.toNoMetaVersion()))) {
            return 400;
        }
        return 0;
    }
    
    @Override
    protected float getEnergyRate(@Nonnull final ItemStack stack) {
        return 40.0f;
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getInputValues() {
        return EnergyBaseRecipe.getCreativeStacks(t -> this.getEnergyOutput(t) > 0, null);
    }
    
    static {
        MinecraftForge.EVENT_BUS.register((Object)PinkRecipe.class);
    }
}
