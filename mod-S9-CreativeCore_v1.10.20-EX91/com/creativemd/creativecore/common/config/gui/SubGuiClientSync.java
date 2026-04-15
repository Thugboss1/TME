// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.gui;

import com.creativemd.creativecore.common.gui.event.ControlEvent;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.controls.gui.GuiCheckBox;
import com.n247s.api.eventapi.eventsystem.CustomEventSubscribe;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.gui.CoreControl;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.controls.gui.GuiScrollBox;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.PacketHandler;
import com.creativemd.creativecore.common.config.sync.ConfigurationClientPacket;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.BiConsumer;
import net.minecraftforge.fml.relauncher.Side;
import java.util.ArrayList;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import com.creativemd.creativecore.common.config.holder.ConfigKey;
import com.creativemd.creativecore.common.utils.type.CheckTree;
import com.creativemd.creativecore.common.gui.container.SubGui;

public class SubGuiClientSync extends SubGui
{
    public final CheckTree<ConfigKey> tree;
    public final ICreativeConfigHolder root;
    public CheckTree.CheckTreeEntry currentView;
    public boolean changed;
    public int nextAction;
    public boolean force;
    
    public SubGuiClientSync(final ICreativeConfigHolder holder) {
        super(200, 200);
        this.changed = false;
        this.root = holder;
        final BiConsumer<ConfigKey, Boolean> setter = (x, y) -> x.forceSynchronization = y;
        final Function<ConfigKey, Boolean> getter = (Function<ConfigKey, Boolean>)(x -> x.forceSynchronization);
        final Function<ConfigKey, Collection<? extends ConfigKey>> getChildren = (Function<ConfigKey, Collection<? extends ConfigKey>>)(x -> {
            if (x.getDefault() instanceof ICreativeConfigHolder) {
                final List<ConfigKey> keys2 = new ArrayList<ConfigKey>();
                ((ICreativeConfigHolder)x.getDefault()).fields().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final ConfigKey key2 = iterator2.next();
                    if (key2.isWithoutForce(Side.CLIENT)) {
                        final Object object2 = key2.get();
                        if (!(object2 instanceof ICreativeConfigHolder) || !((ICreativeConfigHolder)object2).isEmptyWithoutForce(Side.CLIENT)) {
                            keys2.add(key2);
                        }
                        else {
                            continue;
                        }
                    }
                }
                return keys2;
            }
            else {
                return null;
            }
        });
        final List<ConfigKey> keys = new ArrayList<ConfigKey>();
        for (final ConfigKey key : holder.fields()) {
            if (key.isWithoutForce(Side.CLIENT)) {
                final Object object = key.get();
                if (object instanceof ICreativeConfigHolder && ((ICreativeConfigHolder)object).isEmptyWithoutForce(Side.CLIENT)) {
                    continue;
                }
                keys.add(key);
            }
        }
        this.tree = new CheckTree<ConfigKey>(keys, setter, getter, getChildren);
        this.currentView = this.tree.root;
    }
    
    @Override
    public void createControls() {
        this.load(this.currentView);
    }
    
    public void save() {
        PacketHandler.sendPacketToServer(new ConfigurationClientPacket(this.root, this.tree));
    }
    
    public void load(final CheckTree.CheckTreeEntry entry) {
        if (!this.controls.isEmpty()) {
            this.controls.clear();
        }
        final ICreativeConfigHolder holder = (ICreativeConfigHolder)((entry.content == null) ? this.root : ((ConfigKey)entry.content).get());
        this.controls.add(new GuiLabel("/" + String.join("/", (CharSequence[])holder.path()), 0, 0));
        if (entry.parent != null) {
            this.controls.add(new GuiButton("back", 170, 0) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    SubGuiClientSync.this.load(entry.parent);
                }
            });
        }
        this.currentView = entry;
        final GuiScrollBox box = new GuiScrollBox("box", 0, 21, 194, 152);
        this.controls.add(box);
        final int offsetX = 20;
        int offsetY = 1;
        for (final CheckTree.CheckTreeEntry key : this.currentView.children) {
            box.addControl(new GuiTreeCheckBox(key, 2, offsetY + 3));
            final String caption = CoreControl.translateOrDefault("config." + String.join(".", holder.path() + "." + ((ConfigKey)key.content).name + ".name"), ((ConfigKey)key.content).name);
            final String comment = "config." + String.join(".", (CharSequence[])holder.path()) + "." + ((ConfigKey)key.content).name + ".comment";
            if (key.content != null && ((ConfigKey)key.content).get() instanceof ICreativeConfigHolder) {
                box.addControl(new GuiButton(caption, offsetX, offsetY) {
                    @Override
                    public void onClicked(final int x, final int y, final int button) {
                        SubGuiClientSync.this.load(key);
                    }
                }.setLangTooltip(comment));
                offsetY += 21;
            }
            else {
                final GuiLabel label = new GuiLabel(caption, offsetX, offsetY + 2);
                box.addControl(label.setLangTooltip(comment));
                offsetY += label.height + 1;
            }
        }
        this.controls.add(new GuiButton("cancel", 0, 180) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                SubGuiClientSync.this.nextAction = 0;
                SubGuiClientSync.this.closeGui();
            }
        });
        this.controls.add(new GuiButton("config", 40, 180) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                SubGuiClientSync.this.nextAction = 1;
                SubGuiClientSync.this.closeGui();
            }
        });
        this.controls.add(new GuiButton("save", 170, 180) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                SubGuiClientSync.this.nextAction = 0;
                SubGuiClientSync.this.force = true;
                SubGuiClientSync.this.save();
                SubGuiClientSync.this.closeGui();
            }
        });
        this.refreshControls();
    }
    
    @Override
    public void onDialogClosed(final String text, final String[] buttons, final String clicked) {
        if (clicked.equals("Yes")) {
            this.save();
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
                GuiHandler.openGui("config", new NBTTagCompound());
            }
        }
        else {
            this.openButtonDialogDialog("Do you want to save your changes?", "Yes", "No", "Cancel");
        }
    }
    
    @CustomEventSubscribe
    public void changed(final GuiControlChangedEvent event) {
        this.changed = true;
        if (event.source instanceof GuiTreeCheckBox && !((GuiTreeCheckBox)event.source).value) {
            ((GuiTreeCheckBox)event.source).partial = ((GuiTreeCheckBox)event.source).entry.isChildEnabled();
        }
    }
    
    public static class GuiTreeCheckBox extends GuiCheckBox
    {
        public final CheckTree.CheckTreeEntry entry;
        
        public GuiTreeCheckBox(final CheckTree.CheckTreeEntry entry, final int x, final int y) {
            super(((ConfigKey)entry.content).name, "", x, y, entry.isEnabled());
            this.entry = entry;
            if (!this.value) {
                this.partial = entry.isChildEnabled();
            }
        }
        
        @Override
        public boolean mousePressed(final int posX, final int posY, final int button) {
            GuiControl.playSound(SoundEvents.field_187909_gi);
            this.value = !this.value;
            if (this.value) {
                this.entry.enable();
            }
            else {
                this.entry.disable();
            }
            this.raiseEvent(new GuiControlChangedEvent(this));
            return true;
        }
    }
}
