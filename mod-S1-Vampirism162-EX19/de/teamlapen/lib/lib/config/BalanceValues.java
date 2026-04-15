// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.config;

import java.lang.reflect.Field;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.config.ConfigCategory;
import java.io.PrintWriter;
import de.teamlapen.lib.VampLib;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public abstract class BalanceValues
{
    private static final String TAG = "Balance";
    private final String name;
    private Configuration configuration;
    
    private static void reset(final File f) {
        VampLib.log.i("Configs", "Resetting config file " + f.getName(), new Object[0]);
        try {
            final PrintWriter writer = new PrintWriter(f);
            writer.write("");
            writer.flush();
            writer.close();
        }
        catch (final Exception e) {
            VampLib.log.e("Configs", "Failed to reset config file", new Object[0]);
        }
    }
    
    public BalanceValues(final String name, final File directory) {
        this.configuration = new Configuration(new File(directory, name + ".cfg"));
        this.name = name;
    }
    
    public ConfigCategory getConfigCategory() {
        return this.configuration.getCategory("general");
    }
    
    public String getName() {
        return this.name;
    }
    
    public void loadBalance() {
        final ConfigCategory cat = this.configuration.getCategory("general");
        final boolean alt = this.shouldUseAlternate();
        for (final Field f : this.getClass().getDeclaredFields()) {
            final String name = f.getName();
            final Class type = f.getType();
            try {
                if (type == Integer.TYPE) {
                    final DefaultInt a = f.getAnnotation(DefaultInt.class);
                    final int value = (alt && a.hasAlternate()) ? a.alternateValue() : a.value();
                    f.set(this, MathHelper.func_76125_a(this.configuration.get(cat.getQualifiedName(), this.chooseName(name, a.name()), value, a.comment(), a.minValue(), a.maxValue()).getInt(), a.minValue(), a.maxValue()));
                }
                else if (type == Double.TYPE) {
                    final DefaultDouble a2 = f.getAnnotation(DefaultDouble.class);
                    final double value2 = (alt && a2.hasAlternate()) ? a2.alternateValue() : a2.value();
                    f.set(this, MathHelper.func_151237_a(this.configuration.get(cat.getQualifiedName(), this.chooseName(name, a2.name()), value2, a2.comment(), a2.minValue(), a2.maxValue()).getDouble(), a2.minValue(), a2.maxValue()));
                }
                else if (type == Boolean.TYPE) {
                    final DefaultBoolean a3 = f.getAnnotation(DefaultBoolean.class);
                    final boolean value3 = (alt && a3.hasAlternate()) ? a3.alternateValue() : a3.value();
                    f.set(this, this.configuration.get(cat.getQualifiedName(), this.chooseName(name, a3.name()), value3, a3.comment()).getBoolean());
                }
            }
            catch (final NullPointerException e1) {
                VampLib.log.e("Balance", "Author probably forgot to specify a default annotation for " + name + " in " + this.name, e1);
                throw new Error("Please check you default values in " + this.name);
            }
            catch (final Exception e2) {
                VampLib.log.e("Balance", "Cant set " + this.name + " values", e2);
                throw new Error("Please check your " + this.configuration.getConfigFile().getAbsolutePath() + " config file");
            }
        }
        if (this.configuration.hasChanged()) {
            this.configuration.save();
        }
    }
    
    public void resetAndReload() {
        reset(this.configuration.getConfigFile());
        this.configuration = new Configuration(this.configuration.getConfigFile());
        this.loadBalance();
    }
    
    protected abstract boolean shouldUseAlternate();
    
    private String chooseName(final String fieldName, final String attrName) {
        if (attrName.isEmpty()) {
            return fieldName.toLowerCase();
        }
        return attrName;
    }
}
