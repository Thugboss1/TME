// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import java.util.Collections;
import net.minecraft.init.Blocks;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.util.IWithID;
import net.minecraft.nbt.JsonToNBT;
import java.util.Objects;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import java.util.regex.Pattern;

public class RayMatcher
{
    private static final Pattern PROPERTY_PATTERN;
    public Type type;
    public String match;
    public final Map<String, String> properties;
    public NBTTagCompound nbtData;
    
    public RayMatcher() {
        this.type = Type.BLOCK_ID;
        this.match = "";
        this.properties = new HashMap<String, String>();
        this.nbtData = null;
    }
    
    public void writeData(final NBTTagCompound nbt) {
        nbt.func_74778_a("match_type", this.type.getId());
        nbt.func_74778_a("match", this.match);
        if (!this.properties.isEmpty()) {
            final NBTTagCompound nbt2 = new NBTTagCompound();
            for (final Map.Entry<String, String> entry : this.properties.entrySet()) {
                nbt2.func_74778_a((String)entry.getKey(), (String)entry.getValue());
            }
            nbt.func_74782_a("properties", (NBTBase)nbt2);
        }
        if (this.nbtData != null && !this.nbtData.func_82582_d()) {
            nbt.func_74782_a("nbt", (NBTBase)this.nbtData);
        }
    }
    
    public void readData(final NBTTagCompound nbt) {
        this.type = (Type)Type.NAME_MAP.get(nbt.func_74779_i("match_type"));
        this.match = nbt.func_74779_i("match");
        this.properties.clear();
        final NBTTagCompound nbt2 = nbt.func_74775_l("properties");
        for (final String s : nbt2.func_150296_c()) {
            this.properties.put(s, nbt2.func_74779_i(s));
        }
        this.nbtData = nbt.func_74775_l("nbt");
        if (this.nbtData.func_82582_d()) {
            this.nbtData = null;
        }
    }
    
    public void writeNetData(final DataOut data) {
        Type.NAME_MAP.write(data, (Object)this.type);
        data.writeString(this.match);
        data.writeMap((Map)this.properties, DataOut.STRING, DataOut.STRING);
        data.writeNBT(this.nbtData);
    }
    
    public void readNetData(final DataIn data) {
        this.type = (Type)Type.NAME_MAP.read(data);
        this.match = data.readString();
        data.readMap((Map)this.properties, DataIn.STRING, DataIn.STRING);
        this.nbtData = data.readNBT();
    }
    
