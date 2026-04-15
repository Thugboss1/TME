// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import org.apache.logging.log4j.LogManager;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import com.google.common.base.Optional;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.google.common.annotations.VisibleForTesting;
import com.bloodnbonesgaming.lib.util.data.MinMaxBoundsDouble;
import org.apache.commons.lang3.math.NumberUtils;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.StringUtils;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.nbt.NBTTagCompound;
import org.apache.logging.log4j.Logger;

public final class NbtUtilExtended
{
    private static final Logger LOGGER;
    
    @Nullable
    public static GameProfile readGameProfileFromNBT(final NBTTagCompound compound) {
        String s = null;
        String s2 = null;
        if (compound.func_150297_b("Name", 8)) {
            s = compound.func_74779_i("Name");
        }
        Label_0040: {
            if (!compound.func_150297_b("Id", 8)) {
                break Label_0040;
            }
            s2 = compound.func_74779_i("Id");
            try {
                UUID uuid;
                try {
                    uuid = UUID.fromString(s2);
                }
                catch (final Throwable var12) {
                    uuid = null;
                }
                final GameProfile gameprofile = new GameProfile(uuid, s);
                if (compound.func_150297_b("Properties", 10)) {
                    final NBTTagCompound nbttagcompound = compound.func_74775_l("Properties");
                    for (final String s3 : nbttagcompound.func_150296_c()) {
                        final NBTTagList nbttaglist = nbttagcompound.func_150295_c(s3, 10);
                        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                            final NBTTagCompound nbttagcompound2 = nbttaglist.func_150305_b(i);
                            final String s4 = nbttagcompound2.func_74779_i("Value");
                            if (nbttagcompound2.func_150297_b("Signature", 8)) {
                                gameprofile.getProperties().put((Object)s3, (Object)new Property(s3, s4, nbttagcompound2.func_74779_i("Signature")));
                            }
                            else {
                                gameprofile.getProperties().put((Object)s3, (Object)new Property(s3, s4));
                            }
                        }
                    }
                }
                return gameprofile;
            }
            catch (final Throwable var13) {
                return null;
            }
        }
    }
    
    public static NBTTagCompound writeGameProfile(final NBTTagCompound tagCompound, final GameProfile profile) {
        if (!StringUtils.func_151246_b(profile.getName())) {
            tagCompound.func_74778_a("Name", profile.getName());
        }
        if (profile.getId() != null) {
            tagCompound.func_74778_a("Id", profile.getId().toString());
        }
        if (!profile.getProperties().isEmpty()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            for (final String s : profile.getProperties().keySet()) {
                final NBTTagList nbttaglist = new NBTTagList();
                for (final Property property : profile.getProperties().get((Object)s)) {
                    final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
                    nbttagcompound2.func_74778_a("Value", property.getValue());
                    if (property.hasSignature()) {
                        nbttagcompound2.func_74778_a("Signature", property.getSignature());
                    }
                    nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
                }
                nbttagcompound.func_74782_a(s, (NBTBase)nbttaglist);
            }
            tagCompound.func_74782_a("Properties", (NBTBase)nbttagcompound);
        }
        return tagCompound;
    }
    
    @VisibleForTesting
    public static boolean areNBTEquals(final NBTBase nbt1, final NBTBase nbt2, final boolean compareTagList) {
        if (nbt1 == nbt2) {
            return true;
        }
        if (nbt1 == null) {
            return true;
        }
        if (nbt2 == null) {
            return false;
        }
        if (nbt1 instanceof NBTTagString && (nbt2 instanceof NBTTagFloat || nbt2 instanceof NBTTagByte || nbt2 instanceof NBTTagLong || nbt2 instanceof NBTTagShort || nbt2 instanceof NBTTagInt || nbt2 instanceof NBTTagDouble)) {
            float nbtValue;
            if (nbt2 instanceof NBTTagFloat) {
                nbtValue = ((NBTTagFloat)nbt2).func_150288_h();
            }
            else if (nbt2 instanceof NBTTagByte) {
                nbtValue = ((NBTTagByte)nbt2).func_150288_h();
            }
            else if (nbt2 instanceof NBTTagLong) {
                nbtValue = ((NBTTagLong)nbt2).func_150288_h();
            }
            else if (nbt2 instanceof NBTTagShort) {
                nbtValue = ((NBTTagShort)nbt2).func_150288_h();
            }
            else if (nbt2 instanceof NBTTagInt) {
                nbtValue = ((NBTTagInt)nbt2).func_150288_h();
            }
            else {
                if (!(nbt2 instanceof NBTTagDouble)) {
                    return nbt1.equals((Object)nbt2);
                }
                nbtValue = ((NBTTagDouble)nbt2).func_150288_h();
            }
            final String string = ((NBTTagString)nbt1).func_150285_a_();
            if (string.contains("~")) {
                if (string.startsWith("~")) {
                    final String max = string.substring(1).trim();
                    if (NumberUtils.isCreatable(max)) {
                        final MinMaxBoundsDouble bounds = new MinMaxBoundsDouble(null, NumberUtils.createNumber(max).doubleValue());
                        return bounds.func_192514_a(nbtValue);
                    }
                }
                else if (string.endsWith("~")) {
                    final String min = string.substring(0, string.length() - 1);
                    if (NumberUtils.isCreatable(min)) {
                        final MinMaxBoundsDouble bounds = new MinMaxBoundsDouble(NumberUtils.createNumber(min).doubleValue(), null);
                        return bounds.func_192514_a(nbtValue);
                    }
                }
                else {
                    final String[] split = string.split("~");
                    if (NumberUtils.isCreatable(split[0].trim()) && NumberUtils.isCreatable(split[1].trim())) {
                        final MinMaxBoundsDouble bounds = new MinMaxBoundsDouble(NumberUtils.createNumber(split[0]).doubleValue(), NumberUtils.createNumber(split[1]).doubleValue());
                        return bounds.func_192514_a(nbtValue);
                    }
                }
            }
            else if (NumberUtils.isCreatable(string)) {
                final MinMaxBoundsDouble bounds2 = new MinMaxBoundsDouble(NumberUtils.createNumber(string).doubleValue(), NumberUtils.createNumber(string).doubleValue());
                return bounds2.func_192514_a(nbtValue);
            }
        }
        else {
            if (!nbt1.getClass().equals(nbt2.getClass())) {
                return false;
            }
            if (nbt1 instanceof NBTTagCompound) {
                final NBTTagCompound nbttagcompound = (NBTTagCompound)nbt1;
                final NBTTagCompound nbttagcompound2 = (NBTTagCompound)nbt2;
                for (final String s : nbttagcompound.func_150296_c()) {
                    final NBTBase nbtbase1 = nbttagcompound.func_74781_a(s);
                    if (!areNBTEquals(nbtbase1, nbttagcompound2.func_74781_a(s), compareTagList)) {
                        return false;
                    }
                }
                return true;
            }
            if (nbt1 instanceof NBTTagList && compareTagList) {
                final NBTTagList nbttaglist = (NBTTagList)nbt1;
                final NBTTagList nbttaglist2 = (NBTTagList)nbt2;
                if (nbttaglist.func_82582_d()) {
                    return nbttaglist2.func_82582_d();
                }
                for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                    final NBTBase nbtbase2 = nbttaglist.func_179238_g(i);
                    boolean flag = false;
                    for (int j = 0; j < nbttaglist2.func_74745_c(); ++j) {
                        if (areNBTEquals(nbtbase2, nbttaglist2.func_179238_g(j), compareTagList)) {
                            flag = true;
                            break;
                        }
                    }
                    if (!flag) {
                        return false;
                    }
                }
                return true;
            }
        }
        return nbt1.equals((Object)nbt2);
    }
    
    public static NBTTagCompound createUUIDTag(final UUID uuid) {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.func_74772_a("M", uuid.getMostSignificantBits());
        nbttagcompound.func_74772_a("L", uuid.getLeastSignificantBits());
        return nbttagcompound;
    }
    
    public static UUID getUUIDFromTag(final NBTTagCompound tag) {
        return new UUID(tag.func_74763_f("M"), tag.func_74763_f("L"));
    }
    
    public static BlockPos getPosFromTag(final NBTTagCompound tag) {
        return new BlockPos(tag.func_74762_e("X"), tag.func_74762_e("Y"), tag.func_74762_e("Z"));
    }
    
    public static NBTTagCompound createPosTag(final BlockPos pos) {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.func_74768_a("X", pos.func_177958_n());
        nbttagcompound.func_74768_a("Y", pos.func_177956_o());
        nbttagcompound.func_74768_a("Z", pos.func_177952_p());
        return nbttagcompound;
    }
    
    public static IBlockState readBlockState(final NBTTagCompound tag) {
        if (!tag.func_150297_b("Name", 8)) {
            return Blocks.field_150350_a.func_176223_P();
        }
        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(tag.func_74779_i("Name")));
        IBlockState iblockstate = block.func_176223_P();
        if (tag.func_150297_b("Properties", 10)) {
            final NBTTagCompound nbttagcompound = tag.func_74775_l("Properties");
            final BlockStateContainer blockstatecontainer = block.func_176194_O();
            for (final String s : nbttagcompound.func_150296_c()) {
                final IProperty<?> iproperty = (IProperty<?>)blockstatecontainer.func_185920_a(s);
                if (iproperty != null) {
                    iblockstate = setValueHelper(iblockstate, iproperty, s, nbttagcompound, tag);
                }
            }
        }
        return iblockstate;
    }
    
    private static <T extends Comparable<T>> IBlockState setValueHelper(final IBlockState p_193590_0_, final IProperty<T> p_193590_1_, final String p_193590_2_, final NBTTagCompound p_193590_3_, final NBTTagCompound p_193590_4_) {
        final Optional<T> optional = (Optional<T>)p_193590_1_.func_185929_b(p_193590_3_.func_74779_i(p_193590_2_));
        if (optional.isPresent()) {
            return p_193590_0_.func_177226_a((IProperty)p_193590_1_, (Comparable)optional.get());
        }
        NbtUtilExtended.LOGGER.warn("Unable to read property: {} with value: {} for blockstate: {}", (Object)p_193590_2_, (Object)p_193590_3_.func_74779_i(p_193590_2_), (Object)p_193590_4_.toString());
        return p_193590_0_;
    }
    
    public static NBTTagCompound writeBlockState(final NBTTagCompound tag, final IBlockState state) {
        tag.func_74778_a("Name", ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)state.func_177230_c())).toString());
        if (!state.func_177228_b().isEmpty()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
                final IProperty<?> iproperty = entry.getKey();
                nbttagcompound.func_74778_a(iproperty.func_177701_a(), getName(iproperty, entry.getValue()));
            }
            tag.func_74782_a("Properties", (NBTBase)nbttagcompound);
        }
        return tag;
    }
    
    private static <T extends Comparable<T>> String getName(final IProperty<T> p_190010_0_, final Comparable<?> p_190010_1_) {
        return p_190010_0_.func_177702_a((Comparable)p_190010_1_);
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
