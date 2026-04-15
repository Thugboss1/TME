// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.common.crafting;

import workbench.botanianeedsit.Config;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class ManacapacitorConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        return () -> Config.allowCapacitors;
    }
}
