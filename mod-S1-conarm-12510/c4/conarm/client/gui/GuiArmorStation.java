// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import javax.annotation.Nonnull;
import net.minecraft.client.gui.GuiButton;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.client.renderer.RenderHelper;
import slimeknights.tconstruct.library.client.Icons;
import net.minecraft.client.renderer.GlStateManager;
import c4.conarm.common.inventory.SlotArmorStationIn;
import c4.conarm.common.network.ArmorStationTextPacket;
import java.io.IOException;
import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import com.google.common.collect.Lists;
import slimeknights.tconstruct.library.tinkering.IToolStationDisplay;
import c4.conarm.lib.modifiers.IArmorModifyable;
import net.minecraft.inventory.Slot;
import org.lwjgl.util.Point;
import net.minecraft.item.Item;
import c4.conarm.lib.ArmoryRegistryClient;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import c4.conarm.common.network.ArmorStationSelectionPacket;
import c4.conarm.common.inventory.ContainerArmorStation;
import c4.conarm.lib.ArmoryRegistry;
import c4.conarm.lib.armor.ArmorCore;
import java.util.Set;
import java.util.Iterator;
import org.lwjgl.input.Keyboard;
import slimeknights.tconstruct.library.Util;
import slimeknights.mantle.client.gui.GuiModule;
import slimeknights.mantle.client.gui.GuiMultiModule;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.Minecraft;
import c4.conarm.common.ConfigHandler;
import slimeknights.tconstruct.tools.common.inventory.ContainerTinkerStation;
import c4.conarm.common.tileentities.TileArmorStation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import c4.conarm.lib.client.ArmorBuildGuiInfo;
import slimeknights.tconstruct.tools.common.client.module.GuiInfoPanel;
import net.minecraft.client.gui.GuiTextField;
import slimeknights.mantle.client.gui.GuiElementScalable;
import slimeknights.mantle.client.gui.GuiElement;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.tools.common.client.GuiTinkerStation;

@SideOnly(Side.CLIENT)
public class GuiArmorStation extends GuiTinkerStation
{
    private static final ResourceLocation BACKGROUND;
    private static final ResourceLocation ICONS;
    private static final GuiElement TextFieldActive;
    private static final GuiElement ItemCover;
    private static final GuiElement SlotBackground;
    private static final GuiElement SlotBorder;
    private static final GuiElement SlotSpaceTop;
    private static final GuiElement SlotSpaceBottom;
    private static final GuiElement PanelSpaceL;
    private static final GuiElement PanelSpaceR;
    private static final GuiElement BeamLeft;
    private static final GuiElement BeamRight;
    private static final GuiElementScalable BeamCenter;
    private static final int Table_slot_count = 6;
    protected GuiElement buttonDecorationTop;
    protected GuiElement buttonDecorationBot;
    protected GuiElement panelDecorationL;
    protected GuiElement panelDecorationR;
    protected GuiElement beamL;
    protected GuiElement beamR;
    protected GuiElementScalable beamC;
    protected GuiButtonsArmorStation buttons;
    protected int activeSlots;
    public GuiTextField textField;
    protected GuiInfoPanel armorInfo;
    protected GuiInfoPanel traitInfo;
    protected GuiPreviewPanel armorPreview;
    public ArmorBuildGuiInfo currentInfo;
    
