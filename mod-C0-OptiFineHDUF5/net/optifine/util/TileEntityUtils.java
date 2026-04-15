// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import net.optifine.reflect.Reflector;

public class TileEntityUtils
{
    public static String getTileEntityName(final amy blockAccess, final et blockPos) {
        final avj te = blockAccess.r(blockPos);
        return getTileEntityName(te);
    }
    
    public static String getTileEntityName(final avj te) {
        if (!(te instanceof ui)) {
            return null;
        }
        final ui iwn = (ui)te;
        updateTileEntityName(te);
        if (!iwn.n_()) {
            return null;
        }
        return iwn.h_();
    }
    
    public static void updateTileEntityName(final avj te) {
        final et pos = te.w();
        final String name = getTileEntityRawName(te);
        if (name != null) {
            return;
        }
        String nameServer = getServerTileEntityRawName(pos);
        nameServer = Config.normalize(nameServer);
        setTileEntityRawName(te, nameServer);
    }
    
    public static String getServerTileEntityRawName(final et blockPos) {
        final avj tes = IntegratedServerUtils.getTileEntity(blockPos);
        if (tes == null) {
            return null;
        }
        return getTileEntityRawName(tes);
    }
    
    public static String getTileEntityRawName(final avj te) {
        if (te instanceof avh) {
            return (String)Reflector.getFieldValue(te, Reflector.TileEntityBeacon_customName);
        }
        if (te instanceof avk) {
            return (String)Reflector.getFieldValue(te, Reflector.TileEntityBrewingStand_customName);
        }
        if (te instanceof avr) {
            return (String)Reflector.getFieldValue(te, Reflector.TileEntityEnchantmentTable_customName);
        }
        if (te instanceof avu) {
            return (String)Reflector.getFieldValue(te, Reflector.TileEntityFurnace_customName);
        }
        if (te instanceof awa) {
            return (String)Reflector.getFieldValue(te, Reflector.TileEntityLockableLoot_customName);
        }
        return null;
    }
    
    public static boolean setTileEntityRawName(final avj te, final String name) {
        if (te instanceof avh) {
            return Reflector.setFieldValue(te, Reflector.TileEntityBeacon_customName, name);
        }
        if (te instanceof avk) {
            return Reflector.setFieldValue(te, Reflector.TileEntityBrewingStand_customName, name);
        }
        if (te instanceof avr) {
            return Reflector.setFieldValue(te, Reflector.TileEntityEnchantmentTable_customName, name);
        }
        if (te instanceof avu) {
            return Reflector.setFieldValue(te, Reflector.TileEntityFurnace_customName, name);
        }
        return te instanceof awa && Reflector.setFieldValue(te, Reflector.TileEntityLockableLoot_customName, name);
    }
}
