// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.world;

import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import java.io.OutputStream;
import java.io.FileOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.io.IOException;
import net.ilexiconn.llibrary.LLibrary;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import net.minecraft.world.World;
import net.minecraft.world.storage.ISaveHandler;
import java.util.ArrayList;
import java.util.List;

public enum WorldDataHandler
{
    INSTANCE;
    
    private List<IWorldDataAdapter> dataAdapterList;
    
    private WorldDataHandler() {
        this.dataAdapterList = new ArrayList<IWorldDataAdapter>();
    }
    
    public void registerDataAdapter(final IWorldDataAdapter dataAdapter) {
        this.dataAdapterList.add(dataAdapter);
    }
    
    public void loadWorldData(final ISaveHandler saveHandler, final World world) {
        if (world.field_73011_w.getDimension() == 0) {
            for (final IWorldDataAdapter dataAdapter : this.dataAdapterList) {
                final File dataFile = new File(this.getSaveFolder(saveHandler, world), dataAdapter.getID() + ".dat");
                if (dataFile.exists()) {
                    try {
                        final FileInputStream inputStream = new FileInputStream(dataFile);
                        dataAdapter.loadNBTData(CompressedStreamTools.func_74796_a((InputStream)inputStream), world);
                        inputStream.close();
                    }
                    catch (final IOException e) {
                        LLibrary.LOGGER.error("Failed to read file", (Throwable)e);
                    }
                }
            }
        }
    }
    
    public void saveWorldData(final ISaveHandler saveHandler, final World world) {
        if (world.field_73011_w.getDimension() == 0) {
            for (final IWorldDataAdapter dataAdapter : this.dataAdapterList) {
                final File dataFile = new File(this.getSaveFolder(saveHandler, world), dataAdapter.getID() + ".dat");
                if (!dataFile.exists()) {
                    try {
                        dataFile.createNewFile();
                    }
                    catch (final IOException e) {
                        LLibrary.LOGGER.error("Failed to create file {}", (Object)dataFile.getName(), (Object)e);
                        continue;
                    }
                    final NBTTagCompound compound = new NBTTagCompound();
                    dataAdapter.saveNBTData(compound, world);
                    try {
                        final FileOutputStream outputStream = new FileOutputStream(dataFile);
                        CompressedStreamTools.func_74799_a(compound, (OutputStream)outputStream);
                        outputStream.close();
                    }
                    catch (final IOException e2) {
                        LLibrary.LOGGER.error("Failed to write file {}", (Object)dataFile.getName(), (Object)e2);
                    }
                }
            }
        }
    }
    
    private File getSaveFolder(final ISaveHandler saveHandler, final World world) {
        final IChunkLoader chunkLoader = saveHandler.func_75763_a(world.field_73011_w);
        File worldFolder;
        if (chunkLoader instanceof AnvilChunkLoader) {
            worldFolder = ((AnvilChunkLoader)chunkLoader).field_75825_d;
        }
        else {
            worldFolder = saveHandler.func_75765_b();
        }
        final File saveFolder = new File(worldFolder, "llibrary");
        if (!saveFolder.exists()) {
            saveFolder.mkdirs();
        }
        return saveFolder;
    }
}
