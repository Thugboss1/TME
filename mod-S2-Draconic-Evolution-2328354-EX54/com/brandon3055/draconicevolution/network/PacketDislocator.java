// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.nbt.NBTTagList;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.nbt.NBTBase;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.handlers.HandHelper;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketDislocator implements IMessage
{
    public static final int ADDDESTINATION = 0;
    public static final int REMOVEDESTINATION = 1;
    public static final int UPDATENAME = 2;
    public static final int UPDATELOCK = 3;
    public static final int CHANGESELECTION = 4;
    public static final int UPDATEOFFSET = 5;
    public static final int ADDFUEL = 6;
    public static final int UPDATEDESTINATION = 7;
    public static final int TELEPORT = 8;
    public static final int SCROLL = 9;
    public static final int MOVELOCATION = 10;
    private int data;
    private boolean dataB;
    private byte function;
    private Teleporter.TeleportLocation location;
    
    public PacketDislocator() {
        this.data = 0;
        this.function = -1;
    }
    
    public PacketDislocator(final int function, final int data, final boolean b) {
        this.data = 0;
        this.function = -1;
        this.data = data;
        this.function = (byte)function;
        this.dataB = b;
    }
    
    public PacketDislocator(final Teleporter.TeleportLocation location, final int function) {
        this.data = 0;
        this.function = -1;
        this.location = location;
        this.function = (byte)function;
    }
    
    public PacketDislocator(final Teleporter.TeleportLocation location, final int function, final int data) {
        this.data = 0;
        this.function = -1;
        this.data = data;
        this.location = location;
        this.function = (byte)function;
    }
    
    public void toBytes(final ByteBuf bytes) {
        bytes.writeByte((int)this.function);
        if (this.function == 0 || this.function == 7) {
            bytes.writeDouble(this.location.getXCoord());
            bytes.writeDouble(this.location.getYCoord());
            bytes.writeDouble(this.location.getZCoord());
            bytes.writeInt(this.location.getDimension());
            bytes.writeFloat(this.location.getPitch());
            bytes.writeFloat(this.location.getYaw());
            ByteBufUtils.writeUTF8String(bytes, this.location.getName());
            if (this.function == 7) {
                bytes.writeInt(this.data);
            }
        }
        if (this.function == 3 || this.function == 10) {
            bytes.writeInt(this.data);
            bytes.writeBoolean(this.dataB);
        }
        if (this.function == 5 || this.function == 4 || this.function == 1 || this.function == 6 || this.function == 9) {
            bytes.writeInt(this.data);
        }
        if (this.function == 2) {
            ByteBufUtils.writeUTF8String(bytes, this.location.getName());
            bytes.writeInt(this.data);
        }
        if (this.function == 8) {
            bytes.writeInt(this.data);
        }
    }
    
    public void fromBytes(final ByteBuf bytes) {
        this.function = bytes.readByte();
        if (this.function == 0 || this.function == 7) {
            (this.location = new Teleporter.TeleportLocation()).setXCoord(bytes.readDouble());
            this.location.setYCoord(bytes.readDouble());
            this.location.setZCoord(bytes.readDouble());
            this.location.setDimension(bytes.readInt());
            this.location.setPitch(bytes.readFloat());
            this.location.setYaw(bytes.readFloat());
            this.location.setName(ByteBufUtils.readUTF8String(bytes));
            if (this.function == 7) {
                this.data = bytes.readInt();
            }
        }
        if (this.function == 3 || this.function == 10) {
            this.data = bytes.readInt();
            this.dataB = bytes.readBoolean();
        }
        if (this.function == 5 || this.function == 4 || this.function == 1 || this.function == 6 || this.function == 9) {
            this.data = bytes.readInt();
        }
        if (this.function == 2) {
            (this.location = new Teleporter.TeleportLocation()).setName(ByteBufUtils.readUTF8String(bytes));
            this.data = bytes.readInt();
        }
        if (this.function == 8) {
            this.data = bytes.readInt();
        }
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketDislocator, IMessage>
    {
        public IMessage handleMessage(final PacketDislocator message, final MessageContext ctx) {
            final ItemStack teleporter = HandHelper.getItem((EntityPlayer)ctx.getServerHandler().field_147369_b, (Item)DEFeatures.dislocatorAdvanced);
            if (teleporter.func_190926_b()) {
                return null;
            }
            final NBTTagCompound compound = ItemNBTHelper.getCompound(teleporter);
            final NBTTagList list = compound.func_150295_c("Locations", 10);
            if (message.function == 0) {
                final NBTTagCompound tag = new NBTTagCompound();
                message.location.setDimensionName(BrandonsCore.proxy.getMCServer().func_71218_a(message.location.getDimension()).field_73011_w.func_186058_p().func_186065_b());
                message.location.setXCoord(ctx.getServerHandler().field_147369_b.field_70165_t);
                message.location.setYCoord(ctx.getServerHandler().field_147369_b.field_70163_u);
                message.location.setZCoord(ctx.getServerHandler().field_147369_b.field_70161_v);
                message.location.writeToNBT(tag);
                list.func_74742_a((NBTBase)tag);
                compound.func_74782_a("Locations", (NBTBase)list);
                teleporter.func_77982_d(compound);
            }
            if (message.function == 9) {
                final int selected = ItemNBTHelper.getShort(teleporter, "Selection", (short)0);
                final int selectionOffset = ItemNBTHelper.getInteger(teleporter, "SelectionOffset", 0);
                final int maxSelect = Math.min(list.func_74745_c() - 1, 11);
                final int maxOffset = Math.max(list.func_74745_c() - 12, 0);
                if (message.data > 0 && selected < maxSelect) {
                    ItemNBTHelper.setShort(teleporter, "Selection", (short)(selected + 1));
                    return null;
                }
                if (message.data > 0 && selectionOffset < maxOffset) {
                    ItemNBTHelper.setInteger(teleporter, "SelectionOffset", selectionOffset + 1);
                    return null;
                }
                if (message.data < 0 && selected > 0) {
                    ItemNBTHelper.setShort(teleporter, "Selection", (short)(selected - 1));
                    return null;
                }
                if (message.data < 0 && selectionOffset > 0) {
                    ItemNBTHelper.setInteger(teleporter, "SelectionOffset", selectionOffset - 1);
                    return null;
                }
            }
            if (message.function == 7) {
                final NBTTagCompound tag = list.func_150305_b(message.data);
                message.location.setDimensionName(BrandonsCore.proxy.getMCServer().func_71218_a(message.location.getDimension()).field_73011_w.func_186058_p().func_186065_b());
                message.location.setXCoord(ctx.getServerHandler().field_147369_b.field_70165_t);
                message.location.setYCoord(ctx.getServerHandler().field_147369_b.field_70163_u);
                message.location.setZCoord(ctx.getServerHandler().field_147369_b.field_70161_v);
                message.location.writeToNBT(tag);
                list.func_150304_a(message.data, (NBTBase)tag);
                compound.func_74782_a("Locations", (NBTBase)list);
                teleporter.func_77982_d(compound);
            }
            if (message.function == 3) {
                list.func_150305_b(message.data).func_74757_a("WP", message.dataB);
                compound.func_74782_a("Locations", (NBTBase)list);
                teleporter.func_77982_d(compound);
            }
            if (message.function == 1) {
                list.func_74744_a(message.data);
                compound.func_74782_a("Locations", (NBTBase)list);
                teleporter.func_77982_d(compound);
            }
            if (message.function == 2) {
                list.func_150305_b(message.data).func_74778_a("Name", message.location.getName());
                compound.func_74782_a("Locations", (NBTBase)list);
                teleporter.func_77982_d(compound);
            }
            if (message.function == 8) {
                final int fuel = ItemNBTHelper.getInteger(teleporter, "Fuel", 0);
                if (!ctx.getServerHandler().field_147369_b.field_71075_bZ.field_75098_d) {
                    ItemNBTHelper.setInteger(teleporter, "Fuel", fuel - 1);
                }
                final Teleporter.TeleportLocation destination = new Teleporter.TeleportLocation();
                destination.readFromNBT(list.func_150305_b(message.data));
                if (!ctx.getServerHandler().field_147369_b.field_70170_p.field_72995_K) {
                    DESoundHandler.playSoundFromServer(ctx.getServerHandler().field_147369_b.field_70170_p, ctx.getServerHandler().field_147369_b.field_70165_t, ctx.getServerHandler().field_147369_b.field_70163_u, ctx.getServerHandler().field_147369_b.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, ctx.getServerHandler().field_147369_b.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
                }
                destination.teleport((Entity)ctx.getServerHandler().field_147369_b);
                if (!ctx.getServerHandler().field_147369_b.field_70170_p.field_72995_K) {
                    DESoundHandler.playSoundFromServer(ctx.getServerHandler().field_147369_b.field_70170_p, ctx.getServerHandler().field_147369_b.field_70165_t, ctx.getServerHandler().field_147369_b.field_70163_u, ctx.getServerHandler().field_147369_b.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, ctx.getServerHandler().field_147369_b.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
                }
            }
            if (message.function == 10) {
                final int selected = ItemNBTHelper.getShort(teleporter, "Selection", (short)0);
                final int selectionOffset = ItemNBTHelper.getInteger(teleporter, "SelectionOffset", 0);
                final int maxSelect = Math.min(list.func_74745_c() - 1, 11);
                final int maxOffset = Math.max(list.func_74745_c() - 12, 0);
                if (message.dataB) {
                    if (selected > 0) {
                        final NBTTagCompound temp = list.func_150305_b(selected + selectionOffset);
                        list.func_150304_a(selected + selectionOffset, (NBTBase)list.func_150305_b(selected + selectionOffset - 1));
                        list.func_150304_a(selected + selectionOffset - 1, (NBTBase)temp);
                        compound.func_74782_a("Locations", (NBTBase)list);
                        teleporter.func_77982_d(compound);
                        ItemNBTHelper.setShort(teleporter, "Selection", (short)(ItemNBTHelper.getShort(teleporter, "Selection", (short)0) - 1));
                    }
                }
                else if (selected < maxSelect) {
                    final NBTTagCompound temp = list.func_150305_b(selected + selectionOffset);
                    list.func_150304_a(selected + selectionOffset, (NBTBase)list.func_150305_b(selected + selectionOffset + 1));
                    list.func_150304_a(selected + selectionOffset + 1, (NBTBase)temp);
                    compound.func_74782_a("Locations", (NBTBase)list);
                    teleporter.func_77982_d(compound);
                    ItemNBTHelper.setShort(teleporter, "Selection", (short)(ItemNBTHelper.getShort(teleporter, "Selection", (short)0) + 1));
                }
            }
            if (message.function == 6) {
                final int fuel = ItemNBTHelper.getInteger(teleporter, "Fuel", 0);
                int count = 0;
                for (int i = 0; i < message.data && ctx.getServerHandler().field_147369_b.field_71071_by.func_70431_c(new ItemStack(Items.field_151079_bi)); ++i) {
                    ctx.getServerHandler().field_147369_b.field_71071_by.func_174925_a(Items.field_151079_bi, 0, 1, (NBTTagCompound)null);
                    ++count;
                }
                ItemNBTHelper.setInteger(teleporter, "Fuel", fuel + DEConfig.dislocatorUsesPerPearl * count);
            }
            if (message.function == 4) {
                ItemNBTHelper.setShort(teleporter, "Selection", (short)message.data);
            }
            if (message.function == 5) {
                ItemNBTHelper.setInteger(teleporter, "SelectionOffset", message.data);
            }
            return null;
        }
    }
}
