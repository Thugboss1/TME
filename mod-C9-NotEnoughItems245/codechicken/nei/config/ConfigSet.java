// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import codechicken.nei.util.NEIServerUtils;
import codechicken.lib.config.ConfigTagParent;
import net.minecraft.nbt.NBTTagCompound;
import java.io.File;

public class ConfigSet
{
    private File nbtFile;
    public NBTTagCompound nbt;
    public ConfigTagParent config;
    
    public ConfigSet(final File nbtFile, final ConfigTagParent config) {
        this.nbtFile = nbtFile;
        this.config = config;
        this.loadNBT();
    }
    
    public void loadNBT() {
        this.nbt = new NBTTagCompound();
        try {
            if (!this.nbtFile.getParentFile().exists()) {
                this.nbtFile.getParentFile().mkdirs();
            }
            if (!this.nbtFile.exists()) {
                this.nbtFile.createNewFile();
            }
            if (this.nbtFile.length() > 0L) {
                this.nbt = NEIServerUtils.readNBT(this.nbtFile);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void saveNBT() {
        try {
            NEIServerUtils.writeNBT(this.nbt, this.nbtFile);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
