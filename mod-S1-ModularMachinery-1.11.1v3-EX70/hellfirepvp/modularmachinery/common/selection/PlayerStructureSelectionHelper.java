// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.selection;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.HashMap;
import net.minecraft.server.MinecraftServer;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.io.IOException;
import com.google.common.io.Files;
import java.nio.charset.Charset;
import java.io.File;
import hellfirepvp.modularmachinery.common.CommonProxy;
import java.util.Date;
import java.text.SimpleDateFormat;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import hellfirepvp.modularmachinery.common.network.PktSyncSelection;
import hellfirepvp.modularmachinery.ModularMachinery;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import java.util.Map;

public class PlayerStructureSelectionHelper
{
    public static StructureSelection clientSelection;
    private static Map<UUID, StructureSelection> activeSelectionMap;
    
    public static void toggleInSelection(final EntityPlayer player, final BlockPos pos) {
        PlayerStructureSelectionHelper.activeSelectionMap.computeIfAbsent(player.func_110124_au(), uuid -> new StructureSelection()).togglePosition(pos);
    }
    
    public static void purgeSelection(final EntityPlayer player) {
        if (player == null) {
            return;
        }
        PlayerStructureSelectionHelper.activeSelectionMap.remove(player.func_110124_au());
    }
    
    @SubscribeEvent
    public void onDisconnect(final FMLNetworkEvent.ServerDisconnectionFromClientEvent event) {
        final INetHandlerPlayServer handlerServer = (INetHandlerPlayServer)event.getHandler();
        if (handlerServer instanceof NetHandlerPlayServer) {
            purgeSelection((EntityPlayer)((NetHandlerPlayServer)handlerServer).field_147369_b);
        }
    }
    
    public static void sendSelection(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            ModularMachinery.NET_CHANNEL.sendTo((IMessage)new PktSyncSelection(PlayerStructureSelectionHelper.activeSelectionMap.computeIfAbsent(player.func_110124_au(), uuid -> new StructureSelection()).getSelectedPositions()), (EntityPlayerMP)player);
        }
    }
    
    public static void finalizeSelection(final EnumFacing controllerFacing, final World world, final BlockPos pos, final EntityPlayer player) {
        final StructureSelection sel = PlayerStructureSelectionHelper.activeSelectionMap.get(player.func_110124_au());
        if (sel == null || sel.selectedPositions.isEmpty()) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("message.structurebuild.empty", new Object[0]));
            return;
        }
        player.func_145747_a((ITextComponent)new TextComponentTranslation("message.structurebuild.confirmrotation", new Object[] { controllerFacing.func_176610_l() }));
        BlockArray out = sel.compressAsArray(world, pos);
        if (controllerFacing != EnumFacing.NORTH) {
            int rotation = 0;
            for (EnumFacing face = controllerFacing; face != EnumFacing.NORTH; face = face.func_176735_f(), rotation += 90, out = out.rotateYCCW()) {}
            player.func_145747_a((ITextComponent)new TextComponentTranslation("message.structurebuild.confirmrotation.rotating", new Object[] { String.valueOf(rotation) }));
        }
        if (FMLCommonHandler.instance().getMinecraftServerInstance() != null) {
            final String serializedArray = out.serializeAsMachineJson();
            final MinecraftServer ms = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (ms.func_71262_S()) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("message.structurebuild.warndedicated", new Object[0]));
            }
            final String timestampAppend = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date());
            final String fileName = "machine-" + player.func_70005_c_() + "-" + timestampAppend;
            final File directory = CommonProxy.dataHolder.getMachineryDirectory();
            File machineOut = new File(directory, fileName + ".json");
            for (int increment = 0; machineOut.exists(); machineOut = new File(directory, fileName + " (" + increment + ").json"), ++increment) {}
            try {
                Files.write((CharSequence)serializedArray, machineOut, Charset.forName("UTF-8"));
                player.func_145747_a((ITextComponent)new TextComponentTranslation("message.structurebuild.save", new Object[] { machineOut.getName() }));
            }
            catch (final IOException e) {
                e.printStackTrace();
                player.func_145747_a((ITextComponent)new TextComponentTranslation("message.structurebuild.fail", new Object[0]));
                if (machineOut.exists()) {
                    machineOut.delete();
                }
            }
        }
    }
    
    static {
        PlayerStructureSelectionHelper.clientSelection = null;
        PlayerStructureSelectionHelper.activeSelectionMap = new HashMap<UUID, StructureSelection>();
    }
    
    public static class StructureSelection
    {
        private List<BlockPos> selectedPositions;
        
        private StructureSelection() {
            this.selectedPositions = new LinkedList<BlockPos>();
        }
        
        public StructureSelection(final List<BlockPos> selectedPositions) {
            this.selectedPositions = new LinkedList<BlockPos>();
            this.selectedPositions = selectedPositions;
        }
        
        public List<BlockPos> getSelectedPositions() {
            return new ArrayList<BlockPos>(this.selectedPositions);
        }
        
        private void togglePosition(final BlockPos pos) {
            if (this.selectedPositions.contains(pos)) {
                this.selectedPositions.remove(pos);
            }
            else {
                this.selectedPositions.add(pos);
            }
        }
        
        private BlockArray compressAsArray(final World world, final BlockPos center) {
            final BlockArray out = new BlockArray();
            for (final BlockPos pos : this.selectedPositions) {
                final IBlockState state = world.func_180495_p(pos);
                final BlockArray.IBlockStateDescriptor descr = new BlockArray.IBlockStateDescriptor(state);
                final BlockArray.BlockInformation bi = new BlockArray.BlockInformation(Lists.newArrayList((Object[])new BlockArray.IBlockStateDescriptor[] { descr }));
                final TileEntity te = world.func_175625_s(pos);
                if (te != null) {
                    final NBTTagCompound cmp = new NBTTagCompound();
                    te.func_189515_b(cmp);
                    cmp.func_82580_o("x");
                    cmp.func_82580_o("y");
                    cmp.func_82580_o("z");
                    bi.setMatchingTag(cmp);
                }
                out.addBlock(pos.func_177973_b((Vec3i)center), bi);
            }
            return out;
        }
    }
}
