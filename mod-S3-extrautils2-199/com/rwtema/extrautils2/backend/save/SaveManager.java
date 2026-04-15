// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.save;

import com.google.common.collect.Lists;
import com.rwtema.extrautils2.power.FrequencyPulses;
import com.rwtema.extrautils2.chunkloading.ChunkLoaderLoginTimes;
import com.rwtema.extrautils2.power.PowerSettings;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.LogHelper;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.DimensionManager;
import java.util.List;
import com.rwtema.extrautils2.compatibility.WorldSavedDataCompat;

public class SaveManager extends WorldSavedDataCompat
{
    public static final String SAVE_DATA_NAME = "XU2SaveData";
    public static SaveManager manager;
    public static List<SaveModule> saveModules;
    
    public SaveManager(final String name) {
        super(name);
    }
    
    public static void init() {
        final WorldServer worldServer = DimensionManager.getWorld(0);
        SaveManager.manager = (SaveManager)worldServer.func_72943_a((Class)SaveManager.class, "XU2SaveData");
        if (SaveManager.manager == null) {
            for (final SaveModule saveModule : SaveManager.saveModules) {
                saveModule.reset();
            }
            worldServer.func_72823_a("XU2SaveData", (WorldSavedData)(SaveManager.manager = new SaveManager("XU2SaveData")));
            SaveManager.manager.func_76185_a();
        }
    }
    
    public void func_76184_a(@Nonnull final NBTTagCompound nbt) {
        LogHelper.oneTimeInfo("Begin Loading Saves");
        for (final SaveModule saveModule : SaveManager.saveModules) {
            saveModule.reset();
            if (nbt.func_150297_b(saveModule.name, 10)) {
                try {
                    saveModule.readFromNBT(nbt.func_74775_l(saveModule.name));
                }
                catch (final Exception e) {
                    LogHelper.oneTimeInfo("Error Loading Data");
                    e.printStackTrace();
                    saveModule.reset();
                }
            }
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189551_b(@Nonnull final NBTTagCompound nbt) {
        for (final SaveModule saveModule : SaveManager.saveModules) {
            final NBTTagCompound tag = new NBTTagCompound();
            saveModule.writeToNBT(tag);
            nbt.func_74782_a(saveModule.name, (NBTBase)tag);
        }
        return nbt;
    }
    
    static {
        SaveManager.saveModules = Lists.newArrayList((Object[])new SaveModule[] { PowerSettings.instance, ChunkLoaderLoginTimes.instance, FrequencyPulses.INSTANCE });
    }
}
