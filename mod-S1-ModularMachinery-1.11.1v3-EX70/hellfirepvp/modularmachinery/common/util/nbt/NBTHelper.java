// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import com.google.common.base.Optional;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.nbt.NBTTagList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;

public class NBTHelper
{
    public static void setBlockState(final NBTTagCompound cmp, final String key, final IBlockState state) {
        final NBTTagCompound serialized = getBlockStateNBTTag(state);
        if (serialized != null) {
            cmp.func_74782_a(key, (NBTBase)serialized);
        }
    }
    
    @Nullable
    public static IBlockState getBlockState(final NBTTagCompound cmp, final String key) {
        return getBlockStateFromTag(cmp.func_74775_l(key));
    }
    
    @Nullable
    public static NBTTagCompound getBlockStateNBTTag(final IBlockState state) {
        if (state.func_177230_c().getRegistryName() == null) {
            return null;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("registryName", state.func_177230_c().getRegistryName().toString());
        final NBTTagList properties = new NBTTagList();
        for (final IProperty property : state.func_177227_a()) {
            final NBTTagCompound propTag = new NBTTagCompound();
            try {
                propTag.func_74778_a("value", property.func_177702_a(state.func_177229_b(property)));
            }
            catch (final Exception exc) {
                return null;
            }
            propTag.func_74778_a("property", property.func_177701_a());
            properties.func_74742_a((NBTBase)propTag);
        }
        tag.func_74782_a("properties", (NBTBase)properties);
        return tag;
    }
    
    @Nullable
    public static <T extends Comparable<T>> IBlockState getBlockStateFromTag(final NBTTagCompound cmp) {
        final ResourceLocation key = new ResourceLocation(cmp.func_74779_i("registryName"));
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(key);
        if (block == null || block == Blocks.field_150350_a) {
            return null;
        }
        IBlockState state = block.func_176223_P();
        final Collection<IProperty<?>> properties = state.func_177227_a();
        final NBTTagList list = cmp.func_150295_c("properties", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound propertyTag = list.func_150305_b(i);
            final String valueStr = propertyTag.func_74779_i("value");
            final String propertyStr = propertyTag.func_74779_i("property");
            final IProperty<T> match = (IProperty<T>)MiscUtils.iterativeSearch(properties, prop -> prop.func_177701_a().equalsIgnoreCase(propertyStr));
            if (match != null) {
                try {
                    final Optional<T> opt = (Optional<T>)match.func_185929_b(valueStr);
                    if (opt.isPresent()) {
                        state = state.func_177226_a((IProperty)match, (Comparable)opt.get());
                    }
                }
                catch (final Exception ex) {}
            }
        }
        return state;
    }
}
