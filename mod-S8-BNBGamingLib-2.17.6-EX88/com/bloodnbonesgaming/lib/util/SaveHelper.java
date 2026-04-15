// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import com.google.gson.Gson;
import java.util.UUID;
import java.io.File;

public class SaveHelper
{
    private static File serverSaveFolder;
    
    public static void setServerSaveFolder(final File saveFolder) {
        SaveHelper.serverSaveFolder = saveFolder;
    }
    
    public static void saveDataForPlayer(final UUID playerUUID, final File subFile, final Object objToSave) {
        final File directory = (subFile != null) ? new File(SaveHelper.serverSaveFolder, subFile.getPath()) : SaveHelper.serverSaveFolder;
        directory.mkdirs();
        final File file = new File(directory, playerUUID.toString() + ".json");
        JsonHelper.writeGson(objToSave, file);
    }
    
    public static void saveDataForPlayer(final UUID playerUUID, final File subFile, final Object objToSave, final Gson gson) {
        final File directory = (subFile != null) ? new File(SaveHelper.serverSaveFolder, subFile.getPath()) : SaveHelper.serverSaveFolder;
        directory.mkdirs();
        final File file = new File(directory, playerUUID.toString() + ".json");
        JsonHelper.writeGson(objToSave, file, gson);
    }
    
    public static <T> T loadDataForPlayer(final UUID playerUUID, final File subFile, final Class<T> clazz) {
        final File directory = (subFile != null) ? new File(SaveHelper.serverSaveFolder, subFile.getPath()) : SaveHelper.serverSaveFolder;
        directory.mkdirs();
        final File file = new File(directory, playerUUID.toString() + ".json");
        return JsonHelper.readGson(clazz, file);
    }
    
    public static <T> T loadDataForPlayer(final UUID playerUUID, final File subFile, final Class<T> clazz, final Gson gson) {
        final File directory = (subFile != null) ? new File(SaveHelper.serverSaveFolder, subFile.getPath()) : SaveHelper.serverSaveFolder;
        directory.mkdirs();
        final File file = new File(directory, playerUUID.toString() + ".json");
        return JsonHelper.readGson(clazz, file, gson);
    }
}
