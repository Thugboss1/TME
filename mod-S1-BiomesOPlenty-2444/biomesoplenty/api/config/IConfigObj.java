// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.config;

import net.minecraft.util.ResourceLocation;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import java.util.Set;
import java.util.List;
import com.google.gson.JsonElement;

public interface IConfigObj
{
    JsonElement serializeDefaults();
    
    void addMessage(final String p0);
    
    void addMessage(final String p0, final String p1);
    
    List<String> flushMessages();
    
    boolean isEmpty();
    
    boolean has(final String p0);
    
    Set<String> getKeys();
    
    IConfigObj getObject(final String p0);
    
    ArrayList<IConfigObj> getObjectArray(final String p0);
    
    IConfigObj getObject(final String p0, final boolean p1);
    
    ArrayList<IConfigObj> getObjectArray(final String p0, final boolean p1);
    
    Boolean getBool(final String p0, final Boolean p1);
    
    String getString(final String p0, final String p1);
    
    Integer getInt(final String p0, final Integer p1);
    
    Float getFloat(final String p0, final Float p1);
    
    IBlockState getBlockState(final String p0, final IBlockState p1);
    
    IBlockPosQuery getBlockPosQuery(final String p0, final IBlockPosQuery p1);
    
    ResourceLocation getResourceLocation(final String p0, final ResourceLocation p1);
    
     <E extends Enum> E getEnum(final String p0, final E p1, final Class<E> p2);
    
    Boolean getBool(final String p0);
    
    String getString(final String p0);
    
    Integer getInt(final String p0);
    
    Float getFloat(final String p0);
    
    IBlockState getBlockState(final String p0);
    
    IBlockPosQuery getBlockPosQuery(final String p0);
    
    ResourceLocation getResourceLocation(final String p0);
    
     <E extends Enum> E getEnum(final String p0, final Class<E> p1);
    
    ArrayList<Boolean> getBoolArray(final String p0, final ArrayList<Boolean> p1);
    
    ArrayList<String> getStringArray(final String p0, final ArrayList<String> p1);
    
    ArrayList<Integer> getIntArray(final String p0, final ArrayList<Integer> p1);
    
    ArrayList<Float> getFloatArray(final String p0, final ArrayList<Float> p1);
    
    ArrayList<IBlockState> getBlockStateArray(final String p0, final ArrayList<IBlockState> p1);
    
    ArrayList<IBlockPosQuery> getBlockPosQueryArray(final String p0, final ArrayList<IBlockPosQuery> p1);
    
    ArrayList<ResourceLocation> getResourceLocationArray(final String p0, final ArrayList<ResourceLocation> p1);
    
     <E extends Enum> ArrayList<E> getEnumArray(final String p0, final ArrayList<E> p1, final Class<E> p2);
    
    ArrayList<Boolean> getBoolArray(final String p0);
    
    ArrayList<String> getStringArray(final String p0);
    
    ArrayList<Integer> getIntArray(final String p0);
    
    ArrayList<Float> getFloatArray(final String p0);
    
    ArrayList<IBlockState> getBlockStateArray(final String p0);
    
    ArrayList<IBlockPosQuery> getBlockPosQueryArray(final String p0);
    
    ArrayList<ResourceLocation> getResourceLocationArray(final String p0);
    
     <E extends Enum> ArrayList<E> getEnumArray(final String p0, final Class<E> p1);
}
