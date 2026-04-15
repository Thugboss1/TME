// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity.flowgate;

import codechicken.lib.data.MCDataOutput;
import com.brandon3055.draconicevolution.integration.computers.ArgHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.machines.FlowGate;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.draconicevolution.integration.computers.IDEPeripheral;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public abstract class TileFlowGate extends TileBCBase implements ITickable, IChangeListener, IDEPeripheral
{
    protected int transferThisTick;
    public final ManagedInt minFlow;
    public final ManagedInt maxFlow;
    public final ManagedInt flowOverride;
    public final ManagedBool flowOverridden;
    public final ManagedByte rsSignal;
    
    public TileFlowGate() {
        this.transferThisTick = 0;
        this.minFlow = (ManagedInt)this.register("minFlow", (IManagedData)new ManagedInt(0)).syncViaTile().saveToTile().saveToItem().finish();
        this.maxFlow = (ManagedInt)this.register("maxFlow", (IManagedData)new ManagedInt(0)).syncViaTile().saveToTile().saveToItem().finish();
        this.flowOverride = (ManagedInt)this.register("flowOverride", (IManagedData)new ManagedInt(0)).syncViaTile().saveToTile().finish();
        this.flowOverridden = (ManagedBool)this.register("flowOverridden", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().finish();
        this.rsSignal = (ManagedByte)this.register("rsSignal", (IManagedData)new ManagedByte(-1)).syncViaTile().saveToTile().finish();
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
        this.transferThisTick = 0;
    }
    
    public String getName() {
        return "tile.draconicevolution:" + ((this instanceof TileFluxGate) ? "flux_gate" : "fluid_gate") + ".name";
    }
    
    public abstract String getUnits();
    
    @SideOnly(Side.CLIENT)
    public void setMin(final String value) {
        this.sendPacketToServer(output -> output.writeString(value), 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void setMax(final String value) {
        this.sendPacketToServer(output -> output.writeString(value), 1);
    }
    
    public int getFlow() {
        if (this.flowOverridden.value) {
            return this.flowOverride.value;
        }
        if (this.rsSignal.value == -1) {
            this.rsSignal.value = (byte)this.field_145850_b.func_175687_A(this.field_174879_c);
        }
        return this.minFlow.value + (int)(this.rsSignal.value / 15.0 * (this.maxFlow.value - this.minFlow.value));
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (this.flowOverridden.value) {
            return;
        }
        try {
            final String value = data.readString();
            long l = Long.parseLong(value);
            if (l < 0L) {
                l = 0L;
            }
            else if (l > 2147483647L) {
                l = 2147483647L;
            }
            if (id == 0) {
                this.minFlow.value = (int)l;
            }
            else if (id == 1) {
                this.maxFlow.value = (int)l;
            }
        }
        catch (final NumberFormatException ex) {}
    }
    
    public TileEntity getTarget() {
        return this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(this.getDirection()));
    }
    
    public EnumFacing getDirection() {
        final IBlockState state = this.getState(this.func_145838_q());
        return (EnumFacing)state.func_177229_b((IProperty)FlowGate.FACING);
    }
    
    public void onNeighborChange(final BlockPos neighbor) {
        this.rsSignal.value = (byte)this.field_145850_b.func_175687_A(this.field_174879_c);
    }
    
    public String[] getMethodNames() {
        return new String[] { "getFlow", "setOverrideEnabled", "getOverrideEnabled", "setFlowOverride", "setSignalHighFlow", "getSignalHighFlow", "setSignalLowFlow", "getSignalLowFlow" };
    }
    
    public Object[] callMethod(final String method, final ArgHelper args) {
        switch (method) {
            case "getFlow": {
                return new Object[] { this.getFlow() };
            }
            case "setOverrideEnabled": {
                this.flowOverridden.value = args.checkBoolean(0);
                break;
            }
            case "getOverrideEnabled": {
                return new Object[] { this.flowOverridden };
            }
            case "setFlowOverride": {
                this.flowOverride.value = args.checkInteger(0);
                break;
            }
            case "setSignalHighFlow": {
                this.maxFlow.value = args.checkInteger(0);
                break;
            }
            case "getSignalHighFlow": {
                return new Object[] { this.maxFlow.value };
            }
            case "setSignalLowFlow": {
                this.minFlow.value = args.checkInteger(0);
                break;
            }
            case "getSignalLowFlow": {
                return new Object[] { this.minFlow.value };
            }
        }
        return new Object[0];
    }
}
