// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import com.zeitheron.hammercore.internal.variables.VariableManager;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.internal.variables.IVariable;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.nbt.NBTTagList;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketUpdateDirtyVariables implements IPacket
{
    public NBTTagList nbt;
    
    public PacketUpdateDirtyVariables(final Map<ResourceLocation, IVariable<?>> vars) {
        this.nbt = new NBTTagList();
        for (final ResourceLocation key : vars.keySet()) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("Id", key.toString());
            tag.func_74782_a("Data", (NBTBase)vars.get(key).writeToNBT(new NBTTagCompound()));
            this.nbt.func_74742_a((NBTBase)tag);
        }
    }
    
    public PacketUpdateDirtyVariables() {
    }
    
    @Override
    public IPacket execute(final Side side, final PacketContext ctx) {
        final NBTTagList list = this.nbt;
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbt = list.func_150305_b(i);
            final IVariable<?> var = VariableManager.getVariable(new ResourceLocation(nbt.func_74779_i("Id")));
            if (var != null && var.direction().allowedTo(side)) {
                var.readFromNBT(nbt.func_74775_l("Data"));
                var.notifyUpdate(side);
            }
        }
        return null;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("List", (NBTBase)this.nbt);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.nbt = nbt.func_150295_c("List", 10);
    }
    
    static {
        IPacket.handle(PacketUpdateDirtyVariables.class, PacketUpdateDirtyVariables::new);
    }
}
