// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.rendering;

import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXWireless;
import com.brandon3055.draconicevolution.api.IENetEffectTile;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXBeam;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import java.util.Map;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import java.util.Iterator;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXLink;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalWirelessIO;

public class ENetFXHandlerClientWireless extends ENetFXHandler<TileCrystalWirelessIO>
{
    protected CrystalGLFXBase staticFX;
    protected LinkedList<CrystalGLFXBase> beamFXList;
    protected LinkedList<CrystalGLFXBase> transferFXList;
    protected LinkedList<CrystalGLFXBase> linkFX;
    
    public ENetFXHandlerClientWireless(final TileCrystalWirelessIO tile) {
        super(tile);
        this.beamFXList = new LinkedList<CrystalGLFXBase>();
        this.transferFXList = new LinkedList<CrystalGLFXBase>();
        this.linkFX = null;
    }
    
    @Override
    public void update() {
        if (this.tile.hasStaticFX()) {
            if (this.staticFX == null || !this.staticFX.func_187113_k()) {
                this.staticFX = ((TileCrystalWirelessIO)this.tile).createStaticFX();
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
            final int i = this.beamFXList.indexOf(beam);
            if (((TileCrystalWirelessIO)this.tile).flowRates.size() > i && i >= 0) {
                beam.updateFX((((TileCrystalWirelessIO)this.tile).flowRates.get((byte)i) & 0xFF) / 255.0f);
            }
        }
        for (final CrystalGLFXBase transFX : this.transferFXList) {
            if (!transFX.func_187113_k()) {
                requiresUpdate = true;
            }
            final int i = this.transferFXList.indexOf(transFX);
            if (((TileCrystalWirelessIO)this.tile).receiverFlowRates.size() > i && i >= 0) {
                transFX.updateFX((((TileCrystalWirelessIO)this.tile).receiverFlowRates.get(i) & 0xFF) / 255.0f);
            }
        }
        if (requiresUpdate || ((TileCrystalWirelessIO)this.tile).getReceivers().size() != this.transferFXList.size()) {
            this.reloadConnections();
        }
        if (ClientEventHandler.playerHoldingWrench) {
            if (this.linkFX == null || this.linkFX.size() != ((TileCrystalWirelessIO)this.tile).getReceivers().size()) {
                if (this.linkFX != null) {
                    for (final CrystalGLFXBase fx : this.linkFX) {
                        fx.func_187112_i();
                    }
                }
                this.linkFX = new LinkedList<CrystalGLFXBase>();
                for (final BlockPos receiver : ((TileCrystalWirelessIO)this.tile).getReceivers()) {
                    final CrystalFXLink link = new CrystalFXLink(((TileCrystalWirelessIO)this.tile).func_145831_w(), (TileCrystalBase)this.tile, Vec3D.getCenter(receiver));
                    this.linkFX.add(link);
                    BCEffectHandler.spawnGLParticle(link.getFXHandler(), (BCParticle)link);
                }
            }
        }
        else if (this.linkFX != null) {
            this.linkFX = null;
        }
    }
    
    @Override
    public void updateReceived(final CrystalUpdateBatcher.BatchedCrystalUpdate update) {
        ((TileCrystalWirelessIO)this.tile).modifyEnergyStored(update.crystalCapacity - ((TileCrystalWirelessIO)this.tile).getEnergyStored());
        final Map<Byte, Byte> flowMap = update.indexToFlowMap;
        for (byte index = 0; index < ((TileCrystalWirelessIO)this.tile).flowRates.size(); ++index) {
            if (!flowMap.containsKey(index)) {
                flowMap.put(index, ((TileCrystalWirelessIO)this.tile).flowRates.get(index));
            }
        }
        for (byte index = 0; index < ((TileCrystalWirelessIO)this.tile).receiverFlowRates.size(); ++index) {
            if (!flowMap.containsKey((byte)(index + 128))) {
                flowMap.put((byte)(index + 128), ((TileCrystalWirelessIO)this.tile).receiverFlowRates.get(index));
            }
        }
        ((TileCrystalWirelessIO)this.tile).flowRates.clear();
        ((TileCrystalWirelessIO)this.tile).receiverFlowRates.clear();
        for (final byte b : flowMap.keySet()) {
            if ((b & 0xFF) >= 128) {
                ((TileCrystalWirelessIO)this.tile).receiverFlowRates.add(flowMap.get(b));
            }
            else {
                ((TileCrystalWirelessIO)this.tile).flowRates.add(flowMap.get(b));
            }
        }
    }
    
    @Override
    public void reloadConnections() {
        this.beamFXList.clear();
        this.transferFXList.clear();
        for (final BlockPos pos : ((TileCrystalWirelessIO)this.tile).getLinks()) {
            final TileEntity target = ((TileCrystalWirelessIO)this.tile).func_145831_w().func_175625_s(pos);
            if (!(target instanceof ICrystalLink)) {
                continue;
            }
            final CrystalFXBeam beam = new CrystalFXBeam(((TileCrystalWirelessIO)this.tile).func_145831_w(), this.tile, (ICrystalLink)target);
            this.beamFXList.add(beam);
            BCEffectHandler.spawnGLParticle(beam.getFXHandler(), (BCParticle)beam);
        }
        for (final BlockPos pos : ((TileCrystalWirelessIO)this.tile).getReceivers()) {
            final CrystalFXWireless wirelessFX = new CrystalFXWireless(((TileCrystalWirelessIO)this.tile).func_145831_w(), (TileCrystalWirelessIO)this.tile, pos);
            this.transferFXList.add(wirelessFX);
            BCEffectHandler.spawnGLParticle(wirelessFX.getFXHandler(), (BCParticle)wirelessFX);
        }
    }
    
    @Override
    public void tileUnload() {
        super.tileUnload();
    }
}
