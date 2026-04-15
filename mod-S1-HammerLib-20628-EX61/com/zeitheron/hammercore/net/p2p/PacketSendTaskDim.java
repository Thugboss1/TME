// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.p2p;

import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketSendTaskDim implements IPacket
{
    private NBTTagCompound task;
    private String sender;
    private int[] receivers;
    
    public PacketSendTaskDim(final ITask task, final int... receivers) {
        this.task = new NBTTagCompound();
        final NBTTagCompound tag = new NBTTagCompound();
        task.writeToNBT(tag);
        this.task.func_74782_a("Data", (NBTBase)tag);
        this.task.func_74778_a("Class", task.getClass().getName());
        this.sender = "?";
        this.receivers = receivers;
    }
    
    public PacketSendTaskDim() {
    }
    
    @Override
    public void executeOnServer2(final PacketContext net) {
        this.sender = net.sender.asPlayer().func_146103_bH().getName();
        for (final int $receiver : this.receivers) {
            HCNet.INSTANCE.sendToDimension(this, $receiver);
        }
    }
    
    @Override
    public void executeOnClient2(final PacketContext net) {
        try {
            final ITask task = (ITask)Class.forName(this.task.func_74779_i("Class")).newInstance();
            task.readFromNBT(this.task.func_74775_l("Data"));
            task.execute(net);
        }
        catch (final Throwable err) {
            err.printStackTrace();
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Task", (NBTBase)this.task);
        nbt.func_74778_a("Sen", this.sender);
        nbt.func_74783_a("Rec", this.receivers);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.task = nbt.func_74775_l("Task");
        this.sender = nbt.func_74779_i("Sen");
        this.receivers = nbt.func_74759_k("Rec");
    }
    
    static {
        IPacket.handle(PacketSendTaskDim.class, () -> new PacketSendTaskDim());
    }
}
