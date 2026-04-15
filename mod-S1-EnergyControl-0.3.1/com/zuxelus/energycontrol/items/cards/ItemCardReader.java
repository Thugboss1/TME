// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraft.util.text.translation.I18n;
import java.util.LinkedList;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagString;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import com.zuxelus.energycontrol.network.ChannelHandler;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.api.CardState;
import java.util.UUID;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.ICardReader;

public class ItemCardReader implements ICardReader
{
    private final ItemStack card;
    
    public ItemCardReader(final ItemStack card) {
        if (!ItemCardMain.isCard(card)) {
            EnergyControl.logger.error("CardReader should be used for card items only.");
        }
        this.card = card;
    }
    
    @Override
    public BlockPos getTarget() {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return null;
        }
        if (!tag.func_74764_b("x") || !tag.func_74764_b("y") || !tag.func_74764_b("z")) {
            return null;
        }
        return new BlockPos(tag.func_74762_e("x"), tag.func_74762_e("y"), tag.func_74762_e("z"));
    }
    
    @Override
    public void setInt(final String name, final Integer value) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_74768_a(name, (int)value);
    }
    
    @Override
    public Integer getInt(final String name) {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return 0;
        }
        return tag.func_74762_e(name);
    }
    
    @Override
    public void setLong(final String name, final Long value) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_74772_a(name, (long)value);
    }
    
    @Override
    public Long getLong(final String name) {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return 0L;
        }
        return tag.func_74763_f(name);
    }
    
    @Override
    public void setDouble(final String name, final Double value) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_74780_a(name, (double)value);
    }
    
    @Override
    public Double getDouble(final String name) {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return 0.0;
        }
        return tag.func_74769_h(name);
    }
    
    @Override
    public void setString(final String name, final String value) {
        if (name == null) {
            return;
        }
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_74778_a(name, value);
    }
    
    @Override
    public String getString(final String name) {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return "";
        }
        return tag.func_74779_i(name);
    }
    
    @Override
    public void setByte(final String name, final Byte value) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_74774_a(name, (byte)value);
    }
    
    @Override
    public Byte getByte(final String name) {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return 0;
        }
        return tag.func_74771_c(name);
    }
    
    @Override
    public void setBoolean(final String name, final Boolean value) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_74757_a(name, (boolean)value);
    }
    
    @Override
    public Boolean getBoolean(final String name) {
        final NBTTagCompound tag = this.card.func_77978_p();
        if (tag == null) {
            return false;
        }
        return tag.func_74767_n(name);
    }
    
    @Override
    public void setTitle(final String title) {
        this.setString("title", title);
    }
    
    @Override
    public String getTitle() {
        return this.getString("title");
    }
    
    @Override
    public void setId(final String id) {
        this.setString("id", id);
    }
    
    @Override
    public String getId() {
        String id = this.getString("id");
        if (id.isEmpty()) {
            id = UUID.randomUUID().toString();
            this.setId(id);
        }
        return id;
    }
    
    @Override
    public CardState getState() {
        return CardState.fromInteger(this.getInt("state"));
    }
    
    @Override
    public void setState(final CardState state) {
        if (state != null) {
            this.setInt("state", state.getIndex());
        }
        else {
            this.setInt("state", CardState.NO_TARGET.getIndex());
        }
    }
    
    @Override
    public boolean hasField(final String field) {
        return ItemStackHelper.getTagCompound(this.card).func_74764_b(field);
    }
    
    @Override
    public void updateClient(final ItemStack stack, final TileEntity panel, final int slot) {
        if (panel instanceof TileEntityInfoPanel) {
            ChannelHandler.updateClientCard(this.card, (TileEntityInfoPanel)panel, slot);
        }
    }
    
    @Override
    public void updateServer(final ItemStack stack, final TileEntity panel, final int slot) {
        if (panel instanceof TileEntityInfoPanel) {
            ChannelHandler.updateServerCard(this.card, (TileEntityInfoPanel)panel, slot);
        }
    }
    
    @Override
    public void setTag(final String name, final NBTBase value) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        if (value == null) {
            tag.func_82580_o(name);
        }
        else {
            tag.func_74782_a(name, value);
        }
    }
    
    @Override
    public NBTTagCompound getTag(final String name) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        return (NBTTagCompound)tag.func_74781_a(name);
    }
    
    @Override
    public NBTTagList getTagList(final String name, final int type) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        return tag.func_150295_c(name, type);
    }
    
    @Override
    public ArrayList<ItemStack> getItemStackList(final boolean reset) {
        final NBTTagList list = this.getTagList("Items", 10);
        final ArrayList<ItemStack> result = new ArrayList<ItemStack>();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound stackTag = list.func_150305_b(i);
            final ItemStack stack = new ItemStack(stackTag);
            if (reset) {
                stack.func_190920_e(1);
            }
            result.add(stack);
        }
        return result;
    }
    
    @Override
    public void setItemStackList(final ArrayList<ItemStack> list) {
        final NBTTagList values = new NBTTagList();
        for (final ItemStack stack : list) {
            final NBTTagCompound stackTag = new NBTTagCompound();
            stack.func_77955_b(stackTag);
            values.func_74742_a((NBTBase)stackTag);
        }
        this.setTag("Items", (NBTBase)values);
    }
    
    @Override
    public void removeField(final String name) {
        final NBTTagCompound tag = ItemStackHelper.getTagCompound(this.card);
        tag.func_82580_o(name);
    }
    
    @Override
    public int getCardCount() {
        return this.getInt("cardCount");
    }
    
    @Override
    public int getCardType() {
        return this.card.func_77952_i();
    }
    
    @Override
    public void reset() {
        final BlockPos pos = this.getTarget();
        final String title = this.getTitle();
        final String id = this.getId();
        this.card.func_77982_d(new NBTTagCompound());
        if (pos != null) {
            ItemStackHelper.setCoordinates(this.card, pos);
        }
        if (!title.isEmpty()) {
            this.setTitle(title);
        }
        this.setId(id);
    }
    
    @Override
    public void copyFrom(final NBTTagCompound nbt) {
        for (final String name : nbt.func_150296_c()) {
            final NBTBase tag = nbt.func_74781_a(name);
            final byte type = tag.func_74732_a();
            if (type == 8) {
                this.setString(name, ((NBTTagString)tag).func_150285_a_());
            }
            else if (type == 3) {
                this.setInt(name, ((NBTTagInt)tag).func_150287_d());
            }
            else if (type == 6) {
                this.setDouble(name, ((NBTTagDouble)tag).func_150286_g());
            }
            else if (type == 4) {
                this.setLong(name, ((NBTTagLong)tag).func_150291_c());
            }
            else if (type == 1) {
                this.setByte(name, ((NBTTagByte)tag).func_150290_f());
            }
            else {
                if (type != 10) {
                    continue;
                }
                this.setTag(name, tag.func_74737_b());
            }
        }
    }
    
    public static List<PanelString> getStateMessage(final CardState state) {
        final List<PanelString> result = new LinkedList<PanelString>();
        final PanelString line = new PanelString();
        switch (state) {
            case OUT_OF_RANGE: {
                line.textCenter = I18n.func_74838_a("msg.ec.InfoPanelOutOfRange");
                break;
            }
            case INVALID_CARD: {
                line.textCenter = I18n.func_74838_a("msg.ec.InfoPanelInvalidCard");
                break;
            }
            case NO_TARGET: {
                line.textCenter = I18n.func_74838_a("msg.ec.InfoPanelNoTarget");
            }
            case CUSTOM_ERROR: {}
        }
        result.add(line);
        return result;
    }
    
    @Override
    public List<PanelString> getTitleList() {
        final List<PanelString> result = new LinkedList<PanelString>();
        final String title = this.getTitle();
        if (title != null && !title.isEmpty()) {
            final PanelString titleString = new PanelString();
            titleString.textCenter = title;
            result.add(0, titleString);
        }
        return result;
    }
    
    public List<PanelString> getAllData() {
        NBTTagCompound nbt = this.card.func_77978_p();
        if (nbt == null) {
            return null;
        }
        nbt = this.card.func_77978_p().func_74737_b();
        final List<PanelString> result = new LinkedList<PanelString>();
        if (nbt.func_74764_b("title") && nbt.func_74781_a("title").func_74732_a() == 8) {
            final String title = nbt.func_74779_i("title");
            if (!title.equals("")) {
                result.add(new PanelString(String.format("title : %s", title)));
            }
            nbt.func_82580_o("title");
        }
        if (nbt.func_74764_b("x") && nbt.func_74764_b("y") && nbt.func_74764_b("z") && nbt.func_74781_a("x").func_74732_a() == 3 && nbt.func_74781_a("y").func_74732_a() == 3 && nbt.func_74781_a("z").func_74732_a() == 3) {
            result.add(new PanelString(String.format("xyz : %s %s %s", nbt.func_74762_e("x"), nbt.func_74762_e("y"), nbt.func_74762_e("z"))));
            nbt.func_82580_o("x");
            nbt.func_82580_o("y");
            nbt.func_82580_o("z");
        }
        if (nbt.func_74764_b("cardCount") && nbt.func_74781_a("cardCount").func_74732_a() == 3) {
            final int count = nbt.func_74762_e("cardCount");
            result.add(new PanelString(String.format("cardCount : %s", count)));
            nbt.func_82580_o("cardCount");
            for (int i = 0; i < count; ++i) {
                final String[] value = { String.format("_%dx", i), String.format("_%dy", i), String.format("_%dz", i) };
                if (nbt.func_74764_b(value[0]) && nbt.func_74764_b(value[1]) && nbt.func_74764_b(value[2]) && nbt.func_74781_a(value[0]).func_74732_a() == 3 && nbt.func_74781_a(value[1]).func_74732_a() == 3 && nbt.func_74781_a(value[2]).func_74732_a() == 3) {
                    result.add(new PanelString(String.format("_%dxyz : %s %s %s", i, nbt.func_74762_e(value[0]), nbt.func_74762_e(value[1]), nbt.func_74762_e(value[2]))));
                    nbt.func_82580_o(value[0]);
                    nbt.func_82580_o(value[1]);
                    nbt.func_82580_o(value[2]);
                }
            }
        }
        for (final String name : nbt.func_150296_c()) {
            final NBTBase tag = nbt.func_74781_a(name);
            result.add(new PanelString(String.format("%s : %s", name, tag)));
        }
        return result;
    }
}
