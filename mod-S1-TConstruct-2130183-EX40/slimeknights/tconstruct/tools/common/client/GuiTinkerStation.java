// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client;

import slimeknights.tconstruct.library.Util;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import slimeknights.tconstruct.tools.common.network.TinkerStationTabPacket;
import slimeknights.mantle.common.IInventoryGui;
import slimeknights.tconstruct.tools.common.block.ITinkerStationBlock;
import slimeknights.tconstruct.library.client.Icons;
import slimeknights.mantle.client.gui.GuiElement;
import net.minecraft.inventory.Slot;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import org.apache.commons.lang3.tuple.Pair;
import slimeknights.mantle.client.gui.GuiModule;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.inventory.ContainerTinkerStation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import slimeknights.tconstruct.tools.common.client.module.GuiTinkerTabs;
import slimeknights.mantle.inventory.ContainerMultiModule;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.client.gui.GuiMultiModule;

@SideOnly(Side.CLIENT)
public class GuiTinkerStation extends GuiMultiModule
{
    public static final ResourceLocation BLANK_BACK;
    protected final ContainerMultiModule<?> container;
    protected GuiTinkerTabs tinkerTabs;
    private final World world;
    
    public GuiTinkerStation(final World world, final BlockPos pos, final ContainerTinkerStation<?> container) {
        super((ContainerMultiModule)container);
        this.world = world;
        this.container = container;
        this.addModule((GuiModule)(this.tinkerTabs = new GuiTinkerTabs(this, (Container)container)));
        if (container.hasCraftingStation) {
            for (final Pair<BlockPos, IBlockState> pair : container.tinkerStationBlocks) {
                final IBlockState state = (IBlockState)pair.getRight();
                final BlockPos blockPos = (BlockPos)pair.getLeft();
                final ItemStack stack = state.func_177230_c().getDrops((IBlockAccess)world, blockPos, state, 0).get(0);
                this.tinkerTabs.addTab(stack, blockPos);
            }
        }
        for (int i = 0; i < this.tinkerTabs.tabData.size(); ++i) {
            if (this.tinkerTabs.tabData.get(i).equals((Object)pos)) {
                this.tinkerTabs.tabs.selected = i;
            }
        }
    }
    
    protected void drawIcon(final Slot slot, final GuiElement element) {
        this.field_146297_k.func_110434_K().func_110577_a(Icons.ICON);
        element.draw(slot.field_75223_e + this.cornerX - 1, slot.field_75221_f + this.cornerY - 1);
    }
    
    protected void drawIconEmpty(final Slot slot, final GuiElement element) {
        if (slot.func_75216_d()) {
            return;
        }
        this.drawIcon(slot, element);
    }
    
    public void onTabSelection(final int selection) {
        if (selection < 0 || selection > this.tinkerTabs.tabData.size()) {
            return;
        }
        final BlockPos pos = this.tinkerTabs.tabData.get(selection);
        final IBlockState state = this.world.func_180495_p(pos);
        if (state.func_177230_c() instanceof ITinkerStationBlock) {
            final TileEntity te = this.world.func_175625_s(pos);
            if (te instanceof IInventoryGui) {
                TinkerNetwork.sendToServer((AbstractPacket)new TinkerStationTabPacket(pos));
            }
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
    }
    
    public void error(final String message) {
    }
    
    public void warning(final String message) {
    }
    
    public void updateDisplay() {
    }
    
    static {
        BLANK_BACK = Util.getResource("textures/gui/blank.png");
    }
}
