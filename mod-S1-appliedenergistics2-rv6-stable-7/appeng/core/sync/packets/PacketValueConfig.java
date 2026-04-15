// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.client.gui.GuiScreen;
import appeng.client.gui.implementations.GuiCraftingCPU;
import net.minecraft.client.Minecraft;
import appeng.container.AEBaseContainer;
import java.util.Iterator;
import appeng.api.util.IConfigManager;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import appeng.api.config.Settings;
import appeng.api.util.IConfigurableObject;
import appeng.container.implementations.ContainerNetworkTool;
import appeng.api.config.FuzzyMode;
import appeng.container.implementations.ContainerCellWorkbench;
import appeng.fluids.container.ContainerFluidStorageBus;
import appeng.container.implementations.ContainerStorageBus;
import appeng.container.implementations.ContainerPatternTerm;
import appeng.fluids.container.ContainerFluidLevelEmitter;
import appeng.container.implementations.ContainerLevelEmitter;
import appeng.container.implementations.ContainerPriority;
import appeng.container.implementations.ContainerSecurityStation;
import appeng.container.implementations.ContainerQuartzKnife;
import appeng.container.implementations.ContainerCraftingCPU;
import appeng.container.implementations.ContainerCraftConfirm;
import appeng.container.implementations.ContainerCraftingStatus;
import appeng.helpers.IMouseWheelItem;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.io.InputStream;
import java.io.DataInputStream;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketValueConfig extends AppEngPacket
{
    private final String Name;
    private final String Value;
    
    public PacketValueConfig(final ByteBuf stream) throws IOException {
        final DataInputStream dis = new DataInputStream(this.getPacketByteArray(stream, stream.readerIndex(), stream.readableBytes()));
        this.Name = dis.readUTF();
        this.Value = dis.readUTF();
    }
    
    public PacketValueConfig(final String name, final String value) throws IOException {
        this.Name = name;
        this.Value = value;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final DataOutputStream dos = new DataOutputStream(bos);
        dos.writeUTF(name);
        dos.writeUTF(value);
        data.writeBytes(bos.toByteArray());
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (this.Name.equals("Item") && ((!player.func_184586_b(EnumHand.MAIN_HAND).func_190926_b() && player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof IMouseWheelItem) || (!player.func_184586_b(EnumHand.OFF_HAND).func_190926_b() && player.func_184586_b(EnumHand.OFF_HAND).func_77973_b() instanceof IMouseWheelItem))) {
            EnumHand hand;
            if (!player.func_184586_b(EnumHand.MAIN_HAND).func_190926_b() && player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof IMouseWheelItem) {
                hand = EnumHand.MAIN_HAND;
            }
            else {
                if (player.func_184586_b(EnumHand.OFF_HAND).func_190926_b() || !(player.func_184586_b(EnumHand.OFF_HAND).func_77973_b() instanceof IMouseWheelItem)) {
                    return;
                }
                hand = EnumHand.OFF_HAND;
            }
            final ItemStack is = player.func_184586_b(hand);
            final IMouseWheelItem si = (IMouseWheelItem)is.func_77973_b();
            si.onWheel(is, this.Value.equals("WheelUp"));
        }
        else if (this.Name.equals("Terminal.Cpu") && c instanceof ContainerCraftingStatus) {
            final ContainerCraftingStatus qk = (ContainerCraftingStatus)c;
            qk.cycleCpu(this.Value.equals("Next"));
        }
        else if (this.Name.equals("Terminal.Cpu") && c instanceof ContainerCraftConfirm) {
            final ContainerCraftConfirm qk2 = (ContainerCraftConfirm)c;
            qk2.cycleCpu(this.Value.equals("Next"));
        }
        else if (this.Name.equals("Terminal.Start") && c instanceof ContainerCraftConfirm) {
            final ContainerCraftConfirm qk2 = (ContainerCraftConfirm)c;
            qk2.startJob();
        }
        else if (this.Name.equals("TileCrafting.Cancel") && c instanceof ContainerCraftingCPU) {
            final ContainerCraftingCPU qk3 = (ContainerCraftingCPU)c;
            qk3.cancelCrafting();
        }
        else if (this.Name.equals("QuartzKnife.Name") && c instanceof ContainerQuartzKnife) {
            final ContainerQuartzKnife qk4 = (ContainerQuartzKnife)c;
            qk4.setName(this.Value);
        }
        else if (this.Name.equals("TileSecurityStation.ToggleOption") && c instanceof ContainerSecurityStation) {
            final ContainerSecurityStation sc = (ContainerSecurityStation)c;
            sc.toggleSetting(this.Value, player);
        }
        else if (this.Name.equals("PriorityHost.Priority") && c instanceof ContainerPriority) {
            final ContainerPriority pc = (ContainerPriority)c;
            pc.setPriority(Integer.parseInt(this.Value), player);
        }
        else if (this.Name.equals("LevelEmitter.Value") && c instanceof ContainerLevelEmitter) {
            final ContainerLevelEmitter lvc = (ContainerLevelEmitter)c;
            lvc.setLevel(Long.parseLong(this.Value), player);
        }
        else if (this.Name.equals("FluidLevelEmitter.Value") && c instanceof ContainerFluidLevelEmitter) {
            final ContainerFluidLevelEmitter lvc2 = (ContainerFluidLevelEmitter)c;
            lvc2.setLevel(Long.parseLong(this.Value), player);
        }
        else if (this.Name.startsWith("PatternTerminal.") && c instanceof ContainerPatternTerm) {
            final ContainerPatternTerm cpt = (ContainerPatternTerm)c;
            if (this.Name.equals("PatternTerminal.CraftMode")) {
                cpt.getPatternTerminal().setCraftingRecipe(this.Value.equals("1"));
            }
            else if (this.Name.equals("PatternTerminal.Encode")) {
                cpt.encode();
            }
            else if (this.Name.equals("PatternTerminal.Clear")) {
                cpt.clear();
            }
            else if (this.Name.equals("PatternTerminal.Substitute")) {
                cpt.getPatternTerminal().setSubstitution(this.Value.equals("1"));
            }
        }
        else if (this.Name.startsWith("StorageBus.")) {
            if (this.Name.equals("StorageBus.Action")) {
                if (this.Value.equals("Partition")) {
                    if (c instanceof ContainerStorageBus) {
                        ((ContainerStorageBus)c).partition();
                    }
                    else if (c instanceof ContainerFluidStorageBus) {
                        ((ContainerFluidStorageBus)c).partition();
                    }
                }
                else if (this.Value.equals("Clear")) {
                    if (c instanceof ContainerStorageBus) {
                        ((ContainerStorageBus)c).clear();
                    }
                    else if (c instanceof ContainerFluidStorageBus) {
                        ((ContainerFluidStorageBus)c).clear();
                    }
                }
            }
        }
        else if (this.Name.startsWith("CellWorkbench.") && c instanceof ContainerCellWorkbench) {
            final ContainerCellWorkbench ccw = (ContainerCellWorkbench)c;
            if (this.Name.equals("CellWorkbench.Action")) {
                if (this.Value.equals("CopyMode")) {
                    ccw.nextWorkBenchCopyMode();
                }
                else if (this.Value.equals("Partition")) {
                    ccw.partition();
                }
                else if (this.Value.equals("Clear")) {
                    ccw.clear();
                }
            }
            else if (this.Name.equals("CellWorkbench.Fuzzy")) {
                ccw.setFuzzy(FuzzyMode.valueOf(this.Value));
            }
        }
        else if (c instanceof ContainerNetworkTool) {
            if (this.Name.equals("NetworkTool") && this.Value.equals("Toggle")) {
                ((ContainerNetworkTool)c).toggleFacadeMode();
            }
        }
        else if (c instanceof IConfigurableObject) {
            final IConfigManager cm = ((IConfigurableObject)c).getConfigManager();
            for (final Settings e : cm.getSettings()) {
                if (e.name().equals(this.Name)) {
                    final Enum<?> def = cm.getSetting(e);
                    try {
                        cm.putSetting(e, (Enum<?>)Enum.valueOf(def.getClass(), this.Value));
                    }
                    catch (final IllegalArgumentException ex) {}
                    break;
                }
            }
        }
    }
    
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (this.Name.equals("CustomName") && c instanceof AEBaseContainer) {
            ((AEBaseContainer)c).setCustomName(this.Value);
        }
        else if (this.Name.startsWith("SyncDat.")) {
            ((AEBaseContainer)c).stringSync(Integer.parseInt(this.Name.substring(8)), this.Value);
        }
        else if (this.Name.equals("CraftingStatus") && this.Value.equals("Clear")) {
            final GuiScreen gs = Minecraft.func_71410_x().field_71462_r;
            if (gs instanceof GuiCraftingCPU) {
                ((GuiCraftingCPU)gs).clearItems();
            }
        }
        else if (c instanceof IConfigurableObject) {
            final IConfigManager cm = ((IConfigurableObject)c).getConfigManager();
            for (final Settings e : cm.getSettings()) {
                if (e.name().equals(this.Name)) {
                    final Enum<?> def = cm.getSetting(e);
                    try {
                        cm.putSetting(e, (Enum<?>)Enum.valueOf(def.getClass(), this.Value));
                    }
                    catch (final IllegalArgumentException ex) {}
                    break;
                }
            }
        }
    }
}
