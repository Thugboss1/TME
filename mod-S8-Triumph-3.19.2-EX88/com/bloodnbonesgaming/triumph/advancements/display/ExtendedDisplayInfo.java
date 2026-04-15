// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.display;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.network.PacketBuffer;
import com.bloodnbonesgaming.triumph.config.ConfigurationManager;
import net.minecraft.advancements.FrameType;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import betteradvancements.api.IBetterDisplayInfo;
import net.minecraft.advancements.DisplayInfo;

public class ExtendedDisplayInfo extends DisplayInfo implements IBetterDisplayInfo
{
    private final ResourceLocation advancement;
    private final int uncompletedIconColor;
    private final int completedIconColor;
    private final int uncompletedTitleColor;
    private final int completedTitleColor;
    private final Integer posX;
    private final Integer posY;
    private final Boolean drawDirectLines;
    private final int completedLineColor;
    private final int uncompletedLineColor;
    private final Boolean hideLines;
    private final List<ResourceLocation> extraConnections;
    private final List<VisibilityOption> visibilityOptions;
    
    public ExtendedDisplayInfo(final ResourceLocation advancement, final ItemStack icon, final ITextComponent title, final ITextComponent description, final ResourceLocation background, final FrameType frame, final boolean showToast, final boolean announceToChat, final boolean hidden, final int uncompletedIconColor, final int completedIconColor, final int uncompletedTitleColor, final int completedTitleColor, final Integer posX, final Integer posY, final Boolean drawDirectLines, final int uncompletedLineColor, final int completedLineColor, final Boolean hideLines, final List<ResourceLocation> extraConnections, final List<VisibilityOption> visibilityOptions) {
        super(icon, title, description, background, frame, showToast, announceToChat, hidden);
        this.advancement = advancement;
        this.uncompletedIconColor = uncompletedIconColor;
        this.completedIconColor = completedIconColor;
        this.uncompletedTitleColor = uncompletedTitleColor;
        this.completedTitleColor = completedTitleColor;
        this.posX = posX;
        this.posY = posY;
        this.drawDirectLines = drawDirectLines;
        this.uncompletedLineColor = uncompletedLineColor;
        this.completedLineColor = completedLineColor;
        this.extraConnections = extraConnections;
        this.hideLines = hideLines;
        this.visibilityOptions = visibilityOptions;
    }
    
    public ResourceLocation getId() {
        return this.advancement;
    }
    
    public int getCompletedIconColor() {
        return this.completedIconColor;
    }
    
    public int getUnCompletedIconColor() {
        return this.uncompletedIconColor;
    }
    
    public int getCompletedTitleColor() {
        return this.completedTitleColor;
    }
    
    public int getUnCompletedTitleColor() {
        return this.uncompletedTitleColor;
    }
    
    public Boolean drawDirectLines() {
        return this.drawDirectLines;
    }
    
    public int getCompletedLineColor() {
        return this.completedLineColor;
    }
    
    public int getUnCompletedLineColor() {
        return this.uncompletedLineColor;
    }
    
    public Integer getPosX() {
        return this.posX;
    }
    
    public Integer getPosY() {
        return this.posY;
    }
    
    public Boolean hideLines() {
        return this.hideLines;
    }
    
    public List<ResourceLocation> getExtraConnections() {
        return this.extraConnections;
    }
    
    public List<VisibilityOption> getVisibilityOptions() {
        return this.visibilityOptions;
    }
    
    public List<VisibilityOption> getPageVisibilityOptions() {
        return this.visibilityOptions;
    }
    
    public boolean allowDragging() {
        return ConfigurationManager.getMainConfig() != null && ConfigurationManager.getMainConfig().allowDragging();
    }
    
