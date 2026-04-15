// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import java.util.List;

public interface IConfigValue<E extends IConfigValue>
{
    boolean getBoolean();
    
    String getString();
    
    int getInt();
    
    int getHex();
    
    double getDouble();
    
    E setDefaultBoolean(final boolean p0);
    
    E setDefaultString(final String p0);
    
    E setDefaultInt(final int p0);
    
    E setDefaultHex(final int p0);
    
    E setDefaultDouble(final double p0);
    
    E setBoolean(final boolean p0);
    
    E setString(final String p0);
    
    E setInt(final int p0);
    
    E setHex(final int p0);
    
    E setDouble(final double p0);
    
    List<Boolean> getBooleanList();
    
    List<String> getStringList();
    
    List<Integer> getIntList();
    
    List<Integer> getHexList();
    
    List<Double> getDoubleList();
    
    E setDefaultBooleanList(final List<Boolean> p0);
    
    E setDefaultStringList(final List<String> p0);
    
    E setDefaultIntList(final List<Integer> p0);
    
    E setDefaultHexList(final List<Integer> p0);
    
    E setDefaultDoubleList(final List<Double> p0);
    
    E setBooleanList(final List<Boolean> p0);
    
    E setStringList(final List<String> p0);
    
    E setIntList(final List<Integer> p0);
    
    E setHexList(final List<Integer> p0);
    
    E setDoubleList(final List<Double> p0);
    
    E copy();
    
    E copy(final E p0);
    
    E copyFrom(final E p0);
}
