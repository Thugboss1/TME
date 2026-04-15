// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import appeng.core.AELog;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.io.File;

final class SpawnData implements IWorldSpawnData
{
    @Nonnull
    private final File spawnDirectory;
    @Nonnull
    private final MeteorDataNameEncoder encoder;
    
    public SpawnData(@Nonnull final File spawnDirectory) {
        Preconditions.checkNotNull((Object)spawnDirectory);
        this.spawnDirectory = spawnDirectory;
        this.encoder = new MeteorDataNameEncoder(4);
    }
    
    @Override
    public void setGenerated(final int dim, final int chunkX, final int chunkZ) {
        synchronized (SpawnData.class) {
            final NBTTagCompound data = this.loadSpawnData(dim, chunkX, chunkZ);
            data.func_74757_a(chunkX + "," + chunkZ, true);
            this.writeSpawnData(dim, chunkX, chunkZ, data);
        }
    }
    
    @Override
    public boolean hasGenerated(final int dim, final int chunkX, final int chunkZ) {
        synchronized (SpawnData.class) {
            final NBTTagCompound data = this.loadSpawnData(dim, chunkX, chunkZ);
            return data.func_74767_n(chunkX + "," + chunkZ);
        }
    }
    
    @Override
    public boolean addNearByMeteorites(final int dim, final int chunkX, final int chunkZ, final NBTTagCompound newData) {
        synchronized (SpawnData.class) {
            final NBTTagCompound data = this.loadSpawnData(dim, chunkX, chunkZ);
            final int size = data.func_74762_e("num");
            data.func_74782_a(String.valueOf(size), (NBTBase)newData);
            data.func_74768_a("num", size + 1);
            this.writeSpawnData(dim, chunkX, chunkZ, data);
            return true;
        }
    }
    
    @Override
    public Collection<NBTTagCompound> getNearByMeteorites(final int dim, final int chunkX, final int chunkZ) {
        final Collection<NBTTagCompound> ll = new ArrayList<NBTTagCompound>();
        synchronized (SpawnData.class) {
            for (int x = -1; x <= 1; ++x) {
                for (int z = -1; z <= 1; ++z) {
                    final int cx = x + (chunkX >> 4);
                    final int cz = z + (chunkZ >> 4);
                    final NBTTagCompound data = this.loadSpawnData(dim, cx << 4, cz << 4);
                    if (data != null) {
                        for (int size = data.func_74762_e("num"), s = 0; s < size; ++s) {
                            ll.add(data.func_74775_l(String.valueOf(s)));
                        }
                    }
                }
            }
        }
        return ll;
    }
    
    private NBTTagCompound loadSpawnData(final int dim, final int chunkX, final int chunkZ) {
        if (!Thread.holdsLock(SpawnData.class)) {
            throw new IllegalStateException("Invalid Request");
        }
        NBTTagCompound data = null;
        final String fileName = this.encoder.encode(dim, chunkX, chunkZ);
        final File file = new File(this.spawnDirectory, fileName);
        if (file.isFile()) {
            FileInputStream fileInputStream = null;
            try {
                fileInputStream = new FileInputStream(file);
                data = CompressedStreamTools.func_74796_a((InputStream)fileInputStream);
            }
            catch (final Throwable e) {
                data = new NBTTagCompound();
                AELog.debug(e);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    }
                    catch (final IOException e2) {
                        AELog.debug(e2);
                    }
                }
            }
            finally {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    }
                    catch (final IOException e3) {
                        AELog.debug(e3);
                    }
                }
            }
        }
        else {
            data = new NBTTagCompound();
        }
        return data;
    }
    
    private void writeSpawnData(final int dim, final int chunkX, final int chunkZ, final NBTTagCompound data) {
        if (!Thread.holdsLock(SpawnData.class)) {
            throw new IllegalStateException("Invalid Request");
        }
        final String fileName = this.encoder.encode(dim, chunkX, chunkZ);
        final File file = new File(this.spawnDirectory, fileName);
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            CompressedStreamTools.func_74799_a(data, (OutputStream)fileOutputStream);
        }
        catch (final Throwable e) {
            AELog.debug(e);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                }
                catch (final IOException e2) {
                    AELog.debug(e2);
                }
            }
        }
        finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                }
                catch (final IOException e3) {
                    AELog.debug(e3);
                }
            }
        }
    }
}
