// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.fixers;

import java.util.Iterator;
import mekanism.common.Mekanism;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import java.util.Map;

public class TEFixer extends BaseMekanismFixer
{
    private final Map<String, String> tileEntityNames;
    private final String modid;
    
    protected TEFixer(final String modid, final MekanismDataFixers.MekFixers fixer) {
        super(fixer);
        this.tileEntityNames = new HashMap<String, String>();
        this.modid = modid;
    }
    
    protected void putEntry(final String oldName, final String newName) {
        final String newLocation = this.modid + ":" + newName;
        this.tileEntityNames.put(oldName, newLocation);
        this.tileEntityNames.put("minecraft:" + oldName.toLowerCase(), newLocation);
    }
    
    @Nonnull
    public NBTTagCompound func_188217_a(@Nonnull final NBTTagCompound compound) {
        final String teLoc = compound.func_74779_i("id");
        if (teLoc.equals("mcmultipart:multipart.ticking") || teLoc.equals("mcmultipart:multipart.nonticking")) {
            if (compound.func_74764_b("parts")) {
                final NBTTagCompound parts = compound.func_74775_l("parts");
                for (final String sID : parts.func_150296_c()) {
                    final NBTTagCompound part = parts.func_74775_l(sID);
                    if (part.func_74764_b("tile")) {
                        this.func_188217_a(part.func_74775_l("tile"));
                    }
                }
            }
        }
        else if (this.tileEntityNames.containsKey(teLoc)) {
            final String newID = this.tileEntityNames.get(teLoc);
            compound.func_74778_a("id", newID);
            Mekanism.logger.info("Fixed TE from {} to {}", (Object)teLoc, (Object)newID);
        }
        return compound;
    }
}
