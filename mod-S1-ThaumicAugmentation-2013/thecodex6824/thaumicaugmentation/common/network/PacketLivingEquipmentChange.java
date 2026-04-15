// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import net.minecraft.nbt.NBTTagCompound;
import java.io.DataOutput;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import net.minecraft.item.Item;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketLivingEquipmentChange implements IMessage
{
    protected static final int MAX_NBT_SIZE = 2097152;
    protected int entity;
    protected EntityEquipmentSlot slot;
    protected ItemStack stack;
    
    public PacketLivingEquipmentChange() {
    }
    
    public PacketLivingEquipmentChange(final int entityID, final EntityEquipmentSlot equipSlot, final ItemStack newStack) {
        this.entity = entityID;
        this.slot = equipSlot;
        this.stack = newStack.func_77946_l();
    }
    
    protected EntityEquipmentSlot slotFromIndex(final int slotIndex) {
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            if (slot.func_188452_c() == slotIndex) {
                return slot;
            }
        }
        return EntityEquipmentSlot.MAINHAND;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entity = buf.readInt();
        this.slot = this.slotFromIndex(buf.readInt());
        final int itemID = buf.readInt();
        if (itemID >= 0) {
            final int count = buf.readInt();
            final int meta = buf.readInt();
            this.stack = new ItemStack(Item.func_150899_d(itemID), count, meta);
            final int payloadSize = buf.readInt();
            if (payloadSize > 0) {
                final byte[] buffer = new byte[Math.min(payloadSize, 2097152)];
                buf.readBytes(buffer, 0, buffer.length);
                try (final DataInputStream stream = new DataInputStream(new ByteArrayInputStream(buffer))) {
                    this.stack.func_77973_b().readNBTShareTag(this.stack, CompressedStreamTools.func_74794_a(stream));
                }
                catch (final IOException ex) {
                    ThaumicAugmentation.getLogger().warn("Unable to deserialize PacketLivingEquipmentChange: " + ex.getMessage());
                }
            }
        }
        else {
            this.stack = ItemStack.field_190927_a;
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entity);
        buf.writeInt(this.slot.func_188452_c());
        if (this.stack.func_190926_b()) {
            buf.writeInt(-1);
        }
        else {
            buf.writeInt(Item.func_150891_b(this.stack.func_77973_b()));
            buf.writeInt(this.stack.func_190916_E());
            buf.writeInt(this.stack.func_77960_j());
            if (this.stack.func_77984_f() || this.stack.func_77973_b().func_77651_p()) {
                final NBTTagCompound tag = this.stack.func_77973_b().getNBTShareTag(this.stack);
                if (tag != null) {
                    byte[] tagBuffer = null;
                    try (final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                         final DataOutputStream output = new DataOutputStream(bytes)) {
                        CompressedStreamTools.func_74800_a(tag, (DataOutput)output);
                        tagBuffer = bytes.toByteArray();
                    }
                    catch (final IOException ex) {
                        ThaumicAugmentation.getLogger().warn("Unable to serialize PacketLivingEquipmentChange: " + ex.getMessage());
                    }
                    buf.writeInt(Math.min(tagBuffer.length, 2097152));
                    buf.writeBytes(tagBuffer, 0, Math.min(tagBuffer.length, 2097152));
                }
                else {
                    buf.writeInt(-1);
                }
            }
            else {
                buf.writeInt(-1);
            }
        }
    }
    
    public int getEntityID() {
        return this.entity;
    }
    
    public EntityEquipmentSlot getSlot() {
        return this.slot;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
}
