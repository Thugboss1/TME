// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import net.minecraft.nbt.NBTTagCompound;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.jvm.functions.Function1;
import net.ndrei.teslacorelib.localization.LocalizationKt;
import net.minecraft.util.EnumFacing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.EnumDyeColor;
import java.util.List;
import net.ndrei.teslacorelib.inventory.ColoredItemHandlerInfo;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.capabilities.inventory.SidedItemHandlerConfig;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ<\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J4\u0010\u0019\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J4\u0010\u001a\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016JJ\u0010\u001b\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J&\u0010\"\u001a\u0004\u0018\u00010\u001e2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J,\u0010#\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0016J\u000e\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0003R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'" }, d2 = { "Lnet/ndrei/teslacorelib/gui/SideConfigurator;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "width", "height", "sidedConfig", "Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;", "entity", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "(IIIILnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;)V", "lockPiece", "Lnet/ndrei/teslacorelib/gui/LockedInventoryTogglePiece;", "selectedInventory", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "drawForegroundLayer", "drawForegroundTopLayer", "drawSide", "sides", "", "Lnet/minecraft/util/EnumFacing;", "side", "column", "row", "getSide", "mouseClicked", "mouseButton", "setSelectedInventory", "index", "tesla-core-lib" })
public final class SideConfigurator extends BasicContainerGuiPiece
{
    private int selectedInventory;
    private LockedInventoryTogglePiece lockPiece;
    private final SidedItemHandlerConfig sidedConfig;
    private final SidedTileEntity entity;
    
    public final void setSelectedInventory(final int index) {
        this.selectedInventory = index;
        this.lockPiece = null;
        this.setVisibility(this.selectedInventory >= 0);
        final List colors = this.sidedConfig.getColoredInfo();
        final int size = colors.size();
        final int n = 0;
        final int selectedInventory = this.selectedInventory;
        if (n <= selectedInventory) {
            if (size > selectedInventory) {
                final EnumDyeColor color = colors.get(this.selectedInventory).getColor();
                if (this.entity.getInventoryLockState(color) != null) {
                    this.lockPiece = new LockedInventoryTogglePiece(this.getLeft() + 108 + 2, this.getTop() + 18 + 2, this.entity, color);
                }
            }
        }
    }
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final List colors = this.sidedConfig.getColoredInfo();
        if (this.selectedInventory < 0 || this.selectedInventory >= colors.size()) {
            return;
        }
        final EnumDyeColor color = colors.get(this.selectedInventory).getColor();
        final List sides = this.sidedConfig.getSidesForColor(color);
        container.bindDefaultTexture();
        this.drawSide(container, sides, EnumFacing.UP, 2, 0, mouseX, mouseY);
        this.drawSide(container, sides, EnumFacing.WEST, 1, 1, mouseX, mouseY);
        this.drawSide(container, sides, EnumFacing.SOUTH, 2, 1, mouseX, mouseY);
        this.drawSide(container, sides, EnumFacing.EAST, 3, 1, mouseX, mouseY);
        this.drawSide(container, sides, EnumFacing.DOWN, 2, 2, mouseX, mouseY);
        this.drawSide(container, sides, EnumFacing.NORTH, 3, 2, mouseX, mouseY);
        final LockedInventoryTogglePiece lockPiece = this.lockPiece;
        if (lockPiece != null) {
            lockPiece.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
        }
    }
    
    @Override
    public void drawForegroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        super.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
        final LockedInventoryTogglePiece lockPiece = this.lockPiece;
        if (lockPiece != null) {
            lockPiece.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
        }
    }
    
    @Override
    public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        super.drawForegroundTopLayer(container, guiX, guiY, mouseX, mouseY);
        final EnumFacing facing = this.getSide(container, mouseX, mouseY);
        if (facing != null) {
            String s2 = null;
            Intrinsics.checkExpressionValueIsNotNull((Object)s2, "when (facing) {\n        \u2026rmattedText\n            }");
            container.drawTooltip(CollectionsKt.listOf((Object)StringsKt.capitalize(switch (SideConfigurator$WhenMappings.$EnumSwitchMapping$0[facing.ordinal()]) {
                case 1 -> s2 = LocalizationKt.localizeModString$default("teslacorelib", "side config", "back", (Function1)null, 8, (Object)null).func_150254_d();
                case 2 -> s2 = LocalizationKt.localizeModString$default("teslacorelib", "side config", "front", (Function1)null, 8, (Object)null).func_150254_d();
                case 3 -> s2 = LocalizationKt.localizeModString$default("teslacorelib", "side config", "right", (Function1)null, 8, (Object)null).func_150254_d();
                case 4 -> s2 = LocalizationKt.localizeModString$default("teslacorelib", "side config", "left", (Function1)null, 8, (Object)null).func_150254_d();
                default -> {
                    final String s3 = "teslacorelib";
                    final String s4 = "side config";
                    final String string = facing.toString();
                    Intrinsics.checkExpressionValueIsNotNull((Object)string, "facing.toString()");
                    yield s2 = LocalizationKt.localizeModString$default(s3, s4, string, (Function1)null, 8, (Object)null).func_150254_d();
                }
            })), mouseX - guiX - (mouseX - guiX - this.getLeft()) % 18 + 9, mouseY - guiY - (mouseY - guiY - this.getTop()) % 18 + 9);
        }
        final LockedInventoryTogglePiece lockPiece = this.lockPiece;
        if (lockPiece != null) {
            lockPiece.drawForegroundTopLayer(container, guiX, guiY, mouseX, mouseY);
        }
    }
    
    @Override
    public void mouseClicked(@NotNull final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY, final int mouseButton) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (this.selectedInventory >= 0 && this.isInside(container, mouseX, mouseY)) {
            final EnumFacing facing = this.getSide(container, mouseX, mouseY);
            if (facing != null) {
                final EnumDyeColor color = this.sidedConfig.getColoredInfo().get(this.selectedInventory).getColor();
                this.sidedConfig.toggleSide(color, facing);
                final NBTTagCompound nbt = this.entity.setupSpecialNBTMessage("TOGGLE_SIDE");
                nbt.func_74768_a("color", color.func_176765_a());
                nbt.func_74768_a("side", facing.func_176745_a());
                TeslaCoreLib.INSTANCE.getNetwork().sendToServer((IMessage)new SimpleNBTMessage(this.entity, nbt));
            }
        }
        if (this.lockPiece != null) {
            final Companion companion = BasicContainerGuiPiece.Companion;
            final LockedInventoryTogglePiece lockPiece = this.lockPiece;
            if (lockPiece == null) {
                Intrinsics.throwNpe();
            }
            if (companion.isInside(container, lockPiece, mouseX, mouseY)) {
                final LockedInventoryTogglePiece lockPiece2 = this.lockPiece;
                if (lockPiece2 != null) {
                    lockPiece2.mouseClicked(container, mouseX, mouseY, mouseButton);
                }
            }
        }
    }
    
    private final EnumFacing getSide(final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY) {
        int localY = mouseY - container.getGuiTop() - this.getTop();
        final int row = localY / 18;
        EnumFacing facing = null;
        final int n = 2;
        final int n2 = 0;
        final int n3 = row;
        Label_0293: {
            if (n2 <= n3) {
                if (n >= n3) {
                    int localX = mouseX - container.getGuiLeft() - this.getLeft();
                    final int column = localX / 18;
                    final int n4 = 3;
                    final int n5 = 1;
                    final int n6 = column;
                    if (n5 <= n6) {
                        if (n4 >= n6) {
                            localX -= column * 18;
                            localY -= row * 18;
                            final int n7 = 15;
                            final int n8 = 2;
                            final int n9 = localX;
                            if (n8 <= n9) {
                                if (n7 >= n9) {
                                    final int n10 = 15;
                                    final int n11 = 2;
                                    final int n12 = localY;
                                    if (n11 <= n12) {
                                        if (n10 >= n12) {
                                            switch (row) {
                                                case 0: {
                                                    switch (column) {
                                                        case 2: {
                                                            facing = EnumFacing.UP;
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                }
                                                case 1: {
                                                    switch (column) {
                                                        case 1: {
                                                            facing = EnumFacing.WEST;
                                                            break;
                                                        }
                                                        case 2: {
                                                            facing = EnumFacing.SOUTH;
                                                            break;
                                                        }
                                                        case 3: {
                                                            facing = EnumFacing.EAST;
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    switch (column) {
                                                        case 2: {
                                                            facing = EnumFacing.DOWN;
                                                            break Label_0293;
                                                        }
                                                        case 3: {
                                                            facing = EnumFacing.NORTH;
                                                            break Label_0293;
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return facing;
    }
    
    private final void drawSide(final BasicTeslaGuiContainer<?> container, final List<? extends EnumFacing> sides, final EnumFacing side, final int column, final int row, final int mouseX, final int mouseY) {
        final int x = this.getLeft() + column * 18 + 2;
        final int y = this.getTop() + row * 18 + 2;
        container.drawTexturedRect(x, y, 110, 210, 14, 14);
        final int n = x + 14;
        final int n2 = x;
        final int n3 = mouseX - container.getGuiLeft();
        if (n2 <= n3) {
            if (n >= n3) {
                final int n4 = y + 14;
                final int n5 = y;
                final int n6 = mouseY - container.getGuiTop();
                if (n5 <= n6) {
                    if (n4 >= n6) {
                        container.drawFilledRect(container.getGuiLeft() + x + 1, container.getGuiTop() + y + 1, 12, 12, 1124073471);
                    }
                }
            }
        }
        container.drawTexturedRect(x, y, sides.contains(side) ? 182 : 146, 210, 14, 14);
    }
    
    public SideConfigurator(final int left, final int top, final int width, final int height, @NotNull final SidedItemHandlerConfig sidedConfig, @NotNull final SidedTileEntity entity) {
        Intrinsics.checkParameterIsNotNull((Object)sidedConfig, "sidedConfig");
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        super(left, top, width, height);
        this.sidedConfig = sidedConfig;
        this.entity = entity;
        this.setSelectedInventory(this.selectedInventory = -1);
    }
}
