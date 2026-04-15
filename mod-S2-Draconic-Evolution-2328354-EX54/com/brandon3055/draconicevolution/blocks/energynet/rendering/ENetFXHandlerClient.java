// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.rendering;

import com.brandon3055.draconicevolution.client.render.effect.CrystalFXBeam;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import com.brandon3055.draconicevolution.api.IENetEffectTile;

public class ENetFXHandlerClient extends ENetFXHandler<IENetEffectTile>
{
    protected CrystalGLFXBase staticFX;
    protected LinkedList<CrystalGLFXBase> beamFXList;
    
    public ENetFXHandlerClient(final IENetEffectTile tile) {
        super(tile);
        this.beamFXList = new LinkedList<CrystalGLFXBase>();
    }
    
    @Override
    public void update() {
        if (this.tile.hasStaticFX()) {
            if (this.staticFX == null || !this.staticFX.func_187113_k()) {
                this.staticFX = this.tile.createStaticFX();
                BCEffectHandler.spawnGLParticle(this.staticFX.getFXHandler(), (BCParticle)this.staticFX);
            }
            this.staticFX.updateFX(0.5f);
            this.staticFX.renderEnabled = (this.renderCooldown > 0);
        }
        if (this.renderCooldown > 0) {
            --this.renderCooldown;
        }
        boolean requiresUpdate = false;
        for (final CrystalGLFXBase beam : this.beamFXList) {
            if (!beam.func_187113_k()) {
                requiresUpdate = true;
            }
            if (this.tile.getFlowRates().size() > this.beamFXList.indexOf(beam)) {
                beam.updateFX((this.tile.getFlowRates().get((byte)this.beamFXList.indexOf(beam)) & 0xFF) / 255.0f);
            }
        }
        if (requiresUpdate || this.tile.getLinks().size() != this.beamFXList.size()) {
            this.reloadConnections();
        }
    }
    
    @Override
    public void updateReceived(final CrystalUpdateBatcher.BatchedCrystalUpdate update) {
        this.tile.modifyEnergyStored(update.crystalCapacity - this.tile.getEnergyStored());
        final Map<Byte, Byte> flowMap = update.indexToFlowMap;
        for (byte index = 0; index < this.tile.getFlowRates().size(); ++index) {
            if (!flowMap.containsKey(index)) {
                flowMap.put(index, this.tile.getFlowRates().get(index));
            }
        }
        this.tile.getFlowRates().clear();
        for (byte i = 0; i < flowMap.size(); ++i) {
            if (flowMap.containsKey(i)) {
                this.tile.getFlowRates().add(flowMap.get(i));
            }
        }
    }
    
    @Override
    public void reloadConnections() {
        this.beamFXList.clear();
        for (final BlockPos pos : this.tile.getLinks()) {
            final TileEntity target = ((TileEntity)this.tile).func_145831_w().func_175625_s(pos);
            if (!(target instanceof ICrystalLink)) {
                continue;
            }
            final CrystalFXBeam beam = new CrystalFXBeam(((TileEntity)this.tile).func_145831_w(), this.tile, (ICrystalLink)target);
            this.beamFXList.add(beam);
            BCEffectHandler.spawnGLParticle(beam.getFXHandler(), (BCParticle)beam);
        }
    }
    
    @Override
    public void tileUnload() {
        super.tileUnload();
    }
}
