// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import kotlin.jvm.functions.Function1;
import net.ndrei.teslacorelib.localization.LocalizationKt;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import net.ndrei.teslacorelib.inventory.ColoredItemHandlerInfo;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.capabilities.inventory.SidedItemHandlerConfig;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ<\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0017J4\u0010\u0017\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0017J4\u0010\u0018\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0017J,\u0010\u0019\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0017R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lnet/ndrei/teslacorelib/gui/SideConfigSelector;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "width", "height", "sidedConfig", "Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;", "configurator", "Lnet/ndrei/teslacorelib/gui/SideConfigurator;", "(IIIILnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;Lnet/ndrei/teslacorelib/gui/SideConfigurator;)V", "selectedInventory", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "drawForegroundLayer", "drawForegroundTopLayer", "mouseClicked", "mouseButton", "tesla-core-lib" })
public final class SideConfigSelector extends BasicContainerGuiPiece
{
    private int selectedInventory;
    private final SidedItemHandlerConfig sidedConfig;
    private final SideConfigurator configurator;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final List colors = CollectionsKt.take((Iterable)this.sidedConfig.getColoredInfo(), 8);
        if (!colors.isEmpty()) {
            container.bindDefaultTexture();
            int i = 0;
            final Iterable $receiver$iv = colors;
            for (final Object element$iv : $receiver$iv) {
                final ColoredItemHandlerInfo it = (ColoredItemHandlerInfo)element$iv;
                container.drawTexturedRect(this.getLeft() + 2 + i * 18, this.getTop() + 2, (i == this.selectedInventory) ? 128 : 110, 210, 14, 14);
                container.drawFilledRect(guiX + this.getLeft() + 4 + i * 18, guiY + this.getTop() + 4, 10, 10, (int)4278190080L + it.getColor().func_193350_e());
                i++;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawForegroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final List colors = this.sidedConfig.getColoredInfo();
        if (this.isInside(container, mouseX, mouseY)) {
            final int localY = mouseY - guiY - this.getTop();
            final int n = 14;
            final int n2 = 2;
            final int n3 = localY;
            if (n2 <= n3) {
                if (n >= n3) {
                    int localX = mouseX - guiX - this.getLeft();
                    final int index = localX / 18;
                    if (index != this.selectedInventory && index >= 0 && index < colors.size() && index < 8) {
                        localX -= index * 18;
                        final int n4 = 14;
                        final int n5 = 2;
                        final int n6 = localX;
                        if (n5 <= n6) {
                            if (n4 >= n6) {
                                final BoundingRectangle box = colors.get(index).getHighlight();
                                container.drawFilledRect(box.getLeft(), box.getTop(), box.getWidth(), box.getHeight(), 1107296256 + colors.get(index).getColor().func_193350_e(), (int)4278190080L + colors.get(index).getColor().func_193350_e());
                            }
                        }
                    }
                }
            }
        }
        if (this.selectedInventory >= 0 && this.selectedInventory < colors.size()) {
            final BoundingRectangle box2 = colors.get(this.selectedInventory).getHighlight();
            container.drawFilledRect(box2.getLeft(), box2.getTop(), box2.getWidth(), box2.getHeight(), 1107296256 + colors.get(this.selectedInventory).getColor().func_193350_e(), (int)4278190080L + colors.get(this.selectedInventory).getColor().func_193350_e());
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (this.isInside(container, mouseX, mouseY)) {
            final int localY = mouseY - guiY - this.getTop();
            final int n = 14;
            final int n2 = 2;
            final int n3 = localY;
            if (n2 <= n3) {
                if (n >= n3) {
                    int localX = mouseX - guiX - this.getLeft();
                    final int index = localX / 18;
                    final List colors = this.sidedConfig.getColoredInfo();
                    if (index >= 0 && index < colors.size() && index < 8) {
                        localX -= index * 18;
                        final int n4 = 14;
                        final int n5 = 2;
                        final int n6 = localX;
                        if (n5 <= n6) {
                            if (n4 >= n6) {
                                final String func_150254_d;
                                final String label = func_150254_d = LocalizationKt.localizeModString$default((BasicTeslaGuiContainer)container, "side config", colors.get(index).getName(), (Function1)null, 8, (Object)null).func_150254_d();
                                Intrinsics.checkExpressionValueIsNotNull((Object)func_150254_d, "label");
                                if (func_150254_d.length() > 0) {
                                    final ArrayList arrayList = Lists.newArrayList((Object[])new String[] { label });
                                    Intrinsics.checkExpressionValueIsNotNull((Object)arrayList, "Lists.newArrayList(label)");
                                    container.drawTooltip(arrayList, this.getLeft() + index * 18 + 9, this.getTop() + this.getHeight() / 2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void mouseClicked(@NotNull final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY, final int mouseButton) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final int oldIndex = this.selectedInventory;
        this.selectedInventory = -1;
        if (this.isInside(container, mouseX, mouseY)) {
            final int localY = mouseY - container.getGuiTop() - this.getTop();
            final int n = 14;
            final int n2 = 2;
            final int n3 = localY;
            if (n2 <= n3) {
                if (n >= n3) {
                    int localX = mouseX - container.getGuiLeft() - this.getLeft();
                    final int index = localX / 18;
                    final List colors = this.sidedConfig.getColoredInfo();
                    if (index != oldIndex && index >= 0 && index < colors.size() && index < 8) {
                        localX -= index * 18;
                        final int n4 = 14;
                        final int n5 = 2;
                        final int n6 = localX;
                        if (n5 <= n6) {
                            if (n4 >= n6) {
                                this.selectedInventory = index;
                            }
                        }
                    }
                }
            }
        }
        if (this.configurator != null) {
            this.configurator.setSelectedInventory(this.selectedInventory);
        }
        final BasicTeslaContainer slots = container.getTeslaContainer();
        if (slots != null) {
            if (this.selectedInventory >= 0) {
                slots.hidePlayerInventory();
            }
            else {
                slots.showPlayerInventory();
            }
        }
    }
    
    public SideConfigSelector(final int left, final int top, final int width, final int height, @NotNull final SidedItemHandlerConfig sidedConfig, @Nullable final SideConfigurator configurator) {
        Intrinsics.checkParameterIsNotNull((Object)sidedConfig, "sidedConfig");
        super(left, top, width, height);
        this.sidedConfig = sidedConfig;
        this.configurator = configurator;
        this.selectedInventory = -1;
    }
}
