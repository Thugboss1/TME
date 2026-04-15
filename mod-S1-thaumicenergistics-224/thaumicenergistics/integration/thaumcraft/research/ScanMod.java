// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.thaumcraft.research;

import thaumicenergistics.util.AEUtil;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Preconditions;
import thaumcraft.api.research.IScanThing;

public class ScanMod implements IScanThing
{
    private String research;
    private String modId;
    
    public ScanMod(final String research, final String modId) {
        Preconditions.checkNotNull((Object)research);
        Preconditions.checkNotNull((Object)modId);
        Preconditions.checkArgument(!research.isEmpty());
        Preconditions.checkArgument(!modId.isEmpty());
        this.research = research;
        this.modId = modId;
    }
    
    public boolean checkThing(final EntityPlayer entityPlayer, final Object o) {
        return o != null && AEUtil.getModID(o).equalsIgnoreCase(this.modId);
    }
    
    public String getResearchKey(final EntityPlayer entityPlayer, final Object o) {
        return this.research;
    }
}
