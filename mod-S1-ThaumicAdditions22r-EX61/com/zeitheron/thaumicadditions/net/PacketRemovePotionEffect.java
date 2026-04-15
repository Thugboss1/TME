// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import com.zeitheron.hammercore.net.IPacket;

public class PacketRemovePotionEffect implements IPacket
{
    Potion potion;
    
    public PacketRemovePotionEffect(final Potion potion) {
        this.potion = potion;
    }
    
    public PacketRemovePotionEffect() {
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("p", this.potion.getRegistryName().toString());
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.potion = (Potion)ForgeRegistries.POTIONS.getValue(new ResourceLocation(nbt.func_74779_i("p")));
    }
    
    @SideOnly(Side.CLIENT)
    public IPacket executeOnClient(final PacketContext net) {
        Minecraft.func_71410_x().field_71439_g.func_184589_d(this.potion);
        return null;
    }
}
