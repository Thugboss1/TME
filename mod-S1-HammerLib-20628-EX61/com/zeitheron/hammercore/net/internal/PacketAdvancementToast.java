// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.advancements.Advancement;
import net.minecraft.client.gui.toasts.IToast;
import net.minecraft.client.gui.toasts.AdvancementToast;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketAdvancementToast implements IPacket
{
    private ResourceLocation advancement;
    
    public PacketAdvancementToast(final ResourceLocation advancement) {
        this.advancement = advancement;
    }
    
    public PacketAdvancementToast() {
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("Advancement", this.advancement.toString());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.advancement = new ResourceLocation(nbt.func_74779_i("Advancement"));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        final Advancement adv = Minecraft.func_71410_x().func_147114_u().func_191982_f().func_194229_a().func_192084_a(this.advancement);
        if (adv != null) {
            Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)new AdvancementToast(adv));
        }
    }
    
    static {
        IPacket.handle(PacketAdvancementToast.class, PacketAdvancementToast::new);
    }
}
