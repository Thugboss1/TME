// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;

public enum RedstoneState
{
    OPERATE_ALWAYS {
        @Override
        public boolean acceptableValue(final boolean state) {
            return true;
        }
    }, 
    OPERATE_REDSTONE_ON {
        @Override
        public boolean acceptableValue(final boolean state) {
            return state;
        }
    }, 
    OPERATE_REDSTONE_OFF {
        @Override
        public boolean acceptableValue(final boolean state) {
            return !state;
        }
    }, 
    OPERATE_REDSTONE_PULSE {
        @Override
        public boolean acceptableValue(final boolean state) {
            throw new UnsupportedOperationException();
        }
    };
    
    public static WidgetClickMCButtonChoices<RedstoneState> getRSWidget(final int x, final int y, final NBTSerializable.NBTEnum<RedstoneState> redstone_state) {
        return new WidgetClickMCButtonChoices<RedstoneState>(x, y) {
            @Override
            protected void onSelectedServer(final RedstoneState marker) {
                if (marker != RedstoneState.OPERATE_REDSTONE_PULSE) {
                    redstone_state.value = marker;
                }
            }
            
            @Override
            public RedstoneState getSelectedValue() {
                return redstone_state.value;
            }
        }.addChoice(RedstoneState.OPERATE_ALWAYS, new ItemStack(Items.field_151016_H), "Always On").addChoice(RedstoneState.OPERATE_REDSTONE_ON, new ItemStack(Items.field_151137_ax), "Redstone On").addChoice(RedstoneState.OPERATE_REDSTONE_OFF, new ItemStack(Blocks.field_150429_aA), "Redstone Off");
    }
    
    public static WidgetClickMCButtonChoices<RedstoneState> getRSWidgetPulses(final int x, final int y, final NBTSerializable.NBTEnum<RedstoneState> redstone_state, final NBTSerializable.Int pulses) {
        return new WidgetClickMCButtonChoices<RedstoneState>(x, y) {
            @Override
            protected void onSelectedServer(final RedstoneState marker) {
                redstone_state.value = marker;
                pulses.value = 0;
            }
            
            @Override
            public RedstoneState getSelectedValue() {
                return redstone_state.value;
            }
        }.addChoice(RedstoneState.OPERATE_ALWAYS, new ItemStack(Items.field_151016_H), "Always On").addChoice(RedstoneState.OPERATE_REDSTONE_ON, new ItemStack(Items.field_151137_ax), "Redstone On").addChoice(RedstoneState.OPERATE_REDSTONE_OFF, new ItemStack(Blocks.field_150429_aA), "Redstone Off").addChoice(RedstoneState.OPERATE_REDSTONE_PULSE, new ItemStack(Items.field_151107_aW), "Redstone Pulse");
    }
    
    public abstract boolean acceptableValue(final boolean p0);
}
