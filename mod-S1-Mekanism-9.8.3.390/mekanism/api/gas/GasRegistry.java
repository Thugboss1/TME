// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import java.util.Locale;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;

public class GasRegistry
{
    private static ArrayList<Gas> registeredGasses;
    private static Logger LOG;
    
    public static Gas register(final Gas gas) {
        if (gas == null) {
            return null;
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && hasAlreadyStitched()) {
            gas.updateIcon(Minecraft.func_71410_x().func_147117_R());
            if (gas.getSpriteRaw() == null) {
                GasRegistry.LOG.error("Gas {} registered post texture stitch without valid sprite!", (Object)gas.getName());
            }
        }
        GasRegistry.registeredGasses.add(gas);
        return getGas(gas.getName());
    }
    
    public static Gas getGas(final int id) {
        if (id == -1) {
            return null;
        }
        return GasRegistry.registeredGasses.get(id);
    }
    
    public static Gas getGas(final Fluid f) {
        for (final Gas gas : getRegisteredGasses()) {
            if (gas.hasFluid() && gas.getFluid() == f) {
                return gas;
            }
        }
        return null;
    }
    
    public static boolean containsGas(final String name) {
        return getGas(name) != null;
    }
    
    public static List<Gas> getRegisteredGasses() {
        return new ArrayList<Gas>(GasRegistry.registeredGasses);
    }
    
    public static Gas getGas(String name) {
        name = name.toLowerCase(Locale.ROOT);
        for (final Gas gas : GasRegistry.registeredGasses) {
            if (gas.getName().toLowerCase(Locale.ROOT).equals(name)) {
                return gas;
            }
        }
        return null;
    }
    
    public static int getGasID(final Gas gas) {
        if (gas == null || !containsGas(gas.getName())) {
            return -1;
        }
        return GasRegistry.registeredGasses.indexOf(gas);
    }
    
    private static boolean hasAlreadyStitched() {
        return Loader.instance().getLoaderState().ordinal() > LoaderState.PREINITIALIZATION.ordinal();
    }
    
    static {
        GasRegistry.registeredGasses = new ArrayList<Gas>();
        GasRegistry.LOG = LogManager.getLogger("Mekanism GasRegistry");
    }
}
