// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.integration;

import thaumcraft.common.world.aura.AuraChunk;
import thaumcraft.common.world.aura.AuraHandler;
import net.minecraft.util.EnumFacing;
import thecodex6824.auracontrol.api.CapabilityOriginalAuraInfo;
import thecodex6824.auracontrol.api.IOriginalAuraInfo;
import thecodex6824.auracontrol.api.AuraControlAPI;
import net.minecraft.world.World;

public class IntegrationAuraControl implements IIntegrationHolder
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    public void handleAura(final World world, final int chunkX, final int chunkZ) {
        AuraControlAPI.handleAura(world, chunkX, chunkZ);
    }
    
    public boolean resetAura(final World world, final int chunkX, final int chunkZ) {
        final IOriginalAuraInfo info = (IOriginalAuraInfo)world.func_72964_e(chunkX, chunkZ).getCapability(CapabilityOriginalAuraInfo.AURA_INFO, (EnumFacing)null);
        if (info != null) {
            final AuraChunk c = AuraHandler.getAuraChunk(world.field_73011_w.getDimension(), chunkX, chunkZ);
            if (c == null) {
                AuraHandler.addAuraChunk(world.field_73011_w.getDimension(), world.func_72964_e(chunkX, chunkZ), info.getBase(), info.getVis(), info.getFlux());
            }
            else {
                c.setBase(info.getBase());
                c.setVis(info.getVis());
                c.setFlux(info.getFlux());
            }
            return true;
        }
        return false;
    }
}
