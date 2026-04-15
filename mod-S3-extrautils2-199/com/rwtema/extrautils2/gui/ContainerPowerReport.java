// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui;

import javax.annotation.Nonnull;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.WidgetBase;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.gui.backend.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import java.util.Collections;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.util.text.translation.I18n;
import java.util.ArrayList;
import com.rwtema.extrautils2.utils.Lang;
import java.util.Set;
import java.util.Iterator;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.Freq;
import gnu.trove.map.hash.TObjectFloatHashMap;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.gui.backend.WidgetTextDataScroll;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;

public class ContainerPowerReport extends DynamicContainer
{
    public ContainerPowerReport(final EntityPlayer player) {
        this.addWidget(new WidgetTextDataScroll(4, 24, 176, 176) {
            EntityPlayerMP playerMP = (player instanceof EntityPlayerMP) ? player : null;
            
            @Override
            public void addToDescription(final XUPacketBuffer packet) {
                synchronized (PowerManager.MUTEX) {
                    final TObjectIntHashMap<String> numPowers = (TObjectIntHashMap<String>)new TObjectIntHashMap();
                    final TObjectFloatHashMap<String> powerOutput = (TObjectFloatHashMap<String>)new TObjectFloatHashMap();
                    final PowerManager.PowerFreq powerFreq = PowerManager.instance.getPowerFreq(Freq.getBasePlayerFreq(this.playerMP));
                    for (final IPower handler : powerFreq.powerHandlers) {
                        final String name = handler.getName();
                        if (name == null) {
                            continue;
                        }
                        float f = PowerManager.getCurrentPower(handler);
                        if (Float.isNaN(f)) {
                            continue;
                        }
                        if (handler.getMultiplier().hasInefficiencies()) {
                            f *= PowerManager.getEfficiency(handler);
                        }
                        numPowers.adjustOrPutValue((Object)name, 1, 1);
                        powerOutput.adjustOrPutValue((Object)name, f, f);
                    }
                    final Set<String> names = numPowers.keySet();
                    packet.writeInt(names.size());
                    final Iterator<String> iterator2 = names.iterator();
                    while (iterator2.hasNext()) {
                        final String name = iterator2.next();
                        packet.writeString(name);
                        packet.writeInt(numPowers.get((Object)name));
                        packet.writeFloat(powerOutput.get((Object)name));
                    }
                }
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected String constructText(final XUPacketBuffer packet) {
                final int n = packet.readInt();
                if (n == 0) {
                    return Lang.translate("No Power Handlers");
                }
                final ArrayList<String> generators = new ArrayList<String>();
                final ArrayList<String> drainers = new ArrayList<String>();
                final ArrayList<String> inactive = new ArrayList<String>();
                for (int i = 0; i < n; ++i) {
                    final String formattedText = I18n.func_74838_a(packet.readString());
                    final int num = packet.readInt();
                    final float power = packet.readFloat();
                    if (power < 0.0f) {
                        generators.add(Lang.translateArgs("%s x %s: %s GP", formattedText, num, StringHelper.niceFormat(-power)));
                    }
                    else if (power > 0.0f) {
                        drainers.add(Lang.translateArgs("%s x %s: %s GP", formattedText, num, StringHelper.niceFormat(power)));
                    }
                    else {
                        inactive.add(Lang.translateArgs("%s x %s", formattedText, num));
                    }
                }
                Collections.sort(generators);
                Collections.sort(drainers);
                final StringBuilder builder = new StringBuilder();
                this.addEntries(builder, generators, "Power Generators");
                this.addEntries(builder, drainers, "Power Users");
                this.addEntries(builder, inactive, "Inactive");
                return builder.toString();
            }
            
            @SideOnly(Side.CLIENT)
            private void addEntries(final StringBuilder builder, final ArrayList<String> generators, final String text) {
                if (!generators.isEmpty()) {
                    builder.append(Lang.translate(text)).append('\n');
                    for (final String s : generators) {
                        builder.append(' ').append(s).append('\n');
                    }
                }
            }
        });
        this.crop(4);
        if (XU2Entries.itemIngredients.enabled) {
            this.addWidget(new WidgetBase(this.width / 2, 0, 0, 0) {
                int size = 40;
                
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    manager.func_110577_a(TextureMap.field_110575_b);
                    final TextureAtlasSprite sprite = (TextureAtlasSprite)Textures.sprites.get((Object)ItemIngredients.Type.REDSTONE_CRYSTAL.texture);
                    if (sprite != null) {
                        gui.func_175175_a(guiLeft + this.getX() - this.size, guiTop + this.getY() - this.size, sprite, this.size * 2, this.size * 2);
                    }
                    manager.func_110577_a(gui.getWidgetTexture());
                }
            });
        }
        this.validate();
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
        return true;
    }
}
