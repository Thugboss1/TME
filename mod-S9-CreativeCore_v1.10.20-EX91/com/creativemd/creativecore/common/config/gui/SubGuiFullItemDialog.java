// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.gui;

import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.n247s.api.eventapi.eventsystem.CustomEventSubscribe;
import com.creativemd.creativecore.common.gui.event.gui.GuiToolTipEvent;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.gui.GuiControl;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.client.avatar.Avatar;
import com.creativemd.creativecore.common.gui.controls.gui.GuiAvatarLabelClickable;
import com.creativemd.creativecore.client.avatar.AvatarItemStack;
import com.creativemd.creativecore.common.gui.controls.gui.GuiScrollBox;
import com.creativemd.creativecore.common.gui.controls.gui.GuiTextfield;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import java.util.Collection;
import java.util.ArrayList;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBox;
import com.creativemd.creativecore.common.utils.stack.GuiInfoHandler;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import java.util.List;
import com.creativemd.creativecore.common.gui.container.SubGui;

public class SubGuiFullItemDialog extends SubGui
{
    public static List<InfoStack> latest;
    public final GuiInfoStackButton button;
    public boolean supportStackSize;
    public GuiInfoHandler handler;
    
    public SubGuiFullItemDialog(final GuiInfoStackButton button, final boolean supportStackSize) {
        super(150, 230);
        this.button = button;
        this.supportStackSize = supportStackSize;
    }
    
    @Override
    public void createControls() {
        final InfoStack info = this.button.get();
        this.handler = GuiInfoHandler.getHandler(info);
        GuiComboBox box = (GuiComboBox)this.get("type");
        if (box != null) {
            this.handler = GuiInfoHandler.getHandler(box.caption);
        }
        this.controls.clear();
        final ArrayList<String> lines = new ArrayList<String>(GuiInfoHandler.getNames());
        box = new GuiComboBox("type", 0, 0, 144, lines);
        box.caption = this.handler.getName();
        box.index = lines.indexOf(this.handler.getName());
        this.controls.add(box);
        this.handler.createControls(this, info);
        if (this.supportStackSize) {
            this.controls.add(new GuiLabel("StackSize:", 5, 210));
            final GuiTextfield field = new GuiTextfield("stacksize", "1", 110, 208, 30, 14).setNumbersOnly();
            if (info != null) {
                field.text = "" + info.stackSize;
            }
            this.controls.add(field);
        }
        final GuiScrollBox scroll = new GuiScrollBox("latest", 0, 155, 144, this.supportStackSize ? 45 : 65);
        final int latestPerRow = 4;
        for (int i = 0; i < SubGuiFullItemDialog.latest.size(); ++i) {
            final int row = i / latestPerRow;
            final int cell = i - row * latestPerRow;
            final GuiAvatarLabelClickable avatar = new GuiAvatarLabelClickable("" + i, cell * 32, row * 18, -1, new AvatarItemStack(SubGuiFullItemDialog.latest.get(i).getItemStack())) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    SubGuiFullItemDialog.this.button.set(SubGuiFullItemDialog.latest.get(Integer.parseInt(this.name)));
                    SubGuiFullItemDialog.this.closeLayer(new NBTTagCompound());
                }
            };
            scroll.addControl(avatar);
        }
        this.controls.add(scroll);
        this.controls.add(new GuiButton("Cancel", 0, 130, 41) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                SubGuiFullItemDialog.this.closeLayer(new NBTTagCompound());
            }
        });
        this.controls.add(new GuiButton("Save", 100, 130, 41) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                int stackSize = 0;
                try {
                    if (SubGuiFullItemDialog.this.supportStackSize) {
                        stackSize = Integer.parseInt(((GuiTextfield)SubGuiFullItemDialog.this.get("stacksize")).text);
                    }
                    else {
                        stackSize = 1;
                    }
                }
                catch (final Exception e) {
                    stackSize = 1;
                }
                final InfoStack info = SubGuiFullItemDialog.this.handler.parseInfo(SubGuiFullItemDialog.this, stackSize);
                if (info != null) {
                    SubGuiFullItemDialog.this.button.set(info);
                    if (!SubGuiFullItemDialog.latest.contains(info)) {
                        SubGuiFullItemDialog.latest.add(0, info.copy());
                    }
                    SubGuiFullItemDialog.this.closeLayer(new NBTTagCompound());
                }
            }
        });
    }
    
    @CustomEventSubscribe
    public void onToolTip(final GuiToolTipEvent event) {
        if (event.source.is("stacksize")) {
            event.tooltip.add("0: no consumption");
            event.tooltip.add("1: normal");
        }
    }
    
    @CustomEventSubscribe
    public void onChanged(final GuiControlChangedEvent event) {
        if (event.source.is("type")) {
            this.createControls();
            this.refreshControls();
        }
        else {
            this.handler.onChanged(this, event);
        }
    }
    
    static {
        SubGuiFullItemDialog.latest = new ArrayList<InfoStack>();
    }
}
