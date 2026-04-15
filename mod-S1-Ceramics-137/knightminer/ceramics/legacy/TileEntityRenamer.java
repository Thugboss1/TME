// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.legacy;

import com.google.common.collect.ImmutableSet;
import knightminer.ceramics.library.Util;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import net.minecraft.util.datafix.IFixableData;

public class TileEntityRenamer implements IFixableData
{
    public static final Set<String> NAMES_TO_UPDATE;
    public static final String PREFIX = "minecraft:ceramics.";
    public static final int PREFIX_LEN;
    
    public int func_188216_a() {
        return 1;
    }
    
    public NBTTagCompound func_188217_a(final NBTTagCompound tags) {
        String id = tags.func_74779_i("id");
        if (id.startsWith("minecraft:ceramics.")) {
            id = id.substring(TileEntityRenamer.PREFIX_LEN);
            if (TileEntityRenamer.NAMES_TO_UPDATE.contains(id)) {
                tags.func_74778_a("id", Util.resource(id));
            }
        }
        return tags;
    }
    
    static {
        NAMES_TO_UPDATE = (Set)ImmutableSet.copyOf((Object[])new String[] { "barrel", "barrel_extension", "faucet", "channel" });
        PREFIX_LEN = "minecraft:ceramics.".length();
    }
}