    public void func_192290_a(final PacketBuffer buf) {
        buf.func_179256_a(this.field_192300_a);
        buf.func_179256_a(this.field_193225_b);
        buf.func_150788_a(this.field_192301_b);
        buf.func_179249_a((Enum)this.field_192303_d);
        int i = 0;
        if (this.field_192302_c != null) {
            i |= 0x1;
        }
        if (this.field_193226_f) {
            i |= 0x2;
        }
        if (this.field_193228_h) {
            i |= 0x4;
        }
        i |= 0x8;
        buf.writeInt(i);
        if (this.field_192302_c != null) {
            buf.func_192572_a(this.field_192302_c);
        }
        buf.writeFloat(this.field_192304_e);
        buf.writeFloat(this.field_192305_f);
        if (this.uncompletedIconColor != -1) {
            buf.writeBoolean(true);
            buf.writeInt(this.uncompletedIconColor);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.completedIconColor != -1) {
            buf.writeBoolean(true);
            buf.writeInt(this.completedIconColor);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.uncompletedTitleColor != -1) {
            buf.writeBoolean(true);
            buf.writeInt(this.uncompletedTitleColor);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.completedTitleColor != -1) {
            buf.writeBoolean(true);
            buf.writeInt(this.completedTitleColor);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.drawDirectLines != null) {
            buf.writeBoolean(true);
            buf.writeBoolean((boolean)this.drawDirectLines);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.uncompletedLineColor != -1) {
            buf.writeBoolean(true);
            buf.writeInt(this.uncompletedLineColor);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.completedLineColor != -1) {
            buf.writeBoolean(true);
            buf.writeInt(this.completedLineColor);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.hideLines != null) {
            buf.writeBoolean(true);
            buf.writeBoolean((boolean)this.hideLines);
        }
        else {
            buf.writeBoolean(false);
        }
        buf.writeInt(this.extraConnections.size());
        for (final ResourceLocation location : this.extraConnections) {
            buf.func_192572_a(location);
        }
        if (this.posX != null) {
            buf.writeBoolean(true);
            buf.writeInt((int)this.posX);
        }
        else {
            buf.writeBoolean(false);
        }
        if (this.posY != null) {
            buf.writeBoolean(true);
            buf.writeInt((int)this.posY);
        }
        else {
            buf.writeBoolean(false);
        }
    }
    
    public static DisplayInfo read(final PacketBuffer buf) throws IOException {
        final ITextComponent itextcomponent = buf.func_179258_d();
        final ITextComponent itextcomponent2 = buf.func_179258_d();
        final ItemStack itemstack = buf.func_150791_c();
        final FrameType frametype = (FrameType)buf.func_179257_a((Class)FrameType.class);
        final int i = buf.readInt();
        final ResourceLocation resourcelocation = ((i & 0x1) != 0x0) ? buf.func_192575_l() : null;
        final boolean flag = (i & 0x2) != 0x0;
        final boolean flag2 = (i & 0x4) != 0x0;
        final float posX = buf.readFloat();
        final float posZ = buf.readFloat();
        DisplayInfo displayinfo;
        if ((i & 0x8) != 0x0) {
            final int uncompletedIconColor = buf.readBoolean() ? buf.readInt() : -1;
            final int completedIconColor = buf.readBoolean() ? buf.readInt() : -1;
            final int uncompletedTitleColor = buf.readBoolean() ? buf.readInt() : -1;
            final int completedTitleColor = buf.readBoolean() ? buf.readInt() : -1;
            final Boolean drawDirectLines = buf.readBoolean() ? Boolean.valueOf(buf.readBoolean()) : null;
            final int uncompletedLineColor = buf.readBoolean() ? buf.readInt() : -1;
            final int completedLineColor = buf.readBoolean() ? buf.readInt() : -1;
            final Boolean hideLines = buf.readBoolean() ? Boolean.valueOf(buf.readBoolean()) : null;
            final List<ResourceLocation> extraConnections = new ArrayList<ResourceLocation>();
            for (int extraConnectionsNumber = buf.readInt(), index = 0; index < extraConnectionsNumber; ++index) {
                extraConnections.add(buf.func_192575_l());
            }
            final Integer x = buf.readBoolean() ? Integer.valueOf(buf.readInt()) : null;
            final Integer y = buf.readBoolean() ? Integer.valueOf(buf.readInt()) : null;
            displayinfo = new ExtendedDisplayInfo(null, itemstack, itextcomponent, itextcomponent2, resourcelocation, frametype, flag, false, flag2, uncompletedIconColor, completedIconColor, uncompletedTitleColor, completedTitleColor, x, y, drawDirectLines, uncompletedLineColor, completedLineColor, hideLines, extraConnections, null);
        }
        else {
            displayinfo = new DisplayInfo(itemstack, itextcomponent, itextcomponent2, resourcelocation, frametype, flag, false, flag2);
        }
        displayinfo.func_192292_a(posX, posZ);
        return displayinfo;
    }
}
