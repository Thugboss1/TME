// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.nbt;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import java.util.stream.Collector;
import net.minecraft.nbt.NBTBase;
import io.github.phantamanta44.libnine.util.math.Vec2i;
import net.minecraft.util.math.Vec3d;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;

public class NBTUtils
{
    public static ChainingTagCompound serializeBlockPos(final BlockPos pos) {
        return new ChainingTagCompound().withInt("x", pos.func_177958_n()).withInt("y", pos.func_177956_o()).withInt("z", pos.func_177952_p());
    }
    
    public static BlockPos deserializeBlockPos(final NBTTagCompound tag) {
        return new BlockPos(tag.func_74762_e("x"), tag.func_74762_e("y"), tag.func_74762_e("z"));
    }
    
    public static ChainingTagCompound serializeWorldBlockPos(final WorldBlockPos pos) {
        return new ChainingTagCompound().withInt("dim", pos.getDimId()).withTag("pos", serializeBlockPos(pos.getPos()));
    }
    
    public static WorldBlockPos deserializeWorldBlockPos(final NBTTagCompound tag) {
        return new WorldBlockPos(tag.func_74762_e("dim"), deserializeBlockPos(tag.func_74775_l("pos")));
    }
    
    public static ChainingTagCompound serializeVec3d(final Vec3d vec) {
        return new ChainingTagCompound().withDouble("x", vec.field_72450_a).withDouble("y", vec.field_72448_b).withDouble("z", vec.field_72449_c);
    }
    
    public static Vec3d deserializeVec3d(final NBTTagCompound tag) {
        return new Vec3d(tag.func_74769_h("x"), tag.func_74769_h("y"), tag.func_74769_h("z"));
    }
    
    public static ChainingTagCompound serializeVec2i(final Vec2i vec) {
        return new ChainingTagCompound().withInt("x", vec.getX()).withInt("y", vec.getY());
    }
    
    public static Vec2i deserializeVec2i(final NBTTagCompound tag) {
        return new Vec2i(tag.func_74762_e("x"), tag.func_74762_e("y"));
    }
    
    public static <T extends NBTBase> Collector<T, NBTTagList, NBTTagList> collectList() {
        return Collector.of(NBTTagList::new, NBTTagList::func_74742_a, NBTUtils::mergeLists, Collector.Characteristics.IDENTITY_FINISH);
    }
    
    public static NBTTagList mergeLists(final NBTTagList a, final NBTTagList b) {
        final NBTTagList result = new NBTTagList();
        for (final NBTBase tag : a) {
            result.func_74742_a(tag);
        }
        for (final NBTBase tag : b) {
            result.func_74742_a(tag);
        }
        return result;
    }
}
