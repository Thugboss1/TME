// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import java.util.Random;
import com.google.common.collect.Lists;
import net.minecraft.world.WorldProvider;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.world.storage.WorldSavedData;

public class VampirismWorldData extends WorldSavedData
{
    private static final String IDENTIFIER = "vampirism";
    private final List<BlockPos> vampireDungeons;
    private World world;
    
    @Nonnull
    public static VampirismWorldData get(@Nonnull final World world) {
        final String s = fileNameForProvider(world.field_73011_w);
        VampirismWorldData data = (VampirismWorldData)world.getPerWorldStorage().func_75742_a((Class)VampirismWorldData.class, s);
        if (data == null) {
            data = new VampirismWorldData(world);
            world.getPerWorldStorage().func_75745_a(s, (WorldSavedData)data);
        }
        else {
            data.world = world;
        }
        return data;
    }
    
    private static String fileNameForProvider(final WorldProvider provider) {
        return "vampirism" + provider.func_186058_p().func_186067_c();
    }
    
    public VampirismWorldData(final String name) {
        super(name);
        this.vampireDungeons = Lists.newLinkedList();
    }
    
    private VampirismWorldData(final World world) {
        this(fileNameForProvider(world.field_73011_w));
        this.world = world;
        this.func_76185_a();
    }
    
    public void addNewVampireDungeon(@Nonnull final BlockPos pos) {
        this.vampireDungeons.add(pos);
        this.func_76185_a();
    }
    
    @Nullable
    public BlockPos getRandomVampireDungeon(final Random rng) {
        return (this.vampireDungeons.size() == 0) ? null : this.vampireDungeons.get(rng.nextInt(this.vampireDungeons.size()));
    }
    
    public void onAltarInspirationDestroyed(final BlockPos pos) {
        if (this.vampireDungeons.remove(pos)) {
            this.func_76185_a();
        }
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("vampire_dungeons")) {
            this.vampireDungeons.clear();
            final NBTTagList dungeons = nbt.func_150295_c("vampire_dungeons", 10);
            for (int i = 0; i < dungeons.func_74745_c(); ++i) {
                final NBTTagCompound tag = dungeons.func_150305_b(i);
                this.vampireDungeons.add(NBTUtil.func_186861_c(tag));
            }
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound compound) {
        final NBTTagList dungeons = new NBTTagList();
        for (final BlockPos pos : this.vampireDungeons) {
            dungeons.func_74742_a((NBTBase)NBTUtil.func_186859_a(pos));
        }
        compound.func_74782_a("vampire_dungeons", (NBTBase)dungeons);
        return compound;
    }
}
