// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui;

import net.minecraft.world.World;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.gui.backend.GuiHandler;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonText;
import com.rwtema.extrautils2.gui.backend.WidgetText;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.gui.backend.IWidget;
import java.util.Collections;
import java.util.Iterator;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetRawData;
import gnu.trove.set.hash.TIntHashSet;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.power.Freq;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.WidgetTextInput;
import com.rwtema.extrautils2.gui.backend.WidgetScrollBar;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;

public class ContainerPlayerAlliances extends DynamicContainer
{
    public static final int NUM_VERTICAL_ENTRIES = 10;
    public static final int BUTTON_HEIGHT = 20;
    public static final int BUTTON_WIDTH = 180;
    public static IDynamicHandler handler;
    public static int ID;
    private final WidgetScrollBar scrollBar;
    private final WidgetTextInput textInput;
    public List<PlayerEntry> entryList;
    
    public ContainerPlayerAlliances(final EntityPlayer player) {
        this.entryList = new ArrayList<PlayerEntry>();
        final EntityPlayerMP playerMP = (player instanceof EntityPlayerMP) ? player : null;
        final int freq = (playerMP != null) ? Freq.getBasePlayerFreq(playerMP) : 0;
        final PowerManager manager = PowerManager.instance;
        if (playerMP != null && ExtraUtils2.deobf_folder) {
            synchronized (PowerManager.MUTEX) {
                manager.frequncies.put(343, (Object)new GameProfile(UUID.randomUUID(), "Frank"));
                manager.frequncies.put(432132, (Object)new GameProfile(UUID.randomUUID(), "Tim"));
                manager.frequncies.put(432133, (Object)new GameProfile(UUID.randomUUID(), "Tom"));
                manager.frequncies.put(65396, (Object)new GameProfile(UUID.randomUUID(), "Katey"));
                manager.frequncies.put(322, (Object)new GameProfile(UUID.randomUUID(), "Sandy"));
                manager.frequncies.put(544, (Object)new GameProfile(UUID.randomUUID(), "Oscar"));
                manager.frequncies.put(5441, (Object)new GameProfile(UUID.randomUUID(), "Roger"));
                manager.frequncies.put(3223, (Object)new GameProfile(UUID.randomUUID(), "Olgoth the Destroyer"));
                manager.frequncies.put(1111, (Object)new GameProfile(UUID.randomUUID(), "Test1"));
                manager.frequncies.put(2222, (Object)new GameProfile(UUID.randomUUID(), "Test2"));
                manager.frequncies.put(3333, (Object)new GameProfile(UUID.randomUUID(), "Test3"));
                manager.frequncies.put(4444, (Object)new GameProfile(UUID.randomUUID(), "Test4"));
                manager.frequncies.put(5555, (Object)new GameProfile(UUID.randomUUID(), "Test5"));
                TIntHashSet set = new TIntHashSet();
                set.add(freq);
                set.add(322);
                manager.alliances.put(343, (Object)set);
                set = new TIntHashSet();
                set.add(343);
                manager.alliances.put(322, (Object)set);
                manager.reassignValues();
            }
        }
        this.addWidget(new WidgetRawData() {
            @Override
            public void addToDescription(final XUPacketBuffer packet) {
                final ArrayList<PlayerEntry> entryList = new ArrayList<PlayerEntry>();
                synchronized (PowerManager.MUTEX) {
                    manager.frequncies.forEachEntry((a, b) -> {
                        if (b.equals((Object)player.func_146103_bH())) {
                            return true;
                        }
                        entryList.add(new PlayerEntry(b, a, manager.doesAWishToAllyWithB(a, freq), manager.doesAWishToAllyWithB(freq, a), manager.sameTeam(a, freq)));
                        return true;
                    });
                }
                packet.writeShort(entryList.size());
                for (final PlayerEntry entry : entryList) {
                    packet.writeProfile(entry.profile);
                    packet.writeInt(entry.freq);
                    packet.writeBoolean(entry.themAlliedWithYou);
                    packet.writeBoolean(entry.youAlliedWithThem);
                    packet.writeBoolean(entry.sameTeam);
                }
            }
            
            @Override
            public void handleDescriptionPacket(final XUPacketBuffer packet) {
                final ArrayList<PlayerEntry> list = new ArrayList<PlayerEntry>();
                final int n = packet.readUnsignedShort();
                for (int i = 0; i < n; ++i) {
                    final GameProfile profile = packet.readProfile();
                    final int freq = packet.readInt();
                    final boolean them = packet.readBoolean();
                    final boolean you = packet.readBoolean();
                    final boolean sameTeam = packet.readBoolean();
                    list.add(new PlayerEntry(profile, freq, them, you, sameTeam));
                }
                Collections.sort(list);
                ContainerPlayerAlliances.this.entryList = list;
                ContainerPlayerAlliances.this.scrollBar.setValues(0, Math.max(0, n - 10 + 1));
                ContainerPlayerAlliances.this.scrollBar.reScroll();
            }
        });
        this.addWidget(this.scrollBar = new WidgetScrollBar(188, 17, 200, 0, 0));
        this.addWidget(new WidgetText(4, 4, Lang.translate("Select players to share power with."), 198));
        for (int i = 0; i < 10; ++i) {
            final int k = i;
            this.addWidget(new WidgetClickMCButtonText("", 4, 17 + i * 20, 180, 20) {
                @Nullable
                @Override
                public XUPacketBuffer getPacketToSend(final int mouseButton) {
                    final XUPacketBuffer pkt = new XUPacketBuffer();
                    final PlayerEntry ref = this.getEntry();
                    if (ref == null) {
                        return null;
                    }
                    pkt.writeInt(ref.freq);
                    return pkt;
                }
                
                @Override
                public void receiveClientPacket(final XUPacketBuffer buffer) {
                    final int otherFreq = buffer.readInt();
                    if (!manager.frequncies.containsKey(otherFreq)) {
                        return;
                    }
                    synchronized (PowerManager.MUTEX) {
                        TIntHashSet set = (TIntHashSet)manager.alliances.get(freq);
                        if (set == null) {
                            set = new TIntHashSet();
                            manager.alliances.put(freq, (Object)set);
                        }
                        if (set.contains(otherFreq)) {
                            set.remove(otherFreq);
                        }
                        else {
                            set.add(otherFreq);
                        }
                        manager.reassignValues();
                    }
                }
                
                public PlayerEntry getEntry() {
                    final int j = k + ContainerPlayerAlliances.this.scrollBar.scrollValue;
                    if (j < 0) {
                        this.visible = false;
                        return null;
                    }
                    List<PlayerEntry> entries = ContainerPlayerAlliances.this.entryList;
                    final String text = ContainerPlayerAlliances.this.textInput.getText();
                    if (!text.isEmpty()) {
                        entries = entries.stream().filter(entry -> entry.getName().toLowerCase().startsWith(text.toLowerCase(Locale.ROOT))).collect((Collector<? super Object, ?, List<PlayerEntry>>)Collectors.toList());
                    }
                    if (j < entries.size()) {
                        this.visible = true;
                        return entries.get(j);
                    }
                    this.visible = false;
                    return null;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void renderButtonText(final DynamicGui gui, final FontRenderer fontrenderer, final int xPosition, final int yPosition, final int color) {
                    final PlayerEntry entry = this.getEntry();
                    if (entry == null) {
                        return;
                    }
                    final StringBuilder builder = new StringBuilder();
                    if (entry.youAlliedWithThem) {
                        builder.append("[");
                        builder.append(entry.getName());
                        builder.append("] \u2713");
                    }
                    else {
                        builder.append(entry.getName());
                    }
                    builder.append(" ");
                    builder.append(entry.sameTeam ? Lang.translate("[Sharing]") : "");
                    final String text = builder.toString();
                    gui.func_73732_a(fontrenderer, text, xPosition + this.getW() / 2, yPosition + (this.getH() - 8) / 2, color);
                }
            });
        }
        this.crop();
        this.addWidget(new WidgetText(100, this.height - 2, Lang.translate("Search:"), 100));
        this.addWidget(this.textInput = new WidgetTextInput(100, this.height + 7, 100, ""));
        this.addWidget(new WidgetClickMCButtonChoices<Boolean>(4, this.height) {
            @Override
            protected void onSelectedServer(final Boolean marker) {
                if (marker) {
                    PowerManager.instance.lockedFrequencies.add(freq);
                }
                else {
                    PowerManager.instance.lockedFrequencies.remove(freq);
                }
            }
            
            @Override
            public Boolean getSelectedValue() {
                return PowerManager.instance.lockedFrequencies.contains(freq);
            }
        }.addChoice(Boolean.FALSE, Lang.translate("Secure Inventories"), ItemIngredients.Type.SYMBOL_CROSS.newStack(), Lang.translate("All players can currently access your inventories")).addChoice(Boolean.TRUE, Lang.translate("Secure Inventories"), ItemIngredients.Type.SYMBOL_TICK.newStack(), Lang.translate("Only players on your team can access your inventories")));
        this.crop();
        this.validate();
    }
    
    public static void init() {
        ContainerPlayerAlliances.ID = GuiHandler.register("Alliances", ContainerPlayerAlliances.handler);
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
        return true;
    }
    
    static {
        ContainerPlayerAlliances.handler = ((id, player, world, x, y, z) -> new ContainerPlayerAlliances(player));
    }
    
    public static class PlayerEntry implements Comparable<PlayerEntry>
    {
        private final int freq;
        GameProfile profile;
        boolean themAlliedWithYou;
        boolean youAlliedWithThem;
        boolean sameTeam;
        
        public PlayerEntry(final GameProfile profile, final int freq, final boolean themAlliedWithYou, final boolean youAlliedWithThem, final boolean sameTeam) {
            this.profile = profile;
            this.freq = freq;
            this.themAlliedWithYou = themAlliedWithYou;
            this.youAlliedWithThem = youAlliedWithThem;
            this.sameTeam = sameTeam;
        }
        
        @Override
        public int compareTo(@Nonnull final PlayerEntry o) {
            final String nameA = this.getName();
            final String nameB = o.getName();
            return nameA.compareTo(nameB);
        }
        
        @Nonnull
        public String getName() {
            final String name = this.profile.getName();
            return (name != null) ? name : "";
        }
    }
}
