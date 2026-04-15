// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import java.util.List;

public enum Upgrade
{
    STACK_SIZE(1, 5.0f), 
    SPEED(64, 1.0f), 
    MINING(1, 10.0f) {
        @Override
        public float getPowerUse(final int level) {
            return 0.0f;
        }
    };
    
    static final float PENALTY = 0.032786883f;
    public final int maxLevel;
    public final float power;
    
    private Upgrade(final int maxLevel, final float power) {
        this.maxLevel = maxLevel;
        this.power = power;
    }
    
    public static void addTooltip(final List<String> tooltip, final ItemStack stack, final IUpgradeProvider item, final int stacklimitoverride) {
        final Upgrade upgrade = item.getUpgrade(stack);
        if (upgrade != null) {
            final int stackSize = StackHelper.getStacksize(stack);
            final int maxLevel = (stacklimitoverride == -1) ? upgrade.maxLevel : stacklimitoverride;
            tooltip.add(Lang.translateArgs("Max Upgrades: %s", maxLevel));
            if (upgrade.power > 0.0f) {
                if (maxLevel == 1) {
                    tooltip.add(Lang.translateArgs("Power Penalty: +%s GP", upgrade.getPowerUse(1)));
                }
                else {
                    tooltip.add(Lang.translateArgs("Power Penalty (level 1): +%s GP", upgrade.getPowerUse(1)));
                    if (stackSize > 1 && maxLevel > 1) {
                        tooltip.add(Lang.translateArgs("Power Penalty (level %s): +%s GP", Math.min(stackSize, maxLevel), upgrade.getPowerUse(Math.min(stackSize, maxLevel))));
                    }
                }
            }
        }
    }
    
    public int getModifierLevel(final int level) {
        return level;
    }
    
    public float getPowerUse(final int level) {
        if (level == 1) {
            return 1.0f;
        }
        final float v = Math.round(100 * level * (1.0f + level * 0.032786883f) / 1.0327868f) / 100.0f;
        return v * this.power;
    }
}
