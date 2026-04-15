// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.progress;

import java.util.Iterator;
import java.io.OutputStream;
import java.io.FileOutputStream;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import alexiil.mc.mod.load.ModLoadingListener;
import net.minecraft.nbt.NBTTagList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import net.minecraftforge.fml.common.Loader;

public class LongTermProgressTracker
{
    public final String[] modIds;
    public final ProgressSectionInfo[] infos;
    
    @Nullable
    public static LongTermProgressTracker load() {
        File file = Loader.instance().getConfigDir();
        file = new File(file, "customloadingscreen_timings.nbt");
        if (file.isFile()) {
            try (final FileInputStream fis = new FileInputStream(file)) {
                final NBTTagCompound nbt = CompressedStreamTools.func_74796_a((InputStream)fis);
                return new LongTermProgressTracker(nbt);
            }
            catch (final IOException io) {
                io.printStackTrace();
                return null;
            }
        }
        return null;
    }
    
    public static void save(final List<ProgressSectionInfo> infos) {
        final NBTTagCompound nbt = new NBTTagCompound();
        final NBTTagList modList = new NBTTagList();
        for (final String modId : ModLoadingListener.modIds) {
            modList.func_74742_a((NBTBase)new NBTTagString(modId));
        }
        nbt.func_74782_a("mods", (NBTBase)modList);
        final int[] ids = new int[infos.size()];
        final int[] timings = new int[ids.length];
        for (int i = 0; i < ids.length; ++i) {
            final ProgressSectionInfo info = infos.get(i);
            int id = 0;
            if (info.modState != null) {
                id |= 0x1;
                id |= info.modState.ordinal() << 1;
                id |= ModLoadingListener.modIds.indexOf(info.modId) << 5;
            }
            else {
                id |= info.reloadPart.ordinal() << 1;
            }
            ids[i] = id;
            timings[i] = (int)info.time;
        }
        nbt.func_74783_a("ids", ids);
        nbt.func_74783_a("timings", timings);
        File file = Loader.instance().getConfigDir();
        file = new File(file, "customloadingscreen_timings.nbt");
        try (final FileOutputStream fos = new FileOutputStream(file)) {
            CompressedStreamTools.func_74799_a(nbt, (OutputStream)fos);
        }
        catch (final IOException io) {
            io.printStackTrace();
        }
    }
    
    private LongTermProgressTracker(final NBTTagCompound nbt) throws IOException {
        final NBTTagList list = nbt.func_150295_c("mods", 8);
        this.modIds = new String[list.func_74745_c()];
        if (this.modIds.length == 0) {
            throw new IOException("0 mods isn't right!");
        }
        for (int i = 0; i < this.modIds.length; ++i) {
            this.modIds[i] = list.func_150307_f(i);
        }
        final int[] ids = nbt.func_74759_k("ids");
        final int[] timings = nbt.func_74759_k("timings");
        if (ids.length != timings.length || ids.length == 0) {
            throw new IOException("wrong lengths!");
        }
        this.infos = new ProgressSectionInfo[ids.length];
        for (int j = 0; j < ids.length; ++j) {
            final int id = ids[j];
            final int time = timings[j];
            if ((id & 0x1) == 0x1) {
                final int stage = id >> 1 & 0xF;
                if (stage >= ModLoadingListener.LoaderStage.values().length) {
                    throw new IOException("Index out of bounds");
                }
                final ModLoadingListener.LoaderStage loaderStage = ModLoadingListener.LoaderStage.values()[stage];
                final int modIndex = id >>> 5;
                if (modIndex < 0 || modIndex >= this.modIds.length) {
                    throw new IOException("Index out of bounds");
                }
                final String modId = this.modIds[modIndex];
                this.infos[j] = new ProgressSectionInfo(loaderStage, modId, time);
            }
            else {
                final int stage = id >>> 1;
                if (stage >= SingleProgressBarTracker.ReloadPart.values().length) {
                    throw new IOException("Index out of bounds");
                }
                final SingleProgressBarTracker.ReloadPart reloadPart = SingleProgressBarTracker.ReloadPart.values()[stage];
                this.infos[j] = new ProgressSectionInfo(reloadPart, time);
            }
        }
    }
}
