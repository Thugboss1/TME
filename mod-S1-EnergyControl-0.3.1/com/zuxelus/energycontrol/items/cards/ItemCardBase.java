// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.IItemCard;

public abstract class ItemCardBase implements IItemCard
{
    protected String name;
    protected int damage;
    
    public ItemCardBase(final int damage, final String name) {
        this.damage = damage;
        this.name = name;
    }
    
    public final int getDamage() {
        return this.damage;
    }
    
    public final String getName() {
        return this.name;
    }
    
    public final String getUnlocalizedName() {
        return "item." + this.name;
    }
    
    @Override
    public boolean isRemoteCard(final ItemStack stack) {
        return true;
    }
    
    protected BlockPos getCoordinates(final ICardReader reader, final int cardNumber) {
        if (cardNumber >= reader.getCardCount()) {
            return null;
        }
        return new BlockPos((int)reader.getInt(String.format("_%dx", cardNumber)), (int)reader.getInt(String.format("_%dy", cardNumber)), (int)reader.getInt(String.format("_%dz", cardNumber)));
    }
    
    protected void addHeat(final List<PanelString> result, final String name, final int heat, final int maxHeat, final boolean showLabels) {
        final PanelString line = new PanelString(name, heat, showLabels);
        final int rate = (maxHeat == 0) ? 0 : (10 * heat / maxHeat);
        line.colorLeft = ((rate < 4) ? 65280 : ((rate < 8) ? 16776960 : 16711680));
        result.add(line);
    }
    
    protected void addOnOff(final List<PanelString> result, final boolean isServer, final boolean value) {
        int txtColor;
        String text;
        if (value) {
            txtColor = 65280;
            text = (isServer ? "On" : I18n.func_135052_a("msg.ec.InfoPanelOn", new Object[0]));
        }
        else {
            txtColor = 16711680;
            text = (isServer ? "Off" : I18n.func_135052_a("msg.ec.InfoPanelOff", new Object[0]));
        }
        if (result.size() > 0) {
            PanelString firstLine = result.get(0);
            if (firstLine.textCenter == null) {
                firstLine.textRight = text;
                firstLine.colorRight = txtColor;
                return;
            }
            if (result.size() > 1) {
                firstLine = result.get(1);
                firstLine.textRight = text;
                firstLine.colorRight = txtColor;
                return;
            }
        }
        final PanelString line = new PanelString();
        line.textLeft = text;
        line.colorLeft = txtColor;
        result.add(line);
    }
}
