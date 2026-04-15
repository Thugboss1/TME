// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.tiles.TileShadowEnchanter;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.thaumicadditions.inventory.container.ContainerShadowEnchanter;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.Enchantment;
import com.zeitheron.hammercore.net.IPacket;

public class PacketHandleShadowLvl implements IPacket
{
    Enchantment ench;
    int action;
    
    public static PacketHandleShadowLvl create(final int action, final Enchantment ench) {
        final PacketHandleShadowLvl p = new PacketHandleShadowLvl();
        p.ench = ench;
        p.action = action;
        return p;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("a", this.action);
        nbt.func_74778_a("e", this.ench.getRegistryName().toString());
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.action = nbt.func_74762_e("a");
        this.ench = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation(nbt.func_74779_i("e")));
    }
    
    public void executeOnServer2(final PacketContext net) {
        final EntityPlayerMP mp = net.getSender();
        if (mp != null && mp.field_71070_bA instanceof ContainerShadowEnchanter) {
            final ContainerShadowEnchanter cse = (ContainerShadowEnchanter)Cast.cast((Object)mp.field_71070_bA);
            final TileShadowEnchanter ench = (TileShadowEnchanter)cse.t;
            if (ench != null && this.ench != null) {
                if (this.action == 1) {
                    ench.upLvl(this.ench, (EntityPlayer)mp);
                }
                if (this.action == 2) {
                    ench.downLvl(this.ench, (EntityPlayer)mp);
                }
            }
        }
    }
}
