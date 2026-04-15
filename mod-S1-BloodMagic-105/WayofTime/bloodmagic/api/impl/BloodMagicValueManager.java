// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api.impl;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.incense.EnumTranquilityType;
import WayofTime.bloodmagic.util.BMLog;
import javax.annotation.Nonnull;
import com.google.common.collect.Maps;
import WayofTime.bloodmagic.incense.TranquilityStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import WayofTime.bloodmagic.api.IBloodMagicValueManager;

public class BloodMagicValueManager implements IBloodMagicValueManager
{
    private final Map<ResourceLocation, Integer> sacrificial;
    private final Map<IBlockState, TranquilityStack> tranquility;
    
    public BloodMagicValueManager() {
        this.sacrificial = Maps.newHashMap();
        this.tranquility = Maps.newHashMap();
    }
    
    @Override
    public void setSacrificialValue(@Nonnull final ResourceLocation entityId, final int value) {
        BMLog.API_VERBOSE.info("Value Manager: Set sacrificial value of {} to {}.", entityId, value);
        this.sacrificial.put(entityId, value);
    }
    
    @Override
    public void setTranquility(@Nonnull final IBlockState state, @Nonnull final String tranquilityType, final double value) {
        EnumTranquilityType tranquility = null;
        for (final EnumTranquilityType type : EnumTranquilityType.values()) {
            if (type.name().equalsIgnoreCase(tranquilityType)) {
                tranquility = type;
                break;
            }
        }
        if (tranquility != null) {
            BMLog.API_VERBOSE.info("Value Manager: Set tranquility value of {} to {} @ {}", state, tranquilityType, value);
            this.tranquility.put(state, new TranquilityStack(tranquility, value));
        }
        else {
            BMLog.API.warn("Invalid tranquility type: {}.", tranquilityType);
        }
    }
    
    public void setTranquility(final Block block, final TranquilityStack tranquilityStack) {
        for (final IBlockState state : block.func_176194_O().func_177619_a()) {
            BMLog.API_VERBOSE.info("Value Manager: Set tranquility value of {} to {} @ {}", state, tranquilityStack.type, tranquilityStack.value);
            this.tranquility.put(state, tranquilityStack);
        }
    }
    
    public Map<ResourceLocation, Integer> getSacrificial() {
        return (Map<ResourceLocation, Integer>)ImmutableMap.copyOf((Map)this.sacrificial);
    }
    
    public Map<IBlockState, TranquilityStack> getTranquility() {
        return (Map<IBlockState, TranquilityStack>)ImmutableMap.copyOf((Map)this.tranquility);
    }
}
