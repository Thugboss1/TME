// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.multipart;

import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.Collection;
import io.netty.buffer.ByteBuf;
import java.util.function.Function;
import net.minecraft.util.EnumFacing;
import mekanism.api.TileNetworkList;
import java.util.Optional;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import mcmultipart.api.slot.EnumFaceSlot;
import mcmultipart.api.multipart.IMultipartTile;
import mcmultipart.api.slot.IPartSlot;
import mcmultipart.api.container.IMultipartContainer;
import mcmultipart.api.world.IMultipartBlockAccess;
import net.minecraft.tileentity.TileEntity;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import java.util.List;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import mekanism.common.base.ITileNetwork;

public class MultipartTileNetworkJoiner implements ITileNetwork
{
    private final Int2ObjectMap<ITileNetwork> tileSideMap;
    
    public MultipartTileNetworkJoiner(final List<ITileNetwork> tileList) {
        this.tileSideMap = (Int2ObjectMap<ITileNetwork>)new Int2ObjectArrayMap(7);
        IMultipartContainer container = null;
        final TileEntity first = (TileEntity)tileList.get(0);
        final IBlockAccess world = (IBlockAccess)first.func_145831_w();
        if (world instanceof IMultipartBlockAccess) {
            container = ((IMultipartBlockAccess)world).getPartInfo().getContainer();
        }
        else {
            final TileEntity worldTile = first.func_145831_w().func_175625_s(first.func_174877_v());
            if (worldTile instanceof IMultipartContainer) {
                container = (IMultipartContainer)worldTile;
            }
        }
        if (container != null) {
            for (final IPartSlot slot : container.getParts().keySet()) {
                final Optional<IMultipartTile> partTile = container.getPartTile(slot);
                if (partTile.isPresent()) {
                    final int tileIndex = tileList.indexOf(partTile.get().getTileEntity());
                    if (tileIndex < 0) {
                        continue;
                    }
                    final byte slotValue = (byte)((slot instanceof EnumFaceSlot) ? ((byte)((EnumFaceSlot)slot).ordinal()) : 6);
                    this.tileSideMap.put((int)slotValue, (Object)tileList.get(tileIndex));
                }
            }
        }
    }
    
    public static void addMultipartHeader(final TileEntity entity, final TileNetworkList data, final EnumFacing facing) {
        int tileNetworkParts = 0;
        final IMultipartContainer container = MultipartMekanism.getContainer((IBlockAccess)entity.func_145831_w(), entity.func_174877_v());
        if (container != null) {
            for (final IPartSlot slot : container.getParts().keySet()) {
                final TileEntity part = container.getPartTile(slot).map(IMultipartTile::getTileEntity).orElse(null);
                if (part instanceof ITileNetwork && ++tileNetworkParts > 1) {
                    break;
                }
            }
        }
        if (tileNetworkParts > 1) {
            data.add(0, (Object)(byte)((facing == null) ? 6 : facing.ordinal()));
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        while (dataStream.readableBytes() > 0) {
            final byte side = dataStream.readByte();
            final ITileNetwork networkTile = (ITileNetwork)this.tileSideMap.get((int)side);
            if (networkTile == null) {
                break;
            }
            networkTile.handlePacketData(dataStream);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        final TileNetworkList childData = new TileNetworkList();
        final IntIterator iterator = this.tileSideMap.keySet().iterator();
        while (iterator.hasNext()) {
            final int slotValue = iterator.nextInt();
            ((ITileNetwork)this.tileSideMap.get(slotValue)).getNetworkedData(childData);
            data.addAll((Collection)childData);
            childData.clear();
        }
        return data;
    }
}
