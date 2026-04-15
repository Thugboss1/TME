// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import com.zuxelus.zlib.blocks.FacingBlockActive;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class TileEntityAdvancedInfoPanel extends TileEntityInfoPanel
{
    public static final String NAME = "info_panel_advanced";
    private static final byte SLOT_CARD1 = 0;
    private static final byte SLOT_CARD2 = 1;
    private static final byte SLOT_CARD3 = 2;
    private static final byte SLOT_UPGRADE_RANGE = 3;
    public static final int POWER_REDSTONE = 0;
    public static final int POWER_INVERTED = 1;
    public static final int POWER_ON = 2;
    public static final int POWER_OFF = 3;
    public static final int OFFSET_THICKNESS = 100;
    public static final int OFFSET_ROTATE_HOR = 200;
    public static final int OFFSET_ROTATE_VERT = 300;
    public static final int DEFAULT_TEXT = -1;
    public static final int DEFAULT_BACKGROUND = -12171706;
    public byte powerMode;
    public byte thickness;
    public byte rotateHor;
    public byte rotateVert;
    
    public TileEntityAdvancedInfoPanel() {
        this.customName = "tile.info_panel_advanced.name";
        this.colorText = -1;
        this.colorBackground = -12171706;
        this.colored = true;
        this.thickness = 16;
    }
    
    public byte getPowerMode() {
        return this.powerMode;
    }
    
    public void setPowerMode(final byte mode) {
        this.powerMode = mode;
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.updateBlockState(this.field_145850_b.func_180495_p(this.field_174879_c));
        }
    }
    
    public byte getNextPowerMode() {
        switch (this.powerMode) {
            case 0: {
                return 1;
            }
            case 1: {
                return 2;
            }
            case 2: {
                return 3;
            }
            case 3: {
                return 0;
            }
            default: {
                return 0;
            }
        }
    }
    
    public void setValues(int i) {
        if (i >= 0 && i < 100) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3: {
                    this.powerMode = (byte)i;
                    break;
                }
            }
        }
        else if (i >= 100 && i < 200) {
            i -= 100;
            this.thickness = (byte)i;
        }
        else if (i >= 200 && i < 300) {
            i -= 208;
            i = -(i * 7);
            this.rotateHor = (byte)i;
        }
        else if (i >= 300 && i < 400) {
            i -= 308;
            i = -(i * 7);
            this.rotateVert = (byte)i;
        }
    }
    
    @Override
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        final int type = tag.func_74762_e("type");
        if (type < 10) {
            super.onServerMessageReceived(tag);
            return;
        }
        switch (type) {
            case 10: {
                this.setValues(tag.func_74762_e("value"));
                break;
            }
            case 11: {
                this.setPowerMode((byte)tag.func_74762_e("value"));
                break;
            }
        }
    }
    
    @Override
    protected void deserializeDisplaySettings(final NBTTagCompound tag) {
        this.deserializeSlotSettings(tag, "dSettings1", 0);
        this.deserializeSlotSettings(tag, "dSettings2", 1);
        this.deserializeSlotSettings(tag, "dSettings3", 2);
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("powerMode")) {
            this.setPowerMode(tag.func_74771_c("powerMode"));
        }
        if (tag.func_74764_b("thickness")) {
            this.thickness = tag.func_74771_c("thickness");
        }
        if (tag.func_74764_b("rotateHor")) {
            this.rotateHor = tag.func_74771_c("rotateHor");
        }
        if (tag.func_74764_b("rotateVert")) {
            this.rotateVert = tag.func_74771_c("rotateVert");
        }
    }
    
    @Override
    protected void serializeDisplaySettings(final NBTTagCompound tag) {
        tag.func_74782_a("dSettings1", (NBTBase)this.serializeSlotSettings(0));
        tag.func_74782_a("dSettings2", (NBTBase)this.serializeSlotSettings(1));
        tag.func_74782_a("dSettings3", (NBTBase)this.serializeSlotSettings(2));
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74774_a("powerMode", this.powerMode);
        tag.func_74774_a("thickness", this.thickness);
        tag.func_74774_a("rotateHor", this.rotateHor);
        tag.func_74774_a("rotateVert", this.rotateVert);
        return tag;
    }
    
    @Override
    public NonNullList<ItemStack> getCards() {
        final NonNullList<ItemStack> data = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        data.add((Object)this.func_70301_a(0));
        data.add((Object)this.func_70301_a(1));
        data.add((Object)this.func_70301_a(2));
        return data;
    }
    
    @Override
    public boolean isColoredEval() {
        return true;
    }
    
    @Override
    public byte getSlotUpgradeRange() {
        return 3;
    }
    
    @Override
    public boolean isCardSlot(final int slot) {
        return slot == 0 || slot == 1 || slot == 2;
    }
    
    @Override
    public int func_70302_i_() {
        return 4;
    }
    
    @Override
    public boolean isItemValid(final int index, final ItemStack stack) {
        switch (index) {
            case 0:
            case 1:
            case 2: {
                return ItemCardMain.isCard(stack);
            }
            case 3: {
                return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 0;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public void updateBlockState(final IBlockState state) {
        boolean flag = this.field_145850_b.func_175640_z(this.field_174879_c);
        switch (this.powerMode) {
            case 2: {
                flag = true;
                break;
            }
            case 3: {
                flag = false;
            }
            case 1: {
                flag = !flag;
                break;
            }
        }
        this.powered = flag;
        if (flag == (boolean)state.func_177229_b((IProperty)FacingBlockActive.ACTIVE)) {
            return;
        }
        if (flag) {
            this.field_145850_b.func_175684_a(this.field_174879_c, state.func_177230_c(), 4);
        }
        else {
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177231_a((IProperty)FacingBlockActive.ACTIVE), 2);
            this.updateExtenders(false);
        }
    }
    
    @Override
    public boolean runTouchAction(final ItemStack stack, final BlockPos pos, final float hitX, final float hitY, final float hitZ) {
        if (this.field_145850_b.field_72995_K) {
            return false;
        }
        final ItemStack card = this.func_70301_a(0);
        this.runTouchAction(this, card, stack, 0, false);
        return true;
    }
}
