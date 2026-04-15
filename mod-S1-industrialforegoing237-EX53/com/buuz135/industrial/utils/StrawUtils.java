// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import java.util.Iterator;
import java.util.List;
import java.util.Comparator;
import com.google.common.collect.Lists;
import com.buuz135.industrial.registry.IFRegistries;
import com.buuz135.industrial.api.straw.StrawHandler;
import java.util.Optional;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;

public class StrawUtils
{
    @Nonnull
    public static Optional<StrawHandler> getStrawHandler(@Nonnull final FluidStack stack) {
        final List<StrawHandler> current = Lists.newArrayList((Iterable)IFRegistries.STRAW_HANDLER_REGISTRY);
        current.sort(Comparator.comparingInt(StrawHandler::getPriority));
        for (final StrawHandler handler : current) {
            if (handler.validFluid(stack)) {
                return Optional.of(handler);
            }
        }
        return Optional.empty();
    }
}
