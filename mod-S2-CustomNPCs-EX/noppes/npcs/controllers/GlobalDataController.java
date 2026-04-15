// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import java.io.OutputStream;
import java.io.FileOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import noppes.npcs.CustomNpcs;

public class GlobalDataController
{
    public static GlobalDataController instance;
    private int itemGiverId;
    
    public GlobalDataController() {
        this.itemGiverId = 0;
        (GlobalDataController.instance = this).load();
    }
    
    private void load() {
        final File saveDir = CustomNpcs.getWorldSaveDirectory();
        try {
            final File file = new File(saveDir, "global.dat");
            if (file.exists()) {
                this.loadData(file);
            }
        }
        catch (final Exception e) {
            try {
                final File file2 = new File(saveDir, "global.dat_old");
                if (file2.exists()) {
                    this.loadData(file2);
                }
            }
            catch (final Exception ee) {
                ee.printStackTrace();
            }
        }
    }
    
    private void loadData(final File file) throws Exception {
        final NBTTagCompound nbttagcompound1 = CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file));
        this.itemGiverId = nbttagcompound1.func_74762_e("itemGiverId");
    }
    
    public void saveData() {
        try {
            final File saveDir = CustomNpcs.getWorldSaveDirectory();
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("itemGiverId", this.itemGiverId);
            final File file = new File(saveDir, "global.dat_new");
            final File file2 = new File(saveDir, "global.dat_old");
            final File file3 = new File(saveDir, "global.dat");
            CompressedStreamTools.func_74799_a(nbttagcompound, (OutputStream)new FileOutputStream(file));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            if (file3.exists()) {
                file3.delete();
            }
            file.renameTo(file3);
            if (file.exists()) {
                file.delete();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public int incrementItemGiverId() {
        ++this.itemGiverId;
        this.saveData();
        return this.itemGiverId;
    }
}
