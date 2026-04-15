// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.inventory.gui.GuiChester;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import com.zeitheron.hammercore.net.IPacket;

public class PacketSyncTrunk implements IPacket
{
    private UUID uuid;
    private NBTTagCompound nbt;
    private int id;
    
    public PacketSyncTrunk() {
    }
    
    public PacketSyncTrunk(final Entity entity) {
        this.uuid = entity.func_110124_au();
        this.id = entity.func_145782_y();
        (this.nbt = entity.func_189511_e(new NBTTagCompound())).func_82580_o("Pos");
    }
    
    @SideOnly(Side.CLIENT)
    public IPacket executeOnClient(final PacketContext net) {
        final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(this.id);
        if (e != null) {
            final NBTTagList nbttaglist = new NBTTagList();
            for (final double d0 : new double[] { e.field_70165_t, e.field_70163_u, e.field_70161_v }) {
                nbttaglist.func_74742_a((NBTBase)new NBTTagDouble(d0));
            }
            this.nbt.func_74782_a("Pos", (NBTBase)nbttaglist);
            e.func_70020_e(this.nbt);
        }
        Minecraft.func_71410_x().func_152344_a(() -> {
            if (e instanceof EntityChester) {
                Minecraft.func_71410_x();
                final GuiChester gui = new GuiChester((EntityChester)e, (EntityPlayer)Minecraft.func_71410_x().field_71439_g);
                final Minecraft minecraft;
                final GuiScreen guiScreen;
                minecraft.func_147108_a(guiScreen);
                Minecraft.func_71410_x().field_71439_g.field_71070_bA = gui.field_147002_h;
            }
            return;
        });
        return null;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.uuid = nbt.func_186857_a("p1");
        this.nbt = nbt.func_74775_l("p2");
        this.id = nbt.func_74762_e("p3");
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_186854_a("p1", this.uuid);
        nbt.func_74782_a("p2", (NBTBase)this.nbt);
        nbt.func_74768_a("p3", this.id);
    }
}
