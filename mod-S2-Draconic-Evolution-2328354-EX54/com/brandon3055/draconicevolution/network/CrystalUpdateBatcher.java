// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import java.util.LinkedHashMap;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import java.util.HashMap;
import com.brandon3055.draconicevolution.utils.LogHelper;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.DraconicEvolution;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import java.util.Map;

public class CrystalUpdateBatcher extends PacketCompressible
{
    public static final Map<Integer, BlockPos> ID_CRYSTAL_MAP;
    private static final Map<EntityPlayerMP, List<BatchedCrystalUpdate>> batchQue;
    private List<BatchedCrystalUpdate> packetData;
    
    public static void queData(final BatchedCrystalUpdate update, final EntityPlayerMP target) {
        if (!CrystalUpdateBatcher.batchQue.containsKey(target)) {
            CrystalUpdateBatcher.batchQue.put(target, new ArrayList<BatchedCrystalUpdate>());
        }
        CrystalUpdateBatcher.batchQue.get(target).add(update);
    }
    
    public static void tickEnd() {
        if (!CrystalUpdateBatcher.batchQue.isEmpty()) {
            for (final EntityPlayerMP playerMP : CrystalUpdateBatcher.batchQue.keySet()) {
                final CrystalUpdateBatcher packet = new CrystalUpdateBatcher();
                packet.packetData = CrystalUpdateBatcher.batchQue.get(playerMP);
                DraconicEvolution.network.sendTo((IMessage)packet, playerMP);
            }
            CrystalUpdateBatcher.batchQue.clear();
        }
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        if (this.packetData.size() > 32767) {
            LogHelper.error((Object)"Do you seriously have more that 32000 crystals in your base? W... T... F...");
            buf.writeShort(0);
            return;
        }
        buf.writeShort(this.packetData.size());
        for (final BatchedCrystalUpdate update : this.packetData) {
            update.writeData(buf);
        }
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        this.packetData = new ArrayList<BatchedCrystalUpdate>();
        for (int size = buf.readShort(), i = 0; i < size; ++i) {
            final BatchedCrystalUpdate update = new BatchedCrystalUpdate();
            update.readData(buf);
            this.packetData.add(update);
        }
    }
    
    static {
        ID_CRYSTAL_MAP = new HashMap<Integer, BlockPos>();
        batchQue = new HashMap<EntityPlayerMP, List<BatchedCrystalUpdate>>();
    }
    
    public static class Handler extends MessageHandlerWrapper<CrystalUpdateBatcher, IMessage>
    {
        public IMessage handleMessage(final CrystalUpdateBatcher message, final MessageContext ctx) {
            for (final BatchedCrystalUpdate update : message.packetData) {
                if (!CrystalUpdateBatcher.ID_CRYSTAL_MAP.containsKey(update.crystalID)) {
                    continue;
                }
                final TileEntity tile = BrandonsCore.proxy.getClientWorld().func_175625_s((BlockPos)CrystalUpdateBatcher.ID_CRYSTAL_MAP.get(update.crystalID));
                if (!(tile instanceof TileCrystalBase) || tile.func_145837_r()) {
                    continue;
                }
                ((TileCrystalBase)tile).receiveBatchedUpdate(update);
            }
            return null;
        }
    }
    
    public static class BatchedCrystalUpdate
    {
        public int crystalID;
        public int crystalCapacity;
        public Map<Byte, Byte> indexToFlowMap;
        
        public BatchedCrystalUpdate() {
            this.indexToFlowMap = new LinkedHashMap<Byte, Byte>();
        }
        
        public BatchedCrystalUpdate(final int crystalID, final int crystalCapacity) {
            this.indexToFlowMap = new LinkedHashMap<Byte, Byte>();
            this.crystalID = crystalID;
            this.crystalCapacity = crystalCapacity;
        }
        
        public void writeData(final ByteBuf buf) {
            buf.writeInt(this.crystalID);
            buf.writeInt(this.crystalCapacity);
            buf.writeByte(this.indexToFlowMap.size());
            for (final Byte index : this.indexToFlowMap.keySet()) {
                buf.writeByte((int)index);
                buf.writeByte((int)this.indexToFlowMap.get(index));
            }
        }
        
        public void readData(final ByteBuf buf) {
            this.crystalID = buf.readInt();
            this.crystalCapacity = buf.readInt();
            final byte count = buf.readByte();
            for (int i = 0; i < count; ++i) {
                final byte index = buf.readByte();
                this.indexToFlowMap.put(index, buf.readByte());
            }
        }
    }
}