    public GuiArmorStation(final InventoryPlayer playerInv, final World world, final BlockPos pos, final TileArmorStation tile) {
        super(world, pos, (ContainerTinkerStation)tile.createContainer(playerInv, world, pos));
        this.buttonDecorationTop = GuiArmorStation.SlotSpaceTop;
        this.buttonDecorationBot = GuiArmorStation.SlotSpaceBottom;
        this.panelDecorationL = GuiArmorStation.PanelSpaceL;
        this.panelDecorationR = GuiArmorStation.PanelSpaceR;
        this.beamL = new GuiElement(0, 0, 0, 0);
        this.beamR = new GuiElement(0, 0, 0, 0);
        this.beamC = new GuiElementScalable(0, 0, 0, 0);
        this.currentInfo = GuiButtonArmorRepair.info;
        if (!ConfigHandler.compactView) {
            this.addModule((GuiModule)(this.armorPreview = new GuiPreviewPanel((GuiMultiModule)this, this.field_147002_h, 106, this.field_147000_g - 16, new PreviewPlayer(world, (AbstractClientPlayer)Minecraft.func_71410_x().field_71439_g))));
            this.armorPreview.yOffset = 5;
            this.armorPreview.setCaption(Util.translate("gui.armorstation.preview", new Object[0]));
            this.armorPreview.setText(new String[0]);
        }
        this.addModule((GuiModule)(this.buttons = new GuiButtonsArmorStation(this, this.field_147002_h, (this.armorPreview != null) ? 5 : 1)));
        this.addModule((GuiModule)(this.armorInfo = new GuiInfoPanel((GuiMultiModule)this, this.field_147002_h)));
        this.addModule((GuiModule)(this.traitInfo = new GuiInfoPanel((GuiMultiModule)this, this.field_147002_h)));
        this.armorInfo.yOffset = 5;
        this.traitInfo.yOffset = this.armorInfo.getYSize() + 9;
        this.field_147000_g = 174;
        this.wood();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        Keyboard.enableRepeatEvents(true);
        this.field_147009_r += 4;
        this.cornerY += 4;
        (this.textField = new GuiTextField(0, this.field_146289_q, this.cornerX + 80, this.cornerY + 7, 82, 12)).func_146185_a(false);
        this.textField.func_146203_f(40);
        this.buttons.xOffset = -2;
        this.buttons.yOffset = this.beamC.h + this.buttonDecorationTop.h;
        this.armorInfo.xOffset = 2;
        this.armorInfo.yOffset = this.beamC.h + this.panelDecorationL.h;
        this.traitInfo.xOffset = this.armorInfo.xOffset;
        this.traitInfo.yOffset = this.armorInfo.yOffset + this.armorInfo.getYSize() + 4;
        if (this.armorPreview != null) {
            this.armorPreview.yOffset = this.beamC.h + this.buttonDecorationTop.h * 3 + this.buttons.getYSize();
            this.armorPreview.xOffset = -284;
        }
        for (final GuiModule guiModule : this.modules) {
            final GuiModule module = guiModule;
            guiModule.field_147009_r += 4;
        }
        this.updateGUI();
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        Keyboard.enableRepeatEvents(false);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (this.armorPreview != null) {
            this.armorPreview.oldMouseX = (float)mouseX;
            this.armorPreview.oldMouseY = (float)mouseY;
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public Set<ArmorCore> getBuildableItems() {
        return ArmoryRegistry.getArmorCrafting();
    }
    
    public void onArmorSelection(final ArmorBuildGuiInfo info) {
        this.activeSlots = Math.min(info.positions.size(), 6);
        this.currentInfo = info;
        ArmorCore armor = null;
        if (info.armor.func_77973_b() instanceof ArmorCore) {
            armor = (ArmorCore)info.armor.func_77973_b();
        }
        ((ContainerArmorStation)this.field_147002_h).setArmorSelection(armor, this.activeSlots);
        TinkerNetwork.sendToServer((AbstractPacket)new ArmorStationSelectionPacket(armor, this.activeSlots));
        this.updateGUI();
    }
    
    public void onArmorSelectionPacket(final ArmorStationSelectionPacket packet) {
        ArmorBuildGuiInfo info = ArmoryRegistryClient.getArmorBuildInfoForArmor((Item)packet.armor);
        if (info == null) {
            info = GuiButtonArmorRepair.info;
        }
        this.activeSlots = packet.activeSlots;
        this.currentInfo = info;
        this.buttons.setSelectedButtonByArmor(this.currentInfo.armor);
        this.updateGUI();
    }
    
    public void updateGUI() {
        int i;
        for (i = 0; i < this.activeSlots; ++i) {
            final Point point = this.currentInfo.positions.get(i);
            final Slot slot = this.field_147002_h.func_75139_a(i);
            slot.field_75223_e = point.getX();
            slot.field_75221_f = point.getY();
        }
        int stillFilled = 0;
        while (i < 6) {
            final Slot slot = this.field_147002_h.func_75139_a(i);
            if (slot.func_75216_d()) {
                slot.field_75223_e = 87 + 20 * stillFilled;
                slot.field_75221_f = 62;
                ++stillFilled;
            }
            else {
                slot.field_75223_e = 0;
                slot.field_75221_f = 0;
            }
            ++i;
        }
        this.updateDisplay();
    }
    
    public void updateDisplay() {
        final ContainerArmorStation container = (ContainerArmorStation)this.field_147002_h;
        ItemStack armorStack = container.getResult();
        if (armorStack.func_190926_b()) {
            armorStack = this.field_147002_h.func_75139_a(0).func_75211_c();
        }
        if (armorStack.func_77973_b() instanceof IArmorModifyable) {
            if (armorStack.func_77973_b() instanceof IToolStationDisplay) {
                final IToolStationDisplay armor = (IToolStationDisplay)armorStack.func_77973_b();
                this.armorInfo.setCaption(armor.getLocalizedName());
                this.armorInfo.setText(armor.getInformation(armorStack));
            }
            else {
                this.armorInfo.setCaption(armorStack.func_82833_r());
                this.armorInfo.setText(new String[0]);
            }
            if (this.armorPreview != null) {
                this.armorPreview.givePreviewStack(armorStack);
            }
            this.traitInfo.setCaption(Util.translate("gui.toolstation.traits", new Object[0]));
            final List<String> mods = Lists.newLinkedList();
            final List<String> tips = Lists.newLinkedList();
            final NBTTagList tagList = TagUtil.getModifiersTagList(armorStack);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                final NBTTagCompound tag = tagList.func_150305_b(i);
                final ModifierNBT data = ModifierNBT.readTag(tag);
                IModifier modifier = ArmoryRegistry.getArmorModifier(data.identifier);
                if (modifier == null) {
                    modifier = TinkerRegistry.getModifier(data.identifier);
                }
                if (modifier != null) {
                    if (!modifier.isHidden()) {
                        mods.add(data.getColorString() + modifier.getTooltip(tag, true));
                        tips.add(data.getColorString() + modifier.getLocalizedDesc());
                    }
                }
            }
            if (mods.isEmpty()) {
                mods.add(Util.translate("gui.toolstation.noTraits", new Object[0]));
            }
            this.traitInfo.setText((List)mods, (List)tips);
        }
        else if (this.currentInfo.armor.func_190926_b()) {
            if (this.armorPreview != null) {
                this.armorPreview.resetPreview();
            }
            this.armorInfo.setCaption(Util.translate("gui.toolstation.repair", new Object[0]));
            this.armorInfo.setText(new String[0]);
            this.traitInfo.setCaption((String)null);
            final String c = TextFormatting.DARK_GRAY.toString();
            final String[] art = { c + "", c + "", c + "       .", c + "     /( _________", c + "     |  >:=========`", c + "     )(  ", c + "     \"\"" };
            this.traitInfo.setText(art);
        }
        else {
            final ArmorCore armor2 = (ArmorCore)this.currentInfo.armor.func_77973_b();
            this.armorInfo.setCaption(armor2.getLocalizedToolName());
            this.armorInfo.setText(new String[] { armor2.getLocalizedDescription() });
            final List<String> text = Lists.newLinkedList();
            final List<PartMaterialType> pms = armor2.getRequiredComponents();
            for (int i = 0; i < pms.size(); ++i) {
                final PartMaterialType pmt = pms.get(i);
                final StringBuilder sb = new StringBuilder();
                final ItemStack slotStack = container.func_75139_a(i).func_75211_c();
                if (!pmt.isValid(slotStack)) {
                    sb.append(TextFormatting.RED);
                    if (slotStack.func_77973_b() instanceof IToolPart && pmt.isValidItem((IToolPart)slotStack.func_77973_b())) {
                        this.warning(Util.translate("gui.error.wrong_material_part", new Object[0]));
                    }
                }
                sb.append(" * ");
                for (final IToolPart part : pmt.getPossibleParts()) {
                    if (part instanceof Item) {
                        sb.append(((Item)part).func_77653_i(new ItemStack((Item)part)));
                        sb.append("/");
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
                text.add(sb.toString());
            }
            this.traitInfo.setCaption(Util.translate("gui.toolstation.components", new Object[0]));
            this.traitInfo.setText((String[])text.toArray(new String[text.size()]));
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.textField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (!this.textField.func_146206_l()) {
            super.func_73869_a(typedChar, keyCode);
        }
        else {
            if (keyCode == 1) {
                this.field_146297_k.field_71439_g.func_71053_j();
            }
            this.textField.func_146201_a(typedChar, keyCode);
            TinkerNetwork.sendToServer((AbstractPacket)new ArmorStationTextPacket(this.textField.func_146179_b()));
            ((ContainerArmorStation)this.container).setArmorName(this.textField.func_146179_b());
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.textField.func_146178_a();
    }
    
    public void func_146977_a(final Slot slotIn) {
        if (slotIn instanceof SlotArmorStationIn && ((SlotArmorStationIn)slotIn).isDormant() && !slotIn.func_75216_d()) {
            return;
        }
        super.func_146977_a(slotIn);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.drawBackground(GuiArmorStation.BACKGROUND);
        if (this.textField.func_146206_l()) {
            GuiArmorStation.TextFieldActive.draw(this.cornerX + 78, this.cornerY + 6);
        }
        this.textField.func_146194_f();
        int x = 0;
        int y = 0;
        final float scale = 3.7f;
        final float xOff = 10.0f;
        final float yOff = 22.0f;
        GlStateManager.func_179109_b(10.0f, 22.0f, 0.0f);
        GlStateManager.func_179152_a(3.7f, 3.7f, 1.0f);
        final int logoX = (int)(this.cornerX / 3.7f);
        final int logoY = (int)(this.cornerY / 3.7f);
        if (this.currentInfo != null) {
            if (!this.currentInfo.armor.func_190926_b()) {
                this.field_146296_j.func_175042_a(this.currentInfo.armor, logoX, logoY);
            }
            else if (this.currentInfo == GuiButtonArmorRepair.info) {
                this.field_146297_k.func_110434_K().func_110577_a(Icons.ICON);
                Icons.ICON_Anvil.draw(logoX, logoY);
            }
        }
        GlStateManager.func_179152_a(0.27027026f, 0.27027026f, 1.0f);
        GlStateManager.func_179109_b(-10.0f, -22.0f, 0.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiArmorStation.BACKGROUND);
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.82f);
        GuiArmorStation.ItemCover.draw(this.cornerX + 7, this.cornerY + 18);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.28f);
        for (int i = 0; i < this.activeSlots; ++i) {
            final Slot slot = this.field_147002_h.func_75139_a(i);
            GuiArmorStation.SlotBackground.draw(x + this.cornerX + slot.field_75223_e - 1, y + this.cornerY + slot.field_75221_f - 1);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; i < 6; ++i) {
            final Slot slot = this.field_147002_h.func_75139_a(i);
            if (slot instanceof SlotArmorStationIn && (!((SlotArmorStationIn)slot).isDormant() || slot.func_75216_d())) {
                GuiArmorStation.SlotBorder.draw(x + this.cornerX + slot.field_75223_e - 1, y + this.cornerY + slot.field_75221_f - 1);
            }
        }
        this.field_146297_k.func_110434_K().func_110577_a(Icons.ICON);
        if (this.currentInfo == GuiButtonArmorRepair.info) {
            this.drawRepairSlotIcons();
        }
        else if (this.currentInfo.armor.func_77973_b() instanceof TinkersArmor) {
            for (int i = 0; i < this.activeSlots; ++i) {
                final Slot slot = this.field_147002_h.func_75139_a(i);
                if (slot instanceof SlotArmorStationIn) {
                    final ItemStack stack = ((SlotArmorStationIn)slot).icon;
                    if (stack != null) {
                        this.field_146296_j.func_175042_a(stack, x + this.cornerX + slot.field_75223_e, y + this.cornerY + slot.field_75221_f);
                    }
                }
            }
        }
        this.field_146297_k.func_110434_K().func_110577_a(GuiArmorStation.BACKGROUND);
        x = this.buttons.getGuiLeft() - this.beamL.w;
        y = this.cornerY;
        x += this.beamL.draw(x, y);
        x += this.beamC.drawScaledX(x, y, this.buttons.getXSize());
        this.beamR.draw(x, y);
        x = this.armorInfo.getGuiLeft() - this.beamL.w;
        x += this.beamL.draw(x, y);
        x += this.beamC.drawScaledX(x, y, this.armorInfo.getXSize());
        this.beamR.draw(x, y);
        for (final Object o : this.field_146292_n) {
            final GuiButton button = (GuiButton)o;
            if (this.armorPreview == null && this.field_146292_n.get(this.field_146292_n.size() - 1) == button) {
                continue;
            }
            this.buttonDecorationTop.draw(button.field_146128_h, button.field_146129_i - this.buttonDecorationTop.h);
            this.buttonDecorationBot.draw(button.field_146128_h, button.field_146129_i + button.field_146121_g);
            this.buttonDecorationTop.draw(button.field_146128_h, button.field_146129_i + button.field_146121_g + this.buttonDecorationTop.h);
        }
        this.panelDecorationL.draw(this.armorInfo.getGuiLeft() + 5, this.armorInfo.getGuiTop() - this.panelDecorationL.h);
        this.panelDecorationR.draw(this.armorInfo.guiRight() - 5 - this.panelDecorationR.w, this.armorInfo.getGuiTop() - this.panelDecorationR.h);
        this.panelDecorationL.draw(this.traitInfo.getGuiLeft() + 5, this.traitInfo.getGuiTop() - this.panelDecorationL.h);
        this.panelDecorationR.draw(this.traitInfo.guiRight() - 5 - this.panelDecorationR.w, this.traitInfo.getGuiTop() - this.panelDecorationR.h);
        GlStateManager.func_179126_j();
        super.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    protected void drawRepairSlotIcons() {
        for (int i = 0; i < this.activeSlots; ++i) {
            this.drawRepairSlotIcon(i);
        }
    }
    
    protected void drawRepairSlotIcon(final int i) {
        GuiElement icon = null;
        final Slot slot = this.field_147002_h.func_75139_a(i);
        if (slot.func_75216_d()) {
            return;
        }
        if (i == 0) {
            icon = Icons.ICON_Pickaxe;
        }
        else if (i == 1) {
            icon = Icons.ICON_Dust;
        }
        else if (i == 2) {
            icon = Icons.ICON_Lapis;
        }
        else if (i == 3) {
            icon = Icons.ICON_Ingot;
        }
        else if (i == 4) {
            icon = Icons.ICON_Gem;
        }
        else if (i == 5) {
            icon = Icons.ICON_Quartz;
        }
        if (icon != null) {
            this.drawIconEmpty(slot, icon);
        }
    }
    
    protected void drawIcon(final Slot slot, final GuiElement element) {
        this.field_146297_k.func_110434_K().func_110577_a(GuiArmorStation.ICONS);
        element.draw(slot.field_75223_e + this.cornerX - 1, slot.field_75221_f + this.cornerY - 1);
    }
    
    protected void metal() {
        this.armorInfo.metal();
        this.traitInfo.metal();
        if (this.armorPreview != null) {
            this.armorPreview.metal();
        }
        this.buttonDecorationTop = GuiArmorStation.SlotSpaceTop.shift(GuiArmorStation.SlotSpaceTop.w * 2, 0);
        this.buttonDecorationBot = GuiArmorStation.SlotSpaceBottom.shift(GuiArmorStation.SlotSpaceBottom.w * 2, 0);
        this.panelDecorationL = GuiArmorStation.PanelSpaceL.shift(36, 0);
        this.panelDecorationR = GuiArmorStation.PanelSpaceR.shift(36, 0);
        this.buttons.metal();
        this.beamL = GuiArmorStation.BeamLeft.shift(0, GuiArmorStation.BeamLeft.h);
        this.beamR = GuiArmorStation.BeamRight.shift(0, GuiArmorStation.BeamRight.h);
        this.beamC = GuiArmorStation.BeamCenter.shift(0, GuiArmorStation.BeamCenter.h);
    }
    
    protected void wood() {
        this.armorInfo.wood();
        this.traitInfo.wood();
        if (this.armorPreview != null) {
            this.armorPreview.wood();
        }
        this.buttonDecorationTop = GuiArmorStation.SlotSpaceTop.shift(GuiArmorStation.SlotSpaceTop.w, 0);
        this.buttonDecorationBot = GuiArmorStation.SlotSpaceBottom.shift(GuiArmorStation.SlotSpaceBottom.w, 0);
        this.panelDecorationL = GuiArmorStation.PanelSpaceL.shift(18, 0);
        this.panelDecorationR = GuiArmorStation.PanelSpaceR.shift(18, 0);
        this.buttons.wood();
        this.beamL = GuiArmorStation.BeamLeft;
        this.beamR = GuiArmorStation.BeamRight;
        this.beamC = GuiArmorStation.BeamCenter;
    }
    
    public void error(final String message) {
        this.armorInfo.setCaption(Util.translate("gui.error", new Object[0]));
        this.armorInfo.setText(new String[] { message });
        this.traitInfo.setCaption((String)null);
        this.traitInfo.setText(new String[0]);
    }
    
    public void warning(final String message) {
        this.armorInfo.setCaption(Util.translate("gui.warning", new Object[0]));
        this.armorInfo.setText(new String[] { message });
        this.traitInfo.setCaption((String)null);
        this.traitInfo.setText(new String[0]);
    }
    
    static {
        BACKGROUND = new ResourceLocation("conarm", "textures/gui/armorforge.png");
        ICONS = new ResourceLocation("conarm", "textures/gui/icons.png");
        TextFieldActive = new GuiElement(0, 210, 92, 12, 256, 256);
        ItemCover = new GuiElement(176, 18, 80, 64);
        SlotBackground = new GuiElement(176, 0, 18, 18);
        SlotBorder = new GuiElement(194, 0, 18, 18);
        SlotSpaceTop = new GuiElement(0, 176, 18, 2);
        SlotSpaceBottom = new GuiElement(0, 174, 18, 2);
        PanelSpaceL = new GuiElement(0, 174, 5, 4);
        PanelSpaceR = new GuiElement(9, 174, 9, 4);
        BeamLeft = new GuiElement(0, 180, 2, 7);
        BeamRight = new GuiElement(131, 180, 2, 7);
        BeamCenter = new GuiElementScalable(2, 180, 129, 7);
    }
    
    @SideOnly(Side.CLIENT)
    static class AppearanceButton extends GuiButton
    {
        private final boolean forward;
        
        public AppearanceButton(final int buttonID, final int x, final int y, final boolean forward) {
            super(buttonID, x, y, 12, 19, "");
            this.forward = forward;
        }
        
        public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            if (this.field_146125_m) {
                mc.func_110434_K().func_110577_a(GuiArmorStation.BACKGROUND);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                final boolean flag = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
                int i = 82;
                int j = 176;
                if (!this.field_146124_l) {
                    j += this.field_146120_f * 2;
                }
                else if (flag) {
                    j += this.field_146120_f;
                }
                if (!this.forward) {
                    i += this.field_146121_g;
                }
                this.func_73729_b(this.field_146128_h, this.field_146129_i, j, i, this.field_146120_f, this.field_146121_g);
            }
        }
    }
}
