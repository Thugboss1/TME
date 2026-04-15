// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import javax.annotation.Nullable;
import com.verdantartifice.thaumicwonders.common.items.misc.ItemStructureDiviner;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketStructureDivinerAction implements IMessage
{
    private int targetType;
    
    public PacketStructureDivinerAction() {
        this.targetType = -1;
    }
    
    public PacketStructureDivinerAction(final int type) {
        this.targetType = type;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.targetType = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.targetType);
    }
    
    public static class Handler implements IMessageHandler<PacketStructureDivinerAction, IMessage>
    {
        public IMessage onMessage(final PacketStructureDivinerAction message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        private void handle(final PacketStructureDivinerAction message, final MessageContext ctx) {
            final EntityPlayerMP entityPlayer = ctx.getServerHandler().field_147369_b;
            final ItemStack divinerStack = this.getDivinerStack(entityPlayer);
            if (divinerStack == null) {
                return;
            }
            final String targetStr = this.getTargetStr(message.targetType);
            if (targetStr == null) {
                if (divinerStack.func_77942_o()) {
                    divinerStack.func_77978_p().func_82580_o("targetPoint");
                }
            }
            else {
                final BlockPos targetPos = entityPlayer.func_130014_f_().func_190528_a(targetStr, entityPlayer.func_180425_c(), false);
                if (targetPos == null) {
                    if (divinerStack.func_77942_o()) {
                        divinerStack.func_77978_p().func_82580_o("targetPoint");
                    }
                    PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage("event.structure_diviner.not_found"), entityPlayer);
                }
                else {
                    if (!divinerStack.func_77942_o()) {
                        divinerStack.func_77982_d(new NBTTagCompound());
                    }
                    divinerStack.func_77978_p().func_74772_a("targetPoint", targetPos.func_177986_g());
                    final BlockPos fudgedPos = new BlockPos(targetPos.func_177958_n(), entityPlayer.func_180425_c().func_177956_o(), targetPos.func_177952_p());
                    final double distanceSq = entityPlayer.func_180425_c().func_177951_i((Vec3i)fudgedPos);
                    String key;
                    if (distanceSq < 100.0) {
                        key = "event.structure_diviner.found.here";
                    }
                    else if (distanceSq < 10000.0) {
                        key = "event.structure_diviner.found.near";
                    }
                    else if (distanceSq < 1000000.0) {
                        key = "event.structure_diviner.found.far";
                    }
                    else if (distanceSq < 1.0E8) {
                        key = "event.structure_diviner.found.very_far";
                    }
                    else {
                        key = "event.structure_diviner.found.extreme";
                    }
                    PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage(key), entityPlayer);
                }
            }
        }
        
        @Nullable
        private ItemStack getDivinerStack(final EntityPlayerMP entityPlayer) {
            ItemStack stack = entityPlayer.func_184614_ca();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemStructureDiviner) {
                return stack;
            }
            stack = entityPlayer.func_184592_cb();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemStructureDiviner) {
                return stack;
            }
            return null;
        }
        
        @Nullable
        private String getTargetStr(final int targetType) {
            switch (targetType) {
                case 0: {
                    return "Village";
                }
                case 1: {
                    return "Temple";
                }
                case 2: {
                    return "Mineshaft";
                }
                case 3: {
                    return "Monument";
                }
                case 4: {
                    return "Mansion";
                }
                case 5: {
                    return "Stronghold";
                }
                case 6: {
                    return "Fortress";
                }
                case 7: {
                    return "EndCity";
                }
                default: {
                    return null;
                }
            }
        }
    }
}
