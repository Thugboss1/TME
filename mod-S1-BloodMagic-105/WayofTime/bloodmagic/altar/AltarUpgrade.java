// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

import com.google.common.collect.Maps;
import WayofTime.bloodmagic.block.enums.BloodRuneType;
import java.util.EnumMap;

public class AltarUpgrade
{
    private final EnumMap<BloodRuneType, Integer> upgradeLevels;
    
    public AltarUpgrade() {
        this.upgradeLevels = Maps.newEnumMap((Class)BloodRuneType.class);
    }
    
    public AltarUpgrade upgrade(final BloodRuneType rune) {
        this.upgradeLevels.compute(rune, (r, l) -> (l == null) ? 1 : (l + 1));
        return this;
    }
    
    public int getLevel(final BloodRuneType rune) {
        return this.upgradeLevels.getOrDefault(rune, 0);
    }
}
