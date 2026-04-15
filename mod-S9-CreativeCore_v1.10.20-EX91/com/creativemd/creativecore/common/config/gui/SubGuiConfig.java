// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.gui;

import com.n247s.api.eventapi.eventsystem.CustomEventSubscribe;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.CreativeCore;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.PacketHandler;
import com.creativemd.creativecore.common.config.sync.ConfigurationChangePacket;
import com.creativemd.creativecore.common.gui.CoreControl;
import com.creativemd.creativecore.common.config.holder.ConfigKey;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.google.gson.JsonElement;
import java.util.Iterator;
import com.creativemd.creativecore.common.utils.mc.JsonUtils;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.controls.gui.GuiScrollBox;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import com.google.gson.JsonObject;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubGui;

@SideOnly(Side.CLIENT)
public class SubGuiConfig extends SubGui
{
    public JsonObject ROOT;
    public Side side;
    public final ICreativeConfigHolder rootHolder;
    public ICreativeConfigHolder holder;
    public boolean changed;
    public int nextAction;
    public boolean force;
    
    public SubGuiConfig(final ICreativeConfigHolder holder, final Side side) {
        super(420, 234);
        this.ROOT = new JsonObject();
        this.changed = false;
        this.rootHolder = holder;
        this.holder = holder;
        this.side = side;
    }
    
    @Override
    public void createControls() {
        this.loadHolder(this.holder);
    }
    
    public void savePage() {
        final GuiScrollBox box = (GuiScrollBox)this.get("box");
        JsonObject parent = null;
        for (final GuiControl control : box.controls) {
            if (control instanceof GuiConfigControl) {
                final JsonElement element = ((GuiConfigControl)control).save();
                if (element == null) {
                    continue;
                }
                if (parent == null) {
                    parent = JsonUtils.get(this.ROOT, this.holder.path());
                }
                parent.add(((GuiConfigControl)control).field.name, element);
            }
        }
    }
    
    public void loadHolder(final ICreativeConfigHolder holder) {
        if (!this.controls.isEmpty()) {
            this.savePage();
            this.controls.clear();
        }
        this.controls.add(new GuiLabel("/" + String.join("/", (CharSequence[])holder.path()), 0, 2));
        if (holder != this.rootHolder) {
            this.controls.add(new GuiButton("back", 391, 0) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    SubGuiConfig.this.loadHolder(holder.parent());
                }
            });
        }
        this.holder = holder;
        final GuiScrollBox box = new GuiScrollBox("box", 0, 21, 414, 186);
        this.controls.add(box);
        final JsonObject json = JsonUtils.tryGet(this.ROOT, holder.path());
        final int offsetX = 1;
        int offsetY = 1;
        for (final ConfigKey key : holder.fields()) {
            if (key.requiresRestart) {
                continue;
            }
            final Object value = key.get();
            final String caption = CoreControl.translateOrDefault("config." + String.join(".", (CharSequence[])holder.path()) + "." + key.name + ".name", key.name);
            final String comment = "config." + String.join(".", (CharSequence[])holder.path()) + "." + key.name + ".comment";
            if (value instanceof ICreativeConfigHolder) {
                if (((ICreativeConfigHolder)value).isEmpty(this.side)) {
                    continue;
                }
                box.addControl(new GuiButton(caption, offsetX, offsetY, 100) {
                    @Override
                    public void onClicked(final int x, final int y, final int button) {
                        SubGuiConfig.this.loadHolder((ICreativeConfigHolder)value);
                    }
                }.setLangTooltip(comment));
                offsetY += 21;
            }
            else {
                if (!key.is(this.side)) {
                    continue;
                }
                final GuiLabel label = new GuiLabel(caption + ":", offsetX, offsetY + 2);
                final GuiConfigControl config = new GuiConfigControl((ConfigKey.ConfigKeyField)key, 0, offsetY, 100, 14, this.side);
                final GuiButton resetButton = new GuiButton("r", offsetX + 390, offsetY, 14) {
                    @Override
                    public void onClicked(final int x, final int y, final int button) {
                        config.reset();
                        SubGuiConfig.this.changed = true;
                    }
                };
                final int labelWidth = 200;
                config.posX = label.posX + labelWidth + 2;
                config.width = 380 - config.posX;
                config.init((json != null) ? json.get(key.name) : null);
                box.addControl(label.setLangTooltip(comment));
                box.addControl(config);
                box.addControl(resetButton.setCustomTooltip("reset to default"));
                config.setResetButton(resetButton);
                offsetY += config.height + 1;
            }
        }
        this.controls.add(new GuiButton("cancel", 0, 214) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                SubGuiConfig.this.nextAction = 0;
                SubGuiConfig.this.closeGui();
            }
        });
        if (this.side == Side.SERVER) {
            this.controls.add(new GuiButton("client-config", 40, 214) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    SubGuiConfig.this.nextAction = 1;
                    SubGuiConfig.this.closeGui();
                }
            });
        }
        this.controls.add(new GuiButton("save", 390, 214) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                SubGuiConfig.this.nextAction = 0;
                SubGuiConfig.this.savePage();
                SubGuiConfig.this.sendUpdate();
                SubGuiConfig.this.force = true;
                SubGuiConfig.this.closeGui();
            }
        });
        this.refreshControls();
    }
    
    public void sendUpdate() {
        if (this.side == Side.SERVER) {
            PacketHandler.sendPacketToServer(new ConfigurationChangePacket(this.rootHolder, this.ROOT));
        }
        else {
            this.rootHolder.load(false, true, JsonUtils.get(this.ROOT, this.rootHolder.path()), Side.CLIENT);
            CreativeCore.configHandler.save(Side.CLIENT);
        }
    }
    
    @Override
    public void onDialogClosed(final String text, final String[] buttons, final String clicked) {
        if (clicked.equals("Yes")) {
            this.savePage();
            this.sendUpdate();
        }
        if (!clicked.equals("Cancel")) {
            this.force = true;
            this.closeGui();
        }
    }
    
    @Override
    public void closeGui() {
        if (this.force || !this.changed) {
            if (this.nextAction == 0) {
                super.closeGui();
            }
            else if (this.nextAction == 1) {
                GuiHandler.openGui("clientconfig", new NBTTagCompound());
            }
        }
        else {
            this.openButtonDialogDialog("Do you want to save your changes?", "Yes", "No", "Cancel");
        }
    }
    
    @CustomEventSubscribe
    public void changed(final GuiControlChangedEvent event) {
        final GuiConfigControl config = getConfigControl((GuiControl)event.source);
        if (config != null) {
            this.changed = true;
            config.changed();
        }
    }
    
    private static GuiConfigControl getConfigControl(final GuiControl control) {
        if (control instanceof GuiConfigControl) {
            return (GuiConfigControl)control;
        }
        if (control.parent != null) {
            return getConfigControl((GuiControl)control.parent);
        }
        return null;
    }
}
