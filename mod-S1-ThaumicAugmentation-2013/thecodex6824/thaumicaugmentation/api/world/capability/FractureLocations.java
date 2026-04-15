// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world.capability;

import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.Collection;
import net.minecraft.world.chunk.Chunk;
import java.lang.ref.WeakReference;
import net.minecraft.util.math.BlockPos;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class FractureLocations implements IFractureLocations, INBTSerializable<NBTTagCompound>
{
    private HashSet<BlockPos> positions;
    private WeakReference<Chunk> chunk;
    
    public FractureLocations() {
        this.positions = new HashSet<BlockPos>();
    }
    
    public FractureLocations(final Chunk c) {
        this();
        this.chunk = new WeakReference<Chunk>(c);
    }
    
    @Override
    public void setChunk(final Chunk c) {
        this.chunk = new WeakReference<Chunk>(c);
    }
    
    @Override
    public boolean hasFracture() {
        return !this.positions.isEmpty();
    }
    
    @Override
    public Collection<BlockPos> getFractureLocations() {
        return this.positions;
    }
    
    @Override
    public void addFractureLocation(final BlockPos pos) {
        this.positions.add(pos.func_185334_h());
        if (this.chunk != null && this.chunk.get() != null) {
            this.chunk.get().func_76630_e();
        }
    }
    
    @Override
    public void removeFractureLocation(final BlockPos pos) {
        this.positions.remove(pos.func_185334_h());
        if (this.chunk != null && this.chunk.get() != null) {
            this.chunk.get().func_76630_e();
        }
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        for (int i = 0; i < Integer.MAX_VALUE; ++i) {
            final String str = Integer.toString(i);
            if (!nbt.func_150297_b(str, 10)) {
                break;
            }
            final int[] coord = nbt.func_74775_l(str).func_74759_k("pos");
            if (coord.length != 3) {
                ThaumicAugmentation.getLogger().warn("A CapabilityFractureLocation instance contained invalid position data!");
                break;
            }
            this.positions.add(new BlockPos(coord[0], coord[1], coord[2]));
        }
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        final BlockPos[] arr = this.positions.toArray(new BlockPos[this.positions.size()]);
        for (int i = 0; i < arr.length; ++i) {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74783_a("pos", new int[] { arr[i].func_177958_n(), arr[i].func_177956_o(), arr[i].func_177952_p() });
            tag.func_74782_a(Integer.toString(i), (NBTBase)nbt);
        }
        return tag;
    }
}
