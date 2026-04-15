// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.gson;

import com.google.gson.GsonBuilder;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import java.io.IOException;
import net.minecraft.network.datasync.DataParameter;
import javax.annotation.Nonnull;
import net.minecraft.network.PacketBuffer;
import com.google.gson.Gson;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.network.datasync.DataSerializer;

public class Serializers
{
    public static final DataSerializer<EnumDemonWillType> WILL_TYPE_SERIALIZER;
    public static final SerializerBase<EnumFacing> FACING_SERIALIZER;
    public static final SerializerBase<ResourceLocation> RESOURCELOCATION_SERIALIZER;
    public static final SerializerBase<ItemStack> ITEMMETA_SERIALIZER;
    public static final Gson GSON;
    
    static {
        WILL_TYPE_SERIALIZER = (DataSerializer)new DataSerializer<EnumDemonWillType>() {
            public void write(final PacketBuffer buf, @Nonnull final EnumDemonWillType value) {
                buf.func_179249_a((Enum)value);
            }
            
            @Nonnull
            public EnumDemonWillType read(@Nonnull final PacketBuffer buf) {
                try {
                    return (EnumDemonWillType)buf.func_179257_a((Class)EnumDemonWillType.class);
                }
                catch (final Exception e) {
                    System.out.println("Exception when Serializers#read");
                    e.printStackTrace();
                    return EnumDemonWillType.DEFAULT;
                }
            }
            
            public DataParameter<EnumDemonWillType> func_187161_a(final int id) {
                System.out.println("createKey: " + id);
                return (DataParameter<EnumDemonWillType>)new DataParameter(id, (DataSerializer)this);
            }
            
            @Nonnull
            public EnumDemonWillType copyValue(@Nonnull final EnumDemonWillType value) {
                return value;
            }
        };
        FACING_SERIALIZER = new SerializerBase<EnumFacing>() {
            @Override
            public Class<EnumFacing> getType() {
                return EnumFacing.class;
            }
            
            @Override
            public EnumFacing deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
                return EnumFacing.func_176739_a(json.getAsString());
            }
        };
        RESOURCELOCATION_SERIALIZER = new SerializerBase<ResourceLocation>() {
            @Override
            public Class<ResourceLocation> getType() {
                return ResourceLocation.class;
            }
            
            @Override
            public ResourceLocation deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
                final String domain = json.getAsJsonObject().get("domain").getAsString();
                final String path = json.getAsJsonObject().get("path").getAsString();
                return new ResourceLocation(domain, path);
            }
            
            @Override
            public JsonElement serialize(final ResourceLocation src, final Type typeOfSrc, final JsonSerializationContext context) {
                final JsonObject object = new JsonObject();
                object.addProperty("domain", src.func_110624_b());
                object.addProperty("path", src.func_110623_a());
                return (JsonElement)object;
            }
        };
        ITEMMETA_SERIALIZER = new SerializerBase<ItemStack>() {
            @Override
            public Class<ItemStack> getType() {
                return ItemStack.class;
            }
            
            @Override
            public ItemStack deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
                final ResourceLocation registryName = (ResourceLocation)context.deserialize((JsonElement)json.getAsJsonObject().get("registryName").getAsJsonObject(), (Type)ResourceLocation.class);
                final int meta = json.getAsJsonObject().get("meta").getAsInt();
                return new ItemStack((Item)ForgeRegistries.ITEMS.getValue(registryName), 1, meta);
            }
            
            @Override
            public JsonElement serialize(final ItemStack src, final Type typeOfSrc, final JsonSerializationContext context) {
                final JsonObject jsonObject = new JsonObject();
                jsonObject.add("registryName", context.serialize((Object)src.func_77973_b().getRegistryName()));
                jsonObject.addProperty("meta", (Number)src.func_77952_i());
                return (JsonElement)jsonObject;
            }
        };
        GSON = new GsonBuilder().serializeNulls().setPrettyPrinting().disableHtmlEscaping().registerTypeAdapter((Type)Serializers.FACING_SERIALIZER.getType(), (Object)Serializers.FACING_SERIALIZER).registerTypeAdapter((Type)Serializers.RESOURCELOCATION_SERIALIZER.getType(), (Object)Serializers.RESOURCELOCATION_SERIALIZER).registerTypeAdapter((Type)Serializers.ITEMMETA_SERIALIZER.getType(), (Object)Serializers.ITEMMETA_SERIALIZER).create();
    }
}
