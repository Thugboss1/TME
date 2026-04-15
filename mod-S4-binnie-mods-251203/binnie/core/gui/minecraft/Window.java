// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft;

import binnie.core.resource.ResourceType;
import binnie.core.Binnie;
import binnie.core.resource.BinnieResource;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.minecraft.control.ControlPowerSystem;
import binnie.core.machines.power.PowerSystem;
import binnie.core.gui.minecraft.control.ControlUser;
import binnie.core.network.packet.MessageBase;
import binnie.core.network.packet.MessageCraftGUI;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.mojang.authlib.GameProfile;
import java.util.List;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.BinnieCore;
import com.google.common.base.Preconditions;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.machines.Machine;
import binnie.core.machines.inventory.IInventoryMachine;
import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.ITooltipHelp;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Deque;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.gui.ITooltip;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.gui.events.EventWidget;
import binnie.core.gui.minecraft.control.ControlInfo;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlHelp;
import binnie.core.gui.resource.stylesheet.IStyleSheet;
import binnie.core.gui.resource.stylesheet.StyleSheetManager;
import binnie.core.gui.CraftGUI;
import java.util.ArrayList;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.gui.minecraft.control.EnumHighlighting;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.gui.controls.ControlText;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import binnie.core.machines.network.INetwork;
import binnie.core.gui.TopLevelWidget;

public abstract class Window extends TopLevelWidget implements INetwork.ReceiveGuiNBT
{
    private final Side side;
    protected int titleButtonLeft;
    protected int titleButtonRight;
    @Nullable
    private GuiCraftGUI gui;
    private final ContainerCraftGUI container;
    private final WindowInventory windowInventory;
    @Nullable
    private ControlText title;
    @Nullable
    private StandardTexture bgText1;
    @Nullable
    private StandardTexture bgText2;
    private boolean hasBeenInitialised;
    private final EntityPlayer player;
    @Nullable
    private final IInventory entityInventory;
    
    public Window(final int width, final int height, final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        this.titleButtonLeft = 8;
        this.titleButtonRight = 8;
        this.bgText1 = null;
        this.bgText2 = null;
        this.hasBeenInitialised = false;
        this.side = side;
        this.player = player;
        this.entityInventory = inventory;
        this.container = new ContainerCraftGUI(this);
        this.windowInventory = new WindowInventory(this);
        if (side == Side.CLIENT) {
            this.setSize(new Point(width, height));
            this.gui = new GuiCraftGUI(this);
            for (final EnumHighlighting h : EnumHighlighting.values()) {
                ControlSlot.highlighting.put(h, new ArrayList<Integer>());
            }
            CraftGUI.RENDER.setStyleSheet(StyleSheetManager.getDefaultSheet());
            this.titleButtonLeft = -14;
            if (this.showHelpButton()) {
                new ControlHelp(this, this.titleButtonLeft += 22, 8);
            }
            final String showInfoButton = this.showInfoButton();
            if (showInfoButton != null) {
                new ControlInfo(this, this.titleButtonLeft += 22, 8, showInfoButton);
            }
            this.addSelfEventHandler(EventWidget.ChangeSize.class, event -> {
                if (this.isClient()) {
                    this.getGui().resize(this.getSize());
                    if (this.title != null) {
                        this.title.setSize(new Point(this.getWidth(), this.title.getHeight()));
                    }
                }
            });
        }
    }
    
    public static <T extends Window> T get(final IWidget widget) {
        return (T)widget.getTopParent();
    }
    
