// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.research;

import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.research.ScanEntity;
import thaumcraft.api.research.IScanThing;

public class ScanEntityWithPeacefulFallback implements IScanThing
{
    protected String key;
    protected ScanEntity entity;
    protected IScanThing fallback;
    
    public ScanEntityWithPeacefulFallback(final String research, final ScanEntity scanEntity, final IScanThing scanFallback) {
        this.key = research;
        this.entity = scanEntity;
        this.fallback = scanFallback;
    }
    
    public boolean checkThing(final EntityPlayer player, final Object thing) {
        if (player.func_130014_f_().func_175659_aa() != EnumDifficulty.PEACEFUL) {
            return this.entity.checkThing(player, thing);
        }
        return this.fallback.checkThing(player, thing);
    }
    
    public String getResearchKey(final EntityPlayer player, final Object thing) {
        return this.key;
    }
    
    public void onSuccess(final EntityPlayer player, final Object object) {
    }
}