    public boolean stringMatches(final Data data) {
        if (this.match.isEmpty()) {
            return false;
        }
        switch (this.type) {
            case BLOCK_ID: {
                return this.match.equals(data.blockId);
            }
            case BLOCK_ENTITY_ID: {
                return this.match.equals(data.blockEntityId);
            }
            case BLOCK_ENTITY_CLASS: {
                return this.match.equals(data.blockEntityClass);
            }
            case ENTITY_ID: {
                return this.match.equals(data.entityId);
            }
            case ENTITY_CLASS: {
                return this.match.equals(data.entityClass);
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean propertiesMatch(final Data data) {
        if (this.type.nbt) {
            if (this.nbtData == null || this.nbtData.func_82582_d()) {
                return true;
            }
            final NBTTagCompound n = data.getNBT();
            if (n == null || n.func_82582_d()) {
                return false;
            }
            for (final String key : this.nbtData.func_150296_c()) {
                if (!Objects.equals(this.nbtData.func_74781_a(key), n.func_74781_a(key))) {
                    return false;
                }
            }
            return true;
        }
        else {
            if (this.properties.isEmpty() || !this.type.block) {
                return true;
            }
            if (this.properties.size() > data.getBlockProperties().size()) {
                return false;
            }
            for (final Map.Entry<String, String> entry : this.properties.entrySet()) {
                final String s = data.getBlockProperties().get(entry.getKey());
                if (s == null || !s.equals(entry.getValue())) {
                    return false;
                }
            }
            return true;
        }
    }
    
    public boolean matches(final Data data) {
        return data != Data.EMPTY && this.stringMatches(data) && this.propertiesMatch(data);
    }
    
    public String getPropertyString() {
        if (this.type.nbt) {
            return (this.nbtData == null) ? "" : this.nbtData.toString();
        }
        if (this.properties.isEmpty()) {
            return "";
        }
        final StringBuilder builder = new StringBuilder();
        boolean first = true;
        for (final Map.Entry<String, String> entry : this.properties.entrySet()) {
            if (first) {
                first = false;
            }
            else {
                builder.append(',');
            }
            builder.append(entry.getKey());
            builder.append('=');
            builder.append(entry.getValue());
        }
        return builder.toString();
    }
    
    public void setPropertyString(final String s) {
        this.properties.clear();
        this.nbtData = null;
        if (this.type.nbt) {
            if (!s.isEmpty()) {
                try {
                    this.nbtData = JsonToNBT.func_180713_a(s);
                }
                catch (final Exception ex) {}
            }
            return;
        }
        for (final String s2 : s.split(",")) {
            final String[] s3 = s2.split("=", 2);
            if (s3.length == 2) {
                this.properties.put(s3[0], s3[1]);
            }
        }
    }
    
    static {
        PROPERTY_PATTERN = Pattern.compile("(\\w+)(\\=|\\=\\=|\\>\\=|\\<\\=|\\>|\\<|\\!\\=)(\\w+)");
    }
    
    public enum Type implements IWithID
    {
        BLOCK_ID("block_id", true, false), 
        BLOCK_ENTITY_ID("block_entity_id", true, true), 
        BLOCK_ENTITY_CLASS("block_entity_class", true, true), 
        ENTITY_ID("entity_id", false, true), 
        ENTITY_CLASS("entity_class", false, true);
        
        public static final NameMap<Type> NAME_MAP;
        private final String name;
        public final boolean block;
        public final boolean nbt;
        
        private Type(final String n, final boolean b, final boolean nb) {
            this.name = n;
            this.block = b;
            this.nbt = nb;
        }
        
        public String getId() {
            return this.name;
        }
        
        static {
            NAME_MAP = NameMap.createWithBaseTranslationKey((Object)Type.BLOCK_ID, "ftbquests.raymatcher", (Object[])values());
        }
    }
    
    public static class Data
    {
        public static final Data EMPTY;
        private final IBlockState state;
        private final TileEntity tileEntity;
        private final Entity entity;
        public final String blockId;
        public final String blockEntityClass;
        public final String blockEntityId;
        public final String entityClass;
        public final String entityId;
        private boolean readProperties;
        private boolean readNBT;
        private Map<String, String> blockProperties;
        private NBTTagCompound nbt;
        
        public static Data get(final IBlockState state, @Nullable final TileEntity tileEntity, @Nullable final Entity entity) {
            if (state == BlockUtils.AIR_STATE && tileEntity == null && entity == null) {
                return Data.EMPTY;
            }
            return new Data(state, tileEntity, entity);
        }
        
        public static Data get(final World world, @Nullable final RayTraceResult ray) {
            if (ray == null || ray.field_72313_a == RayTraceResult.Type.MISS) {
                return Data.EMPTY;
            }
            if (ray.field_72313_a == RayTraceResult.Type.BLOCK) {
                return get(world.func_180495_p(ray.func_178782_a()), world.func_175625_s(ray.func_178782_a()), ray.field_72308_g);
            }
            if (ray.field_72308_g != null) {
                return get(BlockUtils.AIR_STATE, null, ray.field_72308_g);
            }
            return Data.EMPTY;
        }
        
        public static Data get(final EntityPlayer player) {
            return get(player.field_70170_p, MathUtils.rayTrace(player, true));
        }
        
        private Data() {
            this.state = Blocks.field_150350_a.func_176223_P();
            this.tileEntity = null;
            this.entity = null;
            this.blockId = "";
            this.blockProperties = Collections.emptyMap();
            this.blockEntityClass = "null";
            this.blockEntityId = "null";
            this.entityClass = "null";
            this.entityId = "null";
        }
        
        private Data(final IBlockState s, @Nullable final TileEntity te, @Nullable final Entity e) {
            this.state = s;
            this.tileEntity = te;
            this.entity = e;
            this.blockId = String.valueOf(this.state.func_177230_c().getRegistryName());
            if (this.tileEntity == null) {
                final String s2 = "null";
                this.blockEntityId = s2;
                this.blockEntityClass = s2;
            }
            else {
                this.blockEntityClass = this.tileEntity.getClass().getName();
                this.blockEntityId = String.valueOf(TileEntity.func_190559_a((Class)this.tileEntity.getClass()));
            }
            if (this.entity == null) {
                final String s3 = "";
                this.entityId = s3;
                this.entityClass = s3;
            }
            else {
                this.entityClass = this.entity.getClass().getName();
                final EntityEntry entityEntry = EntityRegistry.getEntry((Class)this.entity.getClass());
                this.entityId = ((entityEntry == null) ? "null" : String.valueOf(entityEntry.getRegistryName()));
            }
        }
        
        public Map<String, String> getBlockProperties() {
            if (this.readProperties) {
                return this.blockProperties;
            }
            this.blockProperties = new HashMap<String, String>();
            for (final Map.Entry<? extends IProperty, ? extends Comparable> entry : this.state.func_177228_b().entrySet()) {
                this.blockProperties.put(((IProperty)entry.getKey()).func_177701_a(), ((IProperty)entry.getKey()).func_177702_a((Comparable)entry.getValue()));
            }
            this.readProperties = true;
            return this.blockProperties;
        }
        
        @Nullable
        public NBTTagCompound getNBT() {
            if (this.readNBT) {
                return this.nbt;
            }
            this.nbt = null;
            if (this.tileEntity != null) {
                this.nbt = this.tileEntity.serializeNBT();
            }
            else if (this.entity != null) {
                this.nbt = this.entity.serializeNBT();
            }
            return this.nbt;
        }
        
        @Override
        public String toString() {
            final NBTTagCompound nbt = new SNBTTagCompound();
            nbt.func_74778_a("state", this.state.toString());
            nbt.func_74757_a("tileEntity", this.tileEntity != null);
            nbt.func_74757_a("entity", this.entity != null);
            nbt.func_74778_a("blockId", this.blockId);
            nbt.func_74778_a("blockEntityClass", this.blockEntityClass);
            nbt.func_74778_a("blockEntityId", this.blockEntityId);
            nbt.func_74778_a("entityClass", this.entityClass);
            nbt.func_74778_a("entityId", this.entityId);
            nbt.func_74778_a("blockProperties", this.getBlockProperties().toString());
            if (this.getNBT() != null) {
                nbt.func_74782_a("nbt", (NBTBase)this.getNBT());
            }
            else {
                nbt.func_74778_a("nbt", "null");
            }
            return NBTUtils.getColoredNBTString((NBTBase)nbt);
        }
        
        static {
            EMPTY = new Data();
        }
    }
    
    @FunctionalInterface
    public interface NBTSupplier
    {
        @Nullable
        NBTTagCompound get();
    }
}