    @SideOnly(Side.CLIENT)
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final Deque<IWidget> queue = this.calculateMousedOverWidgets();
        while (!queue.isEmpty()) {
            final IWidget widget = queue.removeFirst();
            if (widget.isEnabled() && widget.isVisible() && widget.calculateIsMouseOver()) {
                if (widget instanceof ITooltip) {
                    ((ITooltip)widget).getTooltip(tooltip, tooltipFlag);
                    if (tooltip.exists()) {
                        return;
                    }
                }
                if (widget.hasAttribute(Attribute.BLOCK_TOOLTIP)) {
                    return;
                }
                continue;
            }
        }
    }
    
    public boolean getHelpTooltip(final MinecraftTooltip tooltip, final ITooltipFlag tooltipFlag) {
        final Deque<IWidget> queue = this.calculateMousedOverWidgets();
        while (!queue.isEmpty()) {
            final IWidget widget = queue.removeFirst();
            if (widget.isEnabled() && widget.isVisible() && widget.calculateIsMouseOver()) {
                if (widget instanceof ITooltipHelp) {
                    ((ITooltipHelp)widget).getHelpTooltip(tooltip, tooltipFlag);
                    if (tooltip.exists()) {
                        return true;
                    }
                }
                if (widget.hasAttribute(Attribute.BLOCK_TOOLTIP)) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    protected abstract String getModId();
    
    protected abstract String getBackgroundTextureName();
    
    public IBinnieTexture getBackgroundTextureFile(final int i) {
        return new BackgroundTexture(this, i);
    }
    
    public boolean showHelpButton() {
        return Machine.getInterface(IInventoryMachine.class, this.getInventory()) != null;
    }
    
    @Nullable
    public String showInfoButton() {
        final IMachineInformation machineInformation = Machine.getInterface(IMachineInformation.class, this.getInventory());
        if (machineInformation != null) {
            return machineInformation.getInformation();
        }
        return null;
    }
    
    public void setTitle(final String title) {
        (this.title = new ControlTextCentered(this, 12, title)).setColor(4210752);
    }
    
    @SideOnly(Side.CLIENT)
    public final GuiCraftGUI getGui() {
        Preconditions.checkState(this.gui != null, (Object)"tried to get gui on server-side, should not be possible");
        return this.gui;
    }
    
    public final ContainerCraftGUI getContainer() {
        return this.container;
    }
    
    public final WindowInventory getWindowInventory() {
        return this.windowInventory;
    }
    
    @SideOnly(Side.CLIENT)
    public final void initGui() {
        if (this.hasBeenInitialised) {
            return;
        }
        this.bgText1 = new StandardTexture(0, 0, 256, 256, this.getBackgroundTextureFile(1));
        if (this.getSize().xPos() > 256) {
            this.bgText2 = new StandardTexture(0, 0, 256, 256, this.getBackgroundTextureFile(2));
        }
        if (!BinnieCore.getBinnieProxy().checkTexture(this.bgText1.getTexture())) {
            this.bgText1 = null;
            this.bgText2 = null;
        }
        this.initialiseClient();
        this.hasBeenInitialised = true;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void initialiseClient();
    
    public void initialiseServer() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.setColour(16777215);
        if (this.getBackground1() != null) {
            CraftGUI.RENDER.texture(this.getBackground1(), Point.ZERO);
        }
        if (this.getBackground2() != null) {
            CraftGUI.RENDER.texture(this.getBackground2(), new Point(256, 0));
        }
        RenderUtil.setColour(this.getColor());
        CraftGUI.RENDER.texture(CraftGUITexture.WINDOW, this.getArea());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        ControlSlot.highlighting.get(EnumHighlighting.HELP).clear();
        ControlSlot.shiftClickActive = false;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public GameProfile getUsername() {
        return this.getPlayer().func_146103_bH();
    }
    
    public ItemStack getHeldItemStack() {
        return this.player.field_71071_by.func_70445_o();
    }
    
    @Nullable
    public IInventory getInventory() {
        return this.entityInventory;
    }
    
    public void onClose() {
    }
    
    public boolean isServer() {
        return !this.isClient();
    }
    
    public boolean isClient() {
        return this.side == Side.CLIENT;
    }
    
    public World getWorld() {
        return this.getPlayer().field_70170_p;
    }
    
    public void sendClientAction(final String name, final NBTTagCompound action) {
        action.func_74778_a("type", name);
        final MessageCraftGUI packet = new MessageCraftGUI(action);
        BinnieCore.getBinnieProxy().sendToServer(packet);
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
    }
    
    @Override
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("username")) {
            final int w = this.getWidth();
            final int titleButtonRight = this.titleButtonRight + 16;
            this.titleButtonRight = titleButtonRight;
            final ControlUser controlUser = new ControlUser(this, w - titleButtonRight, 8, nbt.func_74779_i("username"));
            this.titleButtonRight += 6;
        }
        if (name.equals("power-system")) {
            final int w2 = this.getWidth();
            final int titleButtonRight2 = this.titleButtonRight + 16;
            this.titleButtonRight = titleButtonRight2;
            final ControlPowerSystem controlPowerSystem = new ControlPowerSystem(this, w2 - titleButtonRight2, 8, PowerSystem.get(nbt.func_74771_c("system")));
            this.titleButtonRight += 6;
        }
    }
    
    public void onWindowInventoryChanged() {
    }
    
    @Nullable
    public Texture getBackground1() {
        return this.bgText1;
    }
    
    @Nullable
    public Texture getBackground2() {
        return this.bgText2;
    }
    
    private static class BackgroundTexture implements IBinnieTexture
    {
        private final int i;
        private final Window window;
        
        public BackgroundTexture(final Window window, final int i) {
            this.i = i;
            this.window = window;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public BinnieResource getTexture() {
            return Binnie.RESOURCE.getPNG(this.window.getModId(), ResourceType.GUI, this.window.getBackgroundTextureName() + ((this.i == 1) ? "" : Integer.valueOf(this.i)));
        }
    }
}
