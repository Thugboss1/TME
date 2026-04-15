// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.EntityDataManager;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.entity.chunkdata.EntityChunkData;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.DataSerializer;
import com.google.common.collect.ImmutableMap;

public class XUEntityManager
{
    public static int id;
    ImmutableMap<DataSerializer<?>, NBT<?, ?>> serializers;
    
    public XUEntityManager() {
        this.serializers = (ImmutableMap<DataSerializer<?>, NBT<?, ?>>)ImmutableMap.builder().put((Object)DataSerializers.field_187191_a, (Object)new NBT<Byte, NBTTagByte>() {
            @Override
            public NBTTagByte write(final Byte aByte) {
                return new NBTTagByte((byte)aByte);
            }
            
            @Override
            public Byte read(final NBTTagByte t) {
                return t.func_150290_f();
            }
        }).put((Object)DataSerializers.field_187200_j, (Object)new NBT<BlockPos, NBTTagLong>() {
            @Override
            public NBTTagLong write(final BlockPos blockPos) {
                return new NBTTagLong(blockPos.func_177986_g());
            }
            
            @Override
            public BlockPos read(final NBTTagLong t) {
                return BlockPos.func_177969_a(t.func_150291_c());
            }
        }).put((Object)DataSerializers.field_187198_h, (Object)new NBT<Boolean, NBTTagByte>() {
            @Override
            public NBTTagByte write(final Boolean aBoolean) {
                return new NBTTagByte((byte)(((boolean)aBoolean) ? 1 : 0));
            }
            
            @Override
            public Boolean read(final NBTTagByte t) {
                return t.func_150290_f() != 0;
            }
        }).put((Object)DataSerializers.field_187202_l, (Object)new NBT<EnumFacing, NBTTagByte>() {
            @Override
            public NBTTagByte write(final EnumFacing facing) {
                return new NBTTagByte((byte)facing.ordinal());
            }
            
            @Override
            public EnumFacing read(final NBTTagByte t) {
                return EnumFacing.values()[t.func_150290_f()];
            }
        }).build();
    }
    
    public static void init() {
        registerEntity(EntityBoomerang.class, 64, 5, true);
        registerEntity(EntityChunkData.class, 64, Integer.MAX_VALUE, false);
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                RenderingRegistry.registerEntityRenderingHandler((Class)EntityBoomerang.class, RenderEntityBoomerang::new);
            }
        });
    }
    
    private static void registerEntity(final Class<? extends Entity> clazz, final int trackingRange, final int updateFrequency, final boolean sendsVelocityUpdates) {
        String name = clazz.getSimpleName().toLowerCase();
        if (name.startsWith("entity")) {
            name = name.replace("entity", "");
        }
        CompatHelper.registerEntity(clazz, trackingRange, updateFrequency, sendsVelocityUpdates, name, XUEntityManager.id);
        ++XUEntityManager.id;
    }
    
    public static void readEntityDataManagersFromNBT(final EntityDataManager watcher, final NBTTagCompound tags) {
    }
    
    public static void writeEntityDataManagersToNBT(final EntityDataManager watcher, final NBTTagCompound tags) {
    }
    
    static {
        XUEntityManager.id = 0;
    }
    
    private interface NBT<T, K extends NBTBase>
    {
        K write(final T p0);
        
        T read(final K p0);
    }
}
